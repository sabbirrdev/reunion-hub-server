package com.msrtechnologiesbd.ReUnionHub.sys.utils;

import com.msrtechnologiesbd.ReUnionHub.security.JwtAuthenticationException;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RefreshTokenDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import com.msrtechnologiesbd.ReUnionHub.sys.model.CustomUserDetails;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.AppUserRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.RefreshTokenService;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;
import java.util.logging.Logger;

@Component
public class AuthTokenUtils {
    @Value("${app.jwt-secret}")
    private String jwtSecretKey;

    @Autowired
    private AppUserRepo appUserRepo;
    @Autowired
    private RefreshTokenService refreshTokenService;

    @Value("${app-jwt-expiration-milliseconds}")
    private Long expirationTime;

    private Key key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecretKey));
    }

    public String generateJWTToken(Authentication authentication) {
        CustomUserDetails userPrincipal = (CustomUserDetails) authentication.getPrincipal();
        Date expireDate = new Date(new Date().getTime() + expirationTime);
        JwtBuilder builder = Jwts.builder()
                .setSubject(userPrincipal.getUsername())
                .claim("id", userPrincipal.getId())
                .claim("role", userPrincipal.getAppUserType())
                .claim("userTypeId", userPrincipal.getUserTypeId())  // add this
                .claim("displayName", userPrincipal.getUsername()) ;

        Logger logger  = Logger.getLogger(AuthTokenUtils.class.getName());
        logger.info("User ID: " + userPrincipal.getId() + "UserType: " + userPrincipal.getUserTypeId());

        // or get displayName from userPrincipal
        return builder
                .setIssuedAt(new Date())
                .setExpiration(expireDate)
                .signWith(key())
                .compact();
    }

    public RefreshTokenDto generateRefreshToken(String userName) {
        AppUser appUser = appUserRepo.findByUsername(userName).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        boolean isPresent = refreshTokenService.isRefreshTokenPresent(appUser.getId());
        RefreshTokenDto refreshTokenDto = new RefreshTokenDto();
        refreshTokenDto.setRefreshToken(UUID.randomUUID().toString());
        refreshTokenDto.setExpireTime(Instant.now().plusMillis(60 * 60 * 1000));
        refreshTokenDto.setAppUserId(appUser.getId());

        if (isPresent) {
            System.out.println("on update");
            return refreshTokenService.update(refreshTokenDto, appUser.getId());
        } else {
            System.out.println("on insert");
            return refreshTokenService.save(refreshTokenDto, appUser.getId());
        }
    }

    public boolean verifyRefreshToken(String refreshToken) {
        return refreshTokenService.findByToken(refreshToken).isPresent();
    }
    public RefreshTokenDto getRefreshToken(String refreshToken) {
        return refreshTokenService.findByToken(refreshToken).orElseThrow(
                () -> new RuntimeException("Refresh token not found")
        );
    }
    public String getUsernameById(Long id) {
        return appUserRepo.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        ).getUsername();
    }


    public String getTokenFromRequest(HttpServletRequest request) {
        String token = null;
        String headerAuth = request.getHeader("Authorization");
        if (StringUtils.hasText(headerAuth) && headerAuth.startsWith("Bearer ")) {
            token = headerAuth.substring(7);
        }
        return token;
    }
    public boolean validateJwtToken(String authToken) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key())
                    .build()
                    .parse(authToken);
            return true;

        } catch (ExpiredJwtException e) {
            throw new JwtAuthenticationException(
                    "JWT token is expired",
                    "JWT টোকেনের মেয়াদ শেষ"
            );

        } catch (MalformedJwtException e) {
            throw new JwtAuthenticationException(
                    "Malformed JWT token",
                    "JWT টোকেনটি সঠিক নয়"
            );

        } catch (SignatureException e) {
            throw new JwtAuthenticationException(
                    "Invalid JWT signature",
                    "JWT সিগনেচার সঠিক নয়"
            );

        } catch (UnsupportedJwtException e) {
            throw new JwtAuthenticationException(
                    "JWT token is unsupported",
                    "JWT টোকেনটি সমর্থিত নয়"
            );

        } catch (IllegalArgumentException e) {
            throw new JwtAuthenticationException(
                    "JWT claims string is empty",
                    "JWT ক্লেইম ফাঁকা"
            );
        }
    }
    public Long getUserIdFromJwtToken(String token) {
        Object userId = Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody().get("id");
        return userId != null ? Long.valueOf(userId.toString()) : null;
    }
    public Long getUserIdFromRequest(HttpServletRequest request) {
        return getUserIdFromJwtToken(getTokenFromRequest(request));
    }
    public String getUserNameFromJwtToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    public ParticipantType getRoleFromJwtToken(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody();
        return ParticipantType.valueOf(String.valueOf(claims.get("role")));
    }
    public ParticipantType getRoleFromRequest(HttpServletRequest request) {
        return getRoleFromJwtToken(getTokenFromRequest(request));
    }
    public Long getReferenceIdFromJwtToken(String token) {
        Object refId = Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody().get("referenceId");
        return refId != null ? Long.valueOf(refId.toString()) : null;
    }


    public Long getUserTypeIdFromJwtToken(String token) {
        Claims claims = getAllClaims(token);
        Object userTypeIdObj = claims.get("userTypeId");
        if (userTypeIdObj == null) {
            return null;
        }
        // The claim value might be Integer or String, so handle accordingly
        if (userTypeIdObj instanceof Long) {
            return (Long) userTypeIdObj;
        }
        else if (userTypeIdObj instanceof String) {
            try {
                return Long.parseLong((String) userTypeIdObj);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    public String getDisplayNameFromJwtToken(String token) {
        Claims claims = getAllClaims(token);
        Object displayNameObj = claims.get("displayName");
        if (displayNameObj != null) {
            return displayNameObj.toString();
        }
        return null;
    }
    // Helper method to get all claims from the token
    private Claims getAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


}
