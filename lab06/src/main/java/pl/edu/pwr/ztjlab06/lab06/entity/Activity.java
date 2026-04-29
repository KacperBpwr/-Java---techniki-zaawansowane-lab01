package pl.edu.pwr.ztjlab06.lab06.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Activity {
    @Id
    @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private ActivityType activityType;

    private LocalDate date;
    private BigDecimal amount;

    @ManyToOne
    private MyOrder order;

}
