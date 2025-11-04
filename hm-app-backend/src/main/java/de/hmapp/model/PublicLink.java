package de.hmapp.model;
import jakarta.persistence.*;
import lombok.Data;
@Entity @Data
public class PublicLink {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(unique=true) private String token;
  private Long liegenschaftId;
}
