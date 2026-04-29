package pl.edu.pwr.ztjlab06.lab06.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pl.edu.pwr.ztjlab06.lab06.entity.MyOrder;
import pl.edu.pwr.ztjlab06.lab06.entity.OrderStatus;
import pl.edu.pwr.ztjlab06.lab06.repo.MyOrderRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReminderService {

    private static final Logger paymentReminderLogger = LoggerFactory.getLogger("paymentReminders");

    private final MyOrderRepository myOrderRepository;
    private final ClockService clockService;

    public ReminderService(MyOrderRepository myOrderRepository, ClockService clockService) {
        this.myOrderRepository = myOrderRepository;
        this.clockService = clockService;
    }

    public List<MyOrder> sendPaymentReminders(int daysBeforeDeadline) {
        if (daysBeforeDeadline < 0) {
            throw new IllegalArgumentException("Liczba dni nie moze byc ujemna.");
        }

        LocalDate currentDate = clockService.getCurrentDate();
        LocalDate reminderLimit = currentDate.plusDays(daysBeforeDeadline);

        List<MyOrder> orders = myOrderRepository.findByStatusAndPaymentDeadlineLessThanEqual(
                OrderStatus.WAITING_PAYMENT,
                reminderLimit
        );

        for (MyOrder order : orders) {
            logPaymentReminder(order, currentDate);
        }

        return orders;
    }

    private void logPaymentReminder(MyOrder order, LocalDate currentDate) {
        paymentReminderLogger.warn(
                "Monit platnosci: dataAplikacji={}, orderId={}, clientId={}, klient={} {}, terminPlatnosci={}, kwota={}",
                currentDate,
                order.getId(),
                order.getClient().getId(),
                order.getClient().getName(),
                order.getClient().getSurname(),
                order.getPaymentDeadline(),
                order.getSum()
        );
    }
}
