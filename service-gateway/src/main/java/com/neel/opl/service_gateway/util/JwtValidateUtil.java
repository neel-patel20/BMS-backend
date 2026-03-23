package com.neel.opl.service_gateway.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;

@Component
public class JwtValidateUtil {

    private final String secret="VQ8PqaN_tJUZq1c6Z0N5P2O-odPB4e7-zgEkyUZYYWc";


    public Claims extractClaims(String token) {



        byte[] decode = Decoders.BASE64URL.decode(secret);

        SecretKey key = Keys.hmacShaKeyFor(decode);

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean isTokenValid(String token) {
        try {
            extractClaims(token);
            return true;
        } catch (ExpiredJwtException e) {
            System.out.println("Token expired");
        } catch (MalformedJwtException e) {
            System.out.println("Malformed token");
        } catch (UnsupportedJwtException e) {
            System.out.println("Unsupported token");
        } catch (SecurityException e) {
            System.out.println("Invalid signature");
        } catch (Exception e) {
            System.out.println("Unknown token error: " + e.getMessage());
        }
        return false;
    }
}
