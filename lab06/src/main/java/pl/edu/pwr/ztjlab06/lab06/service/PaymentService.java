package pl.edu.pwr.ztjlab06.lab06.service;

import org.springframework.stereotype.Service;
import pl.edu.pwr.ztjlab06.lab06.entity.Activity;
import pl.edu.pwr.ztjlab06.lab06.entity.ActivityType;
import pl.edu.pwr.ztjlab06.lab06.entity.MyOrder;
import pl.edu.pwr.ztjlab06.lab06.entity.OrderStatus;
import pl.edu.pwr.ztjlab06.lab06.repo.ActivityRepository;
import pl.edu.pwr.ztjlab06.lab06.repo.MyOrderRepository;

import java.math.BigDecimal;

@Service
public class PaymentService {
    private final MyOrderRepository myOrderRepository;
    private final ActivityRepository activityRepository;
    private final ClockService clockService;

    public PaymentService(
            MyOrderRepository myOrderRepository,
            ActivityRepository activityRepository,
            ClockService clockService
    ) {
        this.myOrderRepository = myOrderRepository;
        this.activityRepository = activityRepository;
        this.clockService = clockService;
    }

    public void registerPayment(Long orderId, BigDecimal amount) {
        MyOrder order = myOrderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zamowienia."));

        if (amount == null) {
            throw new IllegalArgumentException("Kwota wplaty nie moze byc pusta.");
        }

        if (order.getStatus() != OrderStatus.WAITING_PAYMENT) {
            throw new IllegalStateException("Wplate mozna zarejestrowac tylko dla zamowienia oczekujacego na platnosc.");
        }

        if (amount.compareTo(order.getSum()) != 0) {
            throw new IllegalArgumentException("Wplata musi pokrywac calosc zamowienia.");
        }

        Activity activity = new Activity();
        activity.setOrder(order);
        activity.setActivityType(ActivityType.PAYMENT);
        activity.setAmount(amount);
        activity.setDate(clockService.getCurrentDate());

        order.setStatus(OrderStatus.PAID);

        activityRepository.save(activity);
        myOrderRepository.save(order);
    }
}
