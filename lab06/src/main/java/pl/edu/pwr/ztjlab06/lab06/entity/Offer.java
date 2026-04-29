package pl.edu.pwr.ztjlab06.lab06.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@Entity
public class Offer {
    @Id
    @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private MealType mealType;
    private String name;

    private BigDecimal price;

}
