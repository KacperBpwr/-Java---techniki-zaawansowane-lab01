package pl.edu.pwr.ztjlab06.lab06.service;

import org.springframework.stereotype.Service;
import pl.edu.pwr.ztjlab06.lab06.entity.Activity;
import pl.edu.pwr.ztjlab06.lab06.entity.ActivityType;
import pl.edu.pwr.ztjlab06.lab06.entity.MyOrder;
import pl.edu.pwr.ztjlab06.lab06.entity.OrderStatus;
import pl.edu.pwr.ztjlab06.lab06.repo.ActivityRepository;
import pl.edu.pwr.ztjlab06.lab06.repo.MyOrderRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class DeliveryService {

    private final MyOrderRepository myOrderRepository;
    private final ActivityRepository activityRepository;
    private final ClockService clockService;

    public DeliveryService(
            MyOrderRepository myOrderRepository,
            ActivityRepository activityRepository,
            ClockService clockService
    ) {
        this.myOrderRepository = myOrderRepository;
        this.activityRepository = activityRepository;
        this.clockService = clockService;
    }

    public Activity registerDelivery(Long orderId) {
        return registerDelivery(orderId, clockService.getCurrentDate());
    }

    public Activity registerDelivery(Long orderId, LocalDate deliveryDate) {
        MyOrder order = myOrderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zamowienia."));

        if (order.getStatus() != OrderStatus.PAID) {
            throw new IllegalStateException("Dostawe mozna zrealizowac dopiero po oplaceniu zamowienia.");
        }

        if (deliveryDate.isBefore(order.getDateFrom()) || deliveryDate.isAfter(order.getDateTo())) {
            throw new IllegalArgumentException("Data dostawy jest poza zakresem zamowienia.");
        }

        boolean alreadyDelivered = activityRepository.existsByOrderIdAndActivityTypeAndDate(
                orderId,
                ActivityType.DELIVERY,
                deliveryDate
        );

        if (alreadyDelivered) {
            throw new IllegalStateException("Dostawa dla tego dnia zostala juz zarejestrowana.");
        }

        Activity activity = new Activity();
        activity.setOrder(order);
        activity.setActivityType(ActivityType.DELIVERY);
        activity.setDate(deliveryDate);
        activity.setAmount(BigDecimal.ZERO);

        Activity savedActivity = activityRepository.save(activity);

        long deliveredDays = activityRepository.countByOrderIdAndActivityType(orderId, ActivityType.DELIVERY);
        long orderedDays = ChronoUnit.DAYS.between(order.getDateFrom(), order.getDateTo()) + 1;

        if (deliveredDays >= orderedDays) {
            order.setStatus(OrderStatus.COMPLETED);
            myOrderRepository.save(order);
        }

        return savedActivity;
    }
}
