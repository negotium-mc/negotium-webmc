package com.negotium.webmc.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;

@Component
public class ServerTokenFilter extends OncePerRequestFilter {

    private static final String HEADER = "X-Server-Token";

    private final byte[] serverToken;

    public ServerTokenFilter(@Value("${app.minecraft.server-token}") String serverToken) {
        if (serverToken == null || serverToken.isBlank()) {
            throw new IllegalStateException("app.minecraft.server-token must not be blank");
        }
        this.serverToken = serverToken.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            String providedToken = request.getHeader(HEADER);
            if (providedToken != null
                    && MessageDigest.isEqual(providedToken.getBytes(StandardCharsets.UTF_8), serverToken)) {
                var authentication = new UsernamePasswordAuthenticationToken(
                        "minecraft-server",
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_SERVER"))
                );
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }
}
