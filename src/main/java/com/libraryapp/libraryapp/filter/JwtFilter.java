package com.libraryapp.libraryapp.filter;

import com.libraryapp.libraryapp.service.JwtService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        if (path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs")) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);

        try {
            if (!jwtService.isTokenValid(token)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            String username = jwtService.extractUsername(token);
            String role     = jwtService.extractRole(token);
            Long   userId   = jwtService.extractUserId(token);

            List<GrantedAuthority> authorities = switch (role) {
                case "ADMIN" -> List.of(
                        new SimpleGrantedAuthority("BOOK_READ"),
                        new SimpleGrantedAuthority("BOOK_CREATE"),
                        new SimpleGrantedAuthority("BOOK_UPDATE"),
                        new SimpleGrantedAuthority("BOOK_DELETE"),
                        new SimpleGrantedAuthority("BOOK_BORROW"),
                        new SimpleGrantedAuthority("AUTHOR_CREATE")
                );
                case "AUTHOR" -> List.of(                          // ← BU YOX İDİ!
                        new SimpleGrantedAuthority("BOOK_READ"),
                        new SimpleGrantedAuthority("BOOK_CREATE"),
                        new SimpleGrantedAuthority("BOOK_UPDATE"),
                        new SimpleGrantedAuthority("AUTHOR_CREATE")
                );
                case "USER" -> List.of(
                        new SimpleGrantedAuthority("BOOK_READ"),
                        new SimpleGrantedAuthority("BOOK_BORROW")
                );
                default -> List.of();
            };

            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            username,
                            null,         // credentials null
                            authorities
                    );

            auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(auth);

            request.setAttribute("userId", userId); // Controller üçün

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
    }
}