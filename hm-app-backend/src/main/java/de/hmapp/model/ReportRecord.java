package de.hmapp.model;
import jakarta.persistence.*;
import lombok.Data;
@Entity @Data
public class ReportRecord {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private Long liegenschaftId;
  private Long hausmeisterId;
  private String month;
  private String filePath;
}
