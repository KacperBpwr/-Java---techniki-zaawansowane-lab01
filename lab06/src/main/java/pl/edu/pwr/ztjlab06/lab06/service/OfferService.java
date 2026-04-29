package pl.edu.pwr.ztjlab06.lab06.service;

import org.springframework.stereotype.Service;
import pl.edu.pwr.ztjlab06.lab06.entity.MealType;
import pl.edu.pwr.ztjlab06.lab06.entity.Offer;
import pl.edu.pwr.ztjlab06.lab06.repo.OfferRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OfferService {

    private final OfferRepository offerRepository;

    public OfferService(OfferRepository offerRepository) {
        this.offerRepository = offerRepository;
    }

    public Offer createOffer(MealType mealType, String name, BigDecimal price) {
        validatePrice(price);

        Offer offer = new Offer();
        offer.setMealType(mealType);
        offer.setName(name);
        offer.setPrice(price);

        return offerRepository.save(offer);
    }

    public List<Offer> findAll() {
        return offerRepository.findAll();
    }

    public List<Offer> findByMealType(MealType mealType) {
        return offerRepository.findByMealType(mealType);
    }

    public Offer getById(Long offerId) {
        return offerRepository.findById(offerId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono oferty."));
    }

    public Offer updateOffer(Long offerId, MealType mealType, String name, BigDecimal price) {
        validatePrice(price);

        Offer offer = getById(offerId);
        offer.setMealType(mealType);
        offer.setName(name);
        offer.setPrice(price);

        return offerRepository.save(offer);
    }

    public void deleteOffer(Long offerId) {
        if (!offerRepository.existsById(offerId)) {
            throw new IllegalArgumentException("Nie znaleziono oferty.");
        }

        offerRepository.deleteById(offerId);
    }

    private void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Cena musi byc wieksza od zera.");
        }
    }
}
