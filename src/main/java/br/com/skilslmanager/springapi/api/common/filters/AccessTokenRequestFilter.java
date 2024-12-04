package br.com.skilslmanager.springapi.api.common.filters;

import br.com.skilslmanager.springapi.core.exceptions.JwtServiceException;
import br.com.skilslmanager.springapi.core.services.jwt.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@RequiredArgsConstructor
public class AccessTokenRequestFilter extends OncePerRequestFilter {
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            var token = "";
            var email = "";
            var header = request.getHeader(AUTHORIZATION_HEADER);
            if (isTokenPresent(header)) {
                //pega a partir do tamanho do bearer
                token = header.substring(BEARER_PREFIX.length());
                email = jwtService.getSubFromAccessToken(token);
            }
                if (isEmailValid(email)) {
                    setAuthentication(request, email);
                }

        }catch (JwtServiceException e) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, e.getLocalizedMessage());
        }

        filterChain.doFilter(request, response);
    }

    private void setAuthentication(HttpServletRequest request, String email) {
        var userDetails = userDetailsService.loadUserByUsername(email);
        var authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    private static boolean isEmailValid(String email) {
        return email != null && !email.isEmpty();
    }

    private static boolean isTokenPresent(String header) {
        return header != null && header.startsWith(BEARER_PREFIX);
    }
}
