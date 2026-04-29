package pl.edu.pwr.ztjlab06.lab06.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import pl.edu.pwr.ztjlab06.lab06.entity.MealType;
import pl.edu.pwr.ztjlab06.lab06.entity.Role;
import pl.edu.pwr.ztjlab06.lab06.repo.ClientRepository;
import pl.edu.pwr.ztjlab06.lab06.repo.OfferRepository;
import pl.edu.pwr.ztjlab06.lab06.service.ClientService;
import pl.edu.pwr.ztjlab06.lab06.service.OfferService;

import java.math.BigDecimal;

@Component
@Order(1)
public class DataInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final OfferRepository offerRepository;
    private final ClientService clientService;
    private final OfferService offerService;

    public DataInitializer(
            ClientRepository clientRepository,
            OfferRepository offerRepository,
            ClientService clientService,
            OfferService offerService
    ) {
        this.clientRepository = clientRepository;
        this.offerRepository = offerRepository;
        this.clientService = clientService;
        this.offerService = offerService;
    }

    @Override
    public void run(String... args) {
        if (clientRepository.count() == 0) {
            clientService.createClient("Admin", "Systemowy", Role.ADMIN);
            clientService.createClient("Jan", "Kowalski", Role.USER);
            clientService.createClient("Anna", "Nowak", Role.USER);
        }

        if (offerRepository.count() == 0) {
            offerService.createOffer(MealType.BREAKFAST, "Sniadanie standard", new BigDecimal("18.00"));
            offerService.createOffer(MealType.BREAKFAST, "Sniadanie fit", new BigDecimal("22.00"));
            offerService.createOffer(MealType.BREAKFAST, "Sniadanie premium", new BigDecimal("28.00"));

            offerService.createOffer(MealType.LUNCH, "Obiad domowy", new BigDecimal("34.00"));
            offerService.createOffer(MealType.LUNCH, "Obiad wegetarianski", new BigDecimal("32.00"));
            offerService.createOffer(MealType.LUNCH, "Obiad premium", new BigDecimal("45.00"));

            offerService.createOffer(MealType.DINNER, "Kolacja lekka", new BigDecimal("24.00"));
            offerService.createOffer(MealType.DINNER, "Kolacja sport", new BigDecimal("30.00"));
            offerService.createOffer(MealType.DINNER, "Kolacja premium", new BigDecimal("38.00"));
        }
    }
}
