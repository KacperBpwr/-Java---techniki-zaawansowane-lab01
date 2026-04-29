package pl.edu.pwr.ztjlab06.lab06.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.edu.pwr.ztjlab06.lab06.entity.Activity;
import pl.edu.pwr.ztjlab06.lab06.entity.ActivityType;

import java.time.LocalDate;
import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findByOrderId(Long orderId);

    boolean existsByOrderIdAndActivityTypeAndDate(Long orderId, ActivityType activityType, LocalDate date);

    long countByOrderIdAndActivityType(Long orderId, ActivityType activityType);
}
