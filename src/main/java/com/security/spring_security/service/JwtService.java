package com.security.spring_security.service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;

import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.hibernate.annotations.CurrentTimestamp;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.HashMap;
import java.util.function.Function;

@Service
public class JwtService {
    // String secretKey="TmV3U2VjcmV0S2V5Rm9ySldUU29uZ2luZ21hc2sgZmF2b3I=";// either use hardcoded
    private String secretKey;
    public JwtService(){

        secretKey=generateSecretKey();
    }

    public String generateSecretKey() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
            SecretKey secretKey = keyGen.generateKey();
            System.out.println("Secret Key : " + secretKey.toString());
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        } catch (NoSuchAlgorithmException e)
        {
            throw new RuntimeException("Error generating secret key", e); }
    }


public String generateToken(String username) {
    HashMap<String, Object> claims = new HashMap<>();
    return Jwts.builder()
            .setClaims(claims)
            .setSubject(username)
            .setIssuedAt(new Date(System.currentTimeMillis()))
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 3))
            .signWith(getKey(), SignatureAlgorithm.HS256).compact();

}

    private Key getKey() {
        // 3. Convert your String secret into a Byte Array
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);

        // 1 & 2. Use the Keys class to create the HMAC SHA Key
        return Keys.hmacShaKeyFor(keyBytes);
    }


    public boolean validateToken(String token, UserDetails userDetails) {
        // 1. Extract the name from the token
        final String userName = extractUsername(token);

        // 2. Check: Is the name correct AND is the token still "alive"?
        return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Helper 1: Checks if the current time is past the expiration time
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Helper 2: Uses your Generic "Laser" to pick out the Expiration Date
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        // 1. Get all the data first
        final Claims claims = extractAllClaims(token);
        // 2. Use the 'Resolver' to pick the specific piece we want
        return claimResolver.apply(claims);
    }
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()           // 1. Start the decoding machine
                .setSigningKey(getKey())       // 2. Add our Secret Key for safety
                .build()                       // 3. Ready the parser
                .parseClaimsJws(token)         // 4. Decode and Verify the signature
                .getBody();                    // 5. Return the data (The Body)
    }
}
