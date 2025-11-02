package com.zidioconnection.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zidioconnection.DTO.EmailRequestDTO;
import com.zidioconnection.DTO.ForgotPasswordRequestDTO;
import com.zidioconnection.DTO.ResetPasswordRequestDTO;
import com.zidioconnection.DTO.UserDTO;
import com.zidioconnection.Entity.BlockListedToken;
import com.zidioconnection.Entity.User;
import com.zidioconnection.Repository.BlockListedTokenRepository;
import com.zidioconnection.Repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BlockListedTokenRepository blockListedRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authManage;

    @Autowired
    private JWTToken jwtToken; // keep if you use it elsewhere

    @Autowired
    private EmailService emailService;

    
     // Registration Method
        public User register(UserDTO dto) {
            User user = new User();

            // ✅ Correct getter method names (capital 'U' in UserName)
            user.setUserName(dto.getUserName());
            user.setUserEmail(dto.getUserEmail());
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setRole(dto.getRole());

            return userRepo.save(user);
        }

    // Login Method
    public User login(String userName, String password) {
        User user = userRepo.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Optionally create and return a token or AuthResponseDTO here
        return user;
    }

    // Forgot password - sends email with reset link
    public String forgotPassword(ForgotPasswordRequestDTO request) {
        Optional<User> userOpt = userRepo.findByUserEmail(request.getUserEmail());

        if (!userOpt.isPresent()) {
            throw new RuntimeException("User not found");
        }

        User user = userOpt.get();
        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        user.setResetTokenExpire(LocalDateTime.now().plusMinutes(10));
        userRepo.save(user);

        // Change domain/path to match your frontend route
        String resetPasswordLink = "https://your-domain.com/reset-password?token=" + token;

        EmailRequestDTO dto = new EmailRequestDTO();
        dto.setTo(user.getUserEmail());
        dto.setSubjects("Password reset request");
        dto.setBody("Click the link below to reset your password:\n\n" + resetPasswordLink);

        emailService.sendEmail(dto);

        return "Reset password link has been sent to your registered email " + user.getUserEmail();
    }

    // Reset password using token
    public String resetPassword(ResetPasswordRequestDTO dto) {
        User user = userRepo.findByResetToken(dto.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid or expired token"));

        if (user.getResetTokenExpire() == null || user.getResetTokenExpire().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Reset token expired");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        user.setResetToken(null);
        user.setResetTokenExpire(null);
        userRepo.save(user);
        return "Password reset successfully";
    }

    // Logout - add token to blocklist
    public String loggedOut(String token) {
        if (token == null || token.isEmpty()) {
            throw new RuntimeException("Invalid token");
        }

        if (blockListedRepo.existByToken(token)) {
            return "Token already logged out";
        }

        BlockListedToken blockListedToken = new BlockListedToken(token, LocalDateTime.now());
        blockListedRepo.save(blockListedToken);
        return "Logged out successfully";
    }
}
