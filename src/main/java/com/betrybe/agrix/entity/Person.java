package com.betrybe.agrix.entity;

import com.betrybe.agrix.security.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Entity representing a person in the system.
 */
@Entity
public class Person implements UserDetails {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true)
  private String username;

  private String password;

  private String role;

  /**
   * Default constructor for Person.
   */
  public Person() {}

  /**
   * Constructs a new Person with specified username, password, and role.
   *
   * @param username the username of the person
   * @param password the password of the person
   * @param role     the role of the person
   */
  public Person(String username, String password, String role) {
    this.username = username;
    this.password = password;
    this.role = role;
  }

  /**
   * Gets the ID of the person.
   *
   * @return the ID of the person
   */
  public Long getId() {
    return id;
  }

  /**
   * Sets the ID of the person.
   *
   * @param id the new ID
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * Gets the role of the person.
   *
   * @return the role of the person
   */
  public String getRole() {
    return role;
  }

  /**
   * Sets the role of the person.
   *
   * @param role the new role
   */
  public void setRole(String role) {
    this.role = role;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    if (role == null || role.isBlank()) {
      return List.of();
    }

    String normalizedRole = role.trim().toUpperCase();
    String authority;

    try {
      authority = Role.valueOf(normalizedRole).getName();
    } catch (IllegalArgumentException e) {
      authority = normalizedRole.startsWith("ROLE_")
          ? normalizedRole
          : "ROLE_" + normalizedRole;
    }

    return List.of(new SimpleGrantedAuthority(authority));
  }

  /**
   * Sets the password of the person.
   *
   * @param password the new password
   */
  public void setPassword(String password) {
    this.password = password;
  }

  @Override
  public String getPassword() {
    return this.password;
  }

  /**
   * Sets the username of the person.
   *
   * @param username the new username
   */
  public void setUsername(String username) {
    this.username = username;
  }

  @Override
  public String getUsername() {
    return this.username;
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return true;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Person person = (Person) o;
    return Objects.equals(id, person.id)
        &&
        Objects.equals(username, person.username)
        &&
        Objects.equals(password, person.password)
        &&
        Objects.equals(role, person.role);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, username, password, role);
  }
}
