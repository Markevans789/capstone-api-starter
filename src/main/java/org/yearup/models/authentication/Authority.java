package org.yearup.models.authentication;

import java.util.Objects;

public class Authority {
   private String name;

   // Constructor
   public Authority(String name) {
      this.name = name;
   }

   // Getter
   public String getName() {
      return name;
   }

   // Setter
   public void setName(String name) {
      this.name = name;
   }

   // Compare two Authority objects
   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      Authority authority = (Authority) o;
      return name.equals(authority.name);
   }

   @Override
   public int hashCode() {
      return Objects.hash(name);
   }

   @Override
   public String toString() {
      return "Authority{" +
              "name='" + name + '\'' +
              '}';
   }
}
