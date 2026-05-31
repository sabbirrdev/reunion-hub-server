package com.msrtechnologiesbd.ReUnionHub.security;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.config.CurrentUserContext;
import com.msrtechnologiesbd.ReUnionHub.sys.model.CurrentUserInfo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.CustomUserDetailsService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private AuthTokenUtils authTokenUtils;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,@NonNull FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = authTokenUtils.getTokenFromRequest(request);
//            // ❌ Token missing
//            if (token == null) {
//                throw new JwtAuthenticationException(
//                        "Token is missing",
//                        "টোকেন পাওয়া যায়নি"
//                );
//            }
            if (token != null && authTokenUtils.validateJwtToken(token)) {
                // 🔐 Extract fields from JWT
                String username = authTokenUtils.getUserNameFromJwtToken(token);
                Long userId = authTokenUtils.getUserIdFromJwtToken(token);
                ParticipantType role = authTokenUtils.getRoleFromJwtToken(token);
//                Long referenceId = authTokenUtils.getReferenceIdFromJwtToken(token);
                Long userTypeId = authTokenUtils.getUserTypeIdFromJwtToken(token);
                String displayName = authTokenUtils.getDisplayNameFromJwtToken(token);


                logger.info("JWT Filter: " + username + " " + userId + " " + role + " " + userTypeId + " " + displayName);

                // 👤 Set Current User Context
                CurrentUserInfo currentUser = new CurrentUserInfo(
                        userId,
                        username,
                        role,
                        userTypeId,
                        displayName
                );
                CurrentUserContext.set(currentUser);

                // ✅ Spring Security authentication
                UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(auth);
            }

        } catch (Exception e) {
            System.out.println("JWT Filter error: " + e.getMessage());
            sendError(response,e);
            return;
        }

        filterChain.doFilter(request, response);
        // Clear after request completes (optional, for safety)
        CurrentUserContext.clear();
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getServletPath();

        return path.startsWith("/api/auth/")
                || path.startsWith("/api/public/")
                || path.startsWith("/api/private/files/view/")
                || path.equals("/api/private/payment/success")
                || path.equals("/api/private/payment/fail")
                || path.equals("/api/private/payment/cancel")
                || path.equals("/api/private/payment/ipn");
    }

    private void sendError(HttpServletResponse response, Exception e) throws IOException {

        BaseResponse.BaseResponseBuilder builder = BaseResponse.builder()
                .status(false)
                .statusCode(HttpServletResponse.SC_UNAUTHORIZED)
                .data(null);

        if (e instanceof JwtAuthenticationException jwtEx) {
            builder.message(jwtEx.getMessage());
            builder.messageBn(jwtEx.getMessageBn());
        } else {
            builder.message(e.getMessage());
            builder.messageBn("কিছু সমস্যা হয়েছে"); // fallback
        }

        BaseResponse baseResponse = builder.build();

        response.setStatus(baseResponse.getStatusCode());
        response.setContentType("application/json");

        response.getWriter().write(objectMapper.writeValueAsString(baseResponse));
    }
}
