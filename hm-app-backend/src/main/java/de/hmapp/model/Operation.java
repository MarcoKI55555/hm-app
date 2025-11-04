package de.hmapp.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;
@Entity @Data
public class Operation {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private Long liegenschaftId;
  private String titel;
  private String ort;
  @Column(columnDefinition="TEXT") private String beschreibung;
  private String priority;
  private String status;
  private String photoUrl;
  private OffsetDateTime createdAt;
}
