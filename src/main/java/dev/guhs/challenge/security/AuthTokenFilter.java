package dev.guhs.challenge.security;

import dev.guhs.challenge.model.AuthToken;
import dev.guhs.challenge.model.User;
import dev.guhs.challenge.repository.TokenRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Set;

@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    @Autowired
    private TokenRepository tokenRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String token = header.substring(7);

        AuthToken authToken = tokenRepository
                .findById(token)
                .orElse(null);

        if (authToken == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }



        request.setAttribute("user", authToken.getUser());

        filterChain.doFilter(request, response);
    }

    private static final Set<String> PUBLIC_ROUTES = Set.of(
            "/login",
            "/register",
            "/h2-console"
    );

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();

        if (path.startsWith("/h2-console")) {
            return true;
        }

        return PUBLIC_ROUTES.contains(path);
    }
}
