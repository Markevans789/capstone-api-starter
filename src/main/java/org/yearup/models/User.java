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

