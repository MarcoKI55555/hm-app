package de.hmapp.model;
import jakarta.persistence.*;
import lombok.Data;
@Entity @Data
public class AppUser {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(unique=true) private String email;
  private String password;
  private String name;
  private String role; // hausverwaltung, hausmeister, vbr
  private String logoUrl;
}
