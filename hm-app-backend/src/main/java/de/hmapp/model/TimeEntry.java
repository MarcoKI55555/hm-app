package de.hmapp.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;
@Entity @Data
public class TimeEntry {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private Long userId;
  private Long liegenschaftId;
  private String taskDescription;
  private OffsetDateTime startDatetime;
  private OffsetDateTime endDatetime;
  private boolean isVacation;
  private boolean isSick;
  private String note;
}
