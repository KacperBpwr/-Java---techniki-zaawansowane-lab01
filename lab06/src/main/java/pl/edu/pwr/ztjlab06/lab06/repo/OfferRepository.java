package pl.edu.pwr.ztjlab06.lab06.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.edu.pwr.ztjlab06.lab06.entity.MealType;
import pl.edu.pwr.ztjlab06.lab06.entity.Offer;

import java.util.List;

public interface OfferRepository extends JpaRepository<Offer, Long> {
    List<Offer> findByMealType(MealType mealType);
}
