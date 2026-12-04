package dev.georgiadis.personal_job_application_tracker.user;

import dev.georgiadis.personal_job_application_tracker.user.dto.UserRegistrationRequest;
import dev.georgiadis.personal_job_application_tracker.user.dto.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(UserRegistrationRequest request) {
        // Email normalization
        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);
        // Check email for duplicate
        if (userRepository.findByEmailIgnoreCase(email).isPresent()) {
            throw new DuplicateEmailException("Email already in use: " + email);
        }

        // Password hashing
        String password = passwordEncoder.encode(request.getPassword());

        // Create new User
        User newUser = new User(email, password, Role.USER);

        // Save new User
        User savedUser = userRepository.save(newUser);

        // Map User to UserResponse
        return new UserResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getCreatedAt()
        );
    }
}
