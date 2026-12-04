package dev.georgiadis.personal_job_application_tracker.security;

import dev.georgiadis.personal_job_application_tracker.user.dto.UserLoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authManager;
    private final SecurityContextRepository repository;
    private final SessionAuthenticationStrategy strategy;

    public AuthService(AuthenticationManager authManager,
                       SecurityContextRepository repository,
                       SessionAuthenticationStrategy strategy) {
        this.authManager = authManager;
        this.repository = repository;
        this.strategy = strategy;
    }

    public Authentication login(UserLoginRequest request,
                                HttpServletRequest servletRequest,
                                HttpServletResponse servletResponse) {
        String username = request.getEmail();
        String rawPassword = request.getPassword();
        UsernamePasswordAuthenticationToken token = UsernamePasswordAuthenticationToken.unauthenticated(username, rawPassword);

        Authentication authenticated = authManager.authenticate(token);

        strategy.onAuthentication(authenticated, servletRequest, servletResponse);

        SecurityContext context = SecurityContextHolder.createEmptyContext();

        context.setAuthentication(authenticated);

        SecurityContextHolder.setContext(context);

        repository.saveContext(context, servletRequest, servletResponse);

        return authenticated;
    }
}