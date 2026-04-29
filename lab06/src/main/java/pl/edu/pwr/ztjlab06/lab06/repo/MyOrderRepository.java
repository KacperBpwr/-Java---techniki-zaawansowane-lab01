package pl.edu.pwr.ztjlab06.lab06.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.edu.pwr.ztjlab06.lab06.entity.MyOrder;
import pl.edu.pwr.ztjlab06.lab06.entity.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public interface MyOrderRepository extends JpaRepository<MyOrder, Long> {
    List<MyOrder> findByClientId(Long clientId);

    List<MyOrder> findByStatus(OrderStatus status);

    List<MyOrder> findByStatusAndPaymentDeadlineLessThanEqual(OrderStatus status, LocalDate paymentDeadline);
}
