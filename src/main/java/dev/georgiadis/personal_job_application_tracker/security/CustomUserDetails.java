package dev.georgiadis.personal_job_application_tracker.security;

import dev.georgiadis.personal_job_application_tracker.user.UserAuthenticationProjection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {
    private final UserAuthenticationProjection projection;

    public CustomUserDetails(UserAuthenticationProjection projection) {
        this.projection = projection;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + projection.getRole().name()));
    }

    @Override
    public String getPassword() {
        return projection.getPassword();
    }

    @Override
    public String getUsername() {
        return projection.getEmail();
    }
}
