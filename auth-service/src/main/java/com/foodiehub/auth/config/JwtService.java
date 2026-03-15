package com.foodiehub.auth.config;

import com.foodiehub.auth.entity.AppUser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
	private final SecretKey secretKey;
	private final long expirationMs;

	public JwtService(@Value("${security.jwt.secret}") String secret,
			@Value("${security.jwt.expiration-ms}") long expirationMs) {
		this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.expirationMs = expirationMs;
	}

	public String generateToken(AppUser user) {
		long now = System.currentTimeMillis();
		return Jwts.builder().subject(user.getUsername()).claim("role", user.getRole()).issuedAt(new Date(now))
				.expiration(new Date(now + expirationMs)).signWith(secretKey).compact();
	}
}
