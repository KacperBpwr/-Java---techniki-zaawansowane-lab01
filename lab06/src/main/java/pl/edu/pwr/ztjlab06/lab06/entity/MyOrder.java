package pl.edu.pwr.ztjlab06.lab06.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class MyOrder {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Client client;

    private LocalDate dateFrom;
    private LocalDate dateTo;
    private LocalDate paymentDeadline;

    private String address;
    private BigDecimal sum;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @OneToMany(mappedBy = "orders", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();


}
