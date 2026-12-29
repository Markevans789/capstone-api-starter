package org.yearup.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.yearup.models.authentication.Authority;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "user_id")
   private int id;

   @Column(name = "username")
   private String username;

   @JsonIgnore
   @Column(name = "hashed_password")
   private String password;

   @Column(name = "role")
   private String role;

   @JsonIgnore
   @Transient
   private boolean activated;

   @Transient
   private Set<Authority> authorities = new HashSet<>();

   // Default constructor
   public User() {
      this.activated = true;
   }

   // Constructor with parameters
   public User(int id, String username,
               String password, String authorities) {

      this.id = id;
      this.username = username;
      this.password = password;
      this.activated = true;

      setAuthorities(authorities);
   }

   // Load user roles after retrieving from database
   @PostLoad
   private void onLoad() {

      this.activated = true;
      setAuthorities(this.role);
   }

   // Getters and Setters

   public int getId() {
      return id;
   }

   public void setId(int id) {
      this.id = id;
   }

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getPassword() {
      return password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public boolean isActivated() {
      return activated;
   }

   public void setActivated(boolean activated) {
      this.activated = activated;
   }

   public Set<Authority> getAuthorities() {
      return authorities;
   }

   public void setAuthorities(Set<Authority> authorities) {

      this.authorities = new HashSet<>();

      if (authorities != null) {
         this.authorities.addAll(authorities);
      }
   }

   // Convert role string into authorities
   public void setAuthorities(String authorities) {

      this.role = authorities;

      this.authorities.clear();

      if (authorities == null || authorities.isBlank()) {
         return;
      }

      String[] roles = authorities.split(",");

      for (String r : roles) {
         addRole(r);
      }
   }

   // Add a role
   public void addRole(String role) {

      if (role == null || role.isBlank()) {
         return;
      }

      String cleanedRole = role.trim();

      String authority = cleanedRole.startsWith("ROLE_")
              ? cleanedRole
              : "ROLE_" + cleanedRole;

      this.authorities.add(new Authority(authority));
   }

   // Get the user's role
   @JsonIgnore
   public String getRole() {

      if (!authorities.isEmpty()) {

         for (Authority authority : authorities) {
            return authority.getName().toUpperCase();
         }
      }

      return "ROLE_USER";
   }

   // Compare users by ID
   @Override
   public boolean equals(Object o) {

      if (this == o) {
         return true;
      }

      if (!(o instanceof User)) {
         return false;
      }

      User user = (User) o;

      return id == user.id
              && activated == user.activated
              && Objects.equals(username, user.username)
              && Objects.equals(password, user.password)
              && Objects.equals(authorities, user.authorities);
   }

   // Generate hash code
   @Override
   public int hashCode() {

      return Objects.hash(
              id,
              username,
              password,
              activated,
              authorities
      );
   }

   // Display user information
   @Override
   public String toString() {

      return "User{" +
              "id=" + id +
              ", username='" + username + '\'' +
              ", activated=" + activated +
              ", authorities=" + authorities +
              '}';
   }
}
