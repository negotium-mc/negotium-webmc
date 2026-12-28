package com.negotium.webmc.security;

import org.springframework.security.oauth2.jwt.Jwt;

public final class JwtClaims {

    private JwtClaims() {
    }

    public static Long userId(Jwt jwt) {
        Object value = jwt.getClaim("uid");
        if (value instanceof Number number) {
            return number.longValue();
        }
        if (value instanceof String text) {
            return Long.valueOf(text);
        }
        throw new IllegalStateException("Missing uid claim in JWT");
    }

    public static String username(Jwt jwt) {
        return jwt.getSubject();
    }

    public static String role(Jwt jwt) {
        return jwt.getClaimAsString("role");
    }

    public static boolean isAdmin(Jwt jwt) {
        return "admin".equals(role(jwt));
    }
}
