package com.bookshop.batighor.utils.jwt;

import com.bookshop.batighor.security.CustomUserDetails;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    @Value( "${jwt.secretKey}" )
    private String key;

    @Value( "${jwt.expiration}" )
    private long jwtExpiration;

    private SecretKey generateKey() {
        return Keys.hmacShaKeyFor(key.getBytes(StandardCharsets.UTF_8));
    }

    private String generateToken(CustomUserDetails customUserDetails, Long expirationTimeInMilliseconds) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationTimeInMilliseconds);

        Map<String, Object> claims = new HashMap<>();
        claims.put( "email", customUserDetails.getUser().getEmail() );
        claims.put( "role", customUserDetails.getUser().getRole() );
        claims.put( "name", customUserDetails.getUser().getName() );
        claims.put( "id", customUserDetails.getUser().getId() );

        return Jwts.builder()
                .setClaims( claims )
                .setIssuedAt( now )
                .setExpiration( expiryDate )
                .signWith( generateKey() )
                .compact();
    }

    public String generateAccessToken( CustomUserDetails customUserDetails ) {
        return generateToken( customUserDetails, jwtExpiration);
    }
}
