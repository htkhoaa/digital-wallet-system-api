package com.miuky.digital_wallet.jwt;

import com.miuky.digital_wallet.domain.dto.response.ApiResponse;
import com.miuky.digital_wallet.domain.dto.response.ErrorResponse;
import com.miuky.digital_wallet.exception.AppException;
import com.miuky.digital_wallet.exception.ErrorCode;
import com.miuky.digital_wallet.repository.UserRepository;
import com.miuky.digital_wallet.security.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Service @RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    private final UserRepository userRepo;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
    private final ObjectMapper mapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String reqUri = request.getRequestURI();
        String token = getTokenFromRequest(request);

        System.out.println(reqUri);
        if (reqUri.equals("/digitalWallet/entry/verify") || reqUri.equals("/digitalWallet/entry/reset") ||
            reqUri.equals("/digitalWallet/entry/register") || reqUri.equals("/digitalWallet/entry/login") ||
                reqUri.equals("/digitalWallet/entry/forgotPassword")) {
            filterChain.doFilter(request, response);
            System.out.println("Đây");
            return;
        }
        System.out.println("ALO");

        if (token != null) {
            System.out.println(token);
            try {
                String email = jwtService.getEmail(token);
                if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    userRepo.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
                }
                System.out.println("OK");
                if (jwtService.validateToken(token, email)) {
                    System.out.println("OK1");

                    UserDetails userDetails = userDetailsService.loadUserByUsername(email);
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }

            } catch (AppException ex) {
                sendErrorResponse(request, response, ex);
                return;
            }
            System.out.println("do filtera");
        }
        filterChain.doFilter(request, response);
        System.out.println("do filterb");
    }

    private void sendErrorResponse(HttpServletRequest request, HttpServletResponse response, AppException ex) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        var body = ApiResponse.fail(ErrorResponse.build(ex.getErrorCode(), request));
        response.getWriter().write(mapper.writeValueAsString(body));
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
