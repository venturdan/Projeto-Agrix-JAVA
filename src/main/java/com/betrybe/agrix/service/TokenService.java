package com.betrybe.agrix.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Service for managing JWT tokens.
 */
@Service
public class TokenService {

  private final Algorithm algorithm;

  /**
   * Constructs a TokenService with the specified secret.
   *
   * @param secret the secret key for token generation
   */
  public TokenService(@Value("${api.security.token.secret}") String secret) {
    this.algorithm = Algorithm.HMAC256(secret);
  }

  /**
   * Generates a JWT token for the given username.
   *
   * @param username the username for which the token is generated
   * @return a signed JWT token
   */
  public String generateToken(String username) {
    return JWT.create()
        .withSubject(username)
        .withExpiresAt(calculateExpiration())
        .sign(algorithm);
  }

  private Instant calculateExpiration() {
    return Instant.now().plus(2, ChronoUnit.HOURS);
  }

  /**
   * Validates the provided JWT token and returns the username.
   *
   * @param token the JWT token to validate
   * @return the username extracted from the token
   */
  public String validateToken(String token) {
    return JWT.require(algorithm)
        .build()
        .verify(token)
        .getSubject();
  }
}
