package dev.georgiadis.personal_job_application_tracker.user;

import dev.georgiadis.personal_job_application_tracker.user.dto.UserRegistrationRequest;
import dev.georgiadis.personal_job_application_tracker.user.dto.UserResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Locale;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void register_shouldReturnUserResponse_whenRegistrationIsSuccessful() {
        // Arrange
        UserRegistrationRequest request = new UserRegistrationRequest("Test@Example.com", "password123");

        String normalizedEmail = request.getEmail().trim().toLowerCase(Locale.ROOT);

        when(userRepository.findByEmailIgnoreCase(normalizedEmail)).thenReturn(Optional.empty());
        when(passwordEncoder.encode(request.getPassword())).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class))).thenAnswer(returnsFirstArg());

        // Act
        UserResponse response = userService.register(request);

        // Assert
        assertAll(
                () -> assertEquals("test@example.com", response.getEmail()),
                () -> assertEquals(Role.USER, response.getRole()),
                () -> assertThat(response.getId()).isNotNull()
        );
        verify(passwordEncoder).encode(request.getPassword());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_shouldThrowDuplicateEmailException_whenEmailAlreadyExists() {
        // Arrange
        User existingUser = new User("test@Example.com", "password321", Role.USER);

        UserRegistrationRequest request = new UserRegistrationRequest("test@Example.com", "password123");

        String normalizedEmail = request.getEmail().trim().toLowerCase(Locale.ROOT);

        when(userRepository.findByEmailIgnoreCase(normalizedEmail)).thenReturn(Optional.of(existingUser));

        // Act
        DuplicateEmailException ex = assertThrows(DuplicateEmailException.class,
                () -> userService.register(request));

        // Assert
        assertEquals("Email already in use: " + normalizedEmail, ex.getMessage());
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(passwordEncoder);
    }

    @Test
    void register_shouldSaveUserWithHashedPassword() {
        // Arrange
        UserRegistrationRequest request = new UserRegistrationRequest("Test@Example.com", "password123");

        String normalizedEmail = request.getEmail().trim().toLowerCase(Locale.ROOT);

        when(userRepository.findByEmailIgnoreCase(normalizedEmail)).thenReturn(Optional.empty());
        when(passwordEncoder.encode(request.getPassword())).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class))).thenAnswer(returnsFirstArg());

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        // Act
        userService.register(request);
        verify(userRepository).save(captor.capture());
        User savedUser = captor.getValue();

        // Assert (Reflection)
        String hashedPassword = (String) ReflectionTestUtils.getField(savedUser, "password");

        assertEquals("hashedPassword", hashedPassword);
    }
}