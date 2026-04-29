package pl.edu.pwr.ztjlab06.lab06.console;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import pl.edu.pwr.ztjlab06.lab06.entity.Client;
import pl.edu.pwr.ztjlab06.lab06.entity.MealType;
import pl.edu.pwr.ztjlab06.lab06.entity.MyOrder;
import pl.edu.pwr.ztjlab06.lab06.entity.Offer;
import pl.edu.pwr.ztjlab06.lab06.entity.Role;
import pl.edu.pwr.ztjlab06.lab06.service.ClientService;
import pl.edu.pwr.ztjlab06.lab06.service.ClockService;
import pl.edu.pwr.ztjlab06.lab06.service.DeliveryService;
import pl.edu.pwr.ztjlab06.lab06.service.OfferService;
import pl.edu.pwr.ztjlab06.lab06.service.OrderService;
import pl.edu.pwr.ztjlab06.lab06.service.PaymentService;
import pl.edu.pwr.ztjlab06.lab06.service.ReminderService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

@Component
@Order(2)
public class ConsoleMenu implements CommandLineRunner {

    private final ClientService clientService;
    private final OfferService offerService;
    private final OrderService orderService;
    private final PaymentService paymentService;
    private final DeliveryService deliveryService;
    private final ReminderService reminderService;
    private final ClockService clockService;
    private final Scanner scanner = new Scanner(System.in);

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public ConsoleMenu(
            ClientService clientService,
            OfferService offerService,
            OrderService orderService,
            PaymentService paymentService,
            DeliveryService deliveryService,
            ReminderService reminderService,
            ClockService clockService
    ) {
        this.clientService = clientService;
        this.offerService = offerService;
        this.orderService = orderService;
        this.paymentService = paymentService;
        this.deliveryService = deliveryService;
        this.reminderService = reminderService;
        this.clockService = clockService;
    }

    @Override
    public void run(String... args) {
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt("Wybor: ");

            try {
                switch (choice) {
                    case 1 -> login();
                    case 2 -> showCurrentDate();
                    case 3 -> moveTime();
                    case 0 -> running = false;
                    default -> System.out.println("Nieznana opcja.");
                }
            } catch (RuntimeException exception) {
                System.out.println("Blad: " + exception.getMessage());
            }
        }

        System.out.println("Koniec pracy aplikacji.");
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("=== Catering ===");
        System.out.println("Data aplikacji: " + clockService.getCurrentDate());
        System.out.println("1. Zaloguj jako uzytkownik z bazy");
        System.out.println("2. Pokaz aktualna date aplikacji");
        System.out.println("3. Przesun czas aplikacji");
        System.out.println("0. Wyjscie");
    }

    private void login() {
        showClients();
        Long clientId = readLong("Podaj id uzytkownika: ");
        Client client = clientService.getById(clientId);

        if (client.getRole() == Role.ADMIN) {
            adminMenu(client);
        } else {
            userMenu(client);
        }
    }

    private void userMenu(Client client) {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Tryb USER: " + client.getName() + " " + client.getSurname() + " ===");
            System.out.println("1. Pokaz oferty");
            System.out.println("2. Zloz zamowienie");
            System.out.println("3. Pokaz moje zamowienia");
            System.out.println("4. Oplac zamowienie");
            System.out.println("0. Powrot");

            int choice = readInt("Wybor: ");

            try {
                switch (choice) {
                    case 1 -> showOffers();
                    case 2 -> createOrder(client);
                    case 3 -> showOrders(orderService.findByClientId(client.getId()));
                    case 4 -> payOrder(client);
                    case 0 -> running = false;
                    default -> System.out.println("Nieznana opcja.");
                }
            } catch (RuntimeException exception) {
                System.out.println("Blad: " + exception.getMessage());
            }
        }
    }

    private void adminMenu(Client admin) {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== Tryb ADMIN: " + admin.getName() + " " + admin.getSurname() + " ===");
            System.out.println("1. Pokaz klientow");
            System.out.println("2. Dodaj klienta");
            System.out.println("3. Edytuj klienta");
            System.out.println("4. Pokaz oferty");
            System.out.println("5. Dodaj oferte");
            System.out.println("6. Edytuj oferte");
            System.out.println("7. Pokaz wszystkie zamowienia");
            System.out.println("8. Anuluj zamowienie");
            System.out.println("9. Zarejestruj dostawe");
            System.out.println("10. Wyslij monity platnosci");
            System.out.println("0. Powrot");

            int choice = readInt("Wybor: ");

            try {
                switch (choice) {
                    case 1 -> showClients();
                    case 2 -> createClient();
                    case 3 -> updateClient();
                    case 4 -> showOffers();
                    case 5 -> createOffer();
                    case 6 -> updateOffer();
                    case 7 -> showOrders(orderService.findAll());
                    case 8 -> cancelOrder();
                    case 9 -> registerDelivery();
                    case 10 -> sendPaymentReminders();
                    case 0 -> running = false;
                    default -> System.out.println("Nieznana opcja.");
                }
            } catch (RuntimeException exception) {
                System.out.println("Blad: " + exception.getMessage());
            }
        }
    }

    private void showCurrentDate() {
        System.out.println("Aktualna data aplikacji: " + clockService.getCurrentDate());
    }

    private void moveTime() {
        System.out.println("1. Przesun do przodu o dni");
        System.out.println("2. Cofnij o dni");
        int choice = readInt("Wybor: ");
        long days = readLong("Liczba dni: ");

        if (choice == 1) {
            System.out.println("Nowa data: " + clockService.moveDaysForward(days));
        } else if (choice == 2) {
            System.out.println("Nowa data: " + clockService.moveDaysBackward(days));
        } else {
            System.out.println("Nieznana opcja.");
        }
    }

    private void showClients() {
        List<Client> clients = clientService.findAll();

        System.out.println();
        System.out.println("Klienci/uzytkownicy:");
        for (Client client : clients) {
            System.out.printf(
                    "%d | %s %s | %s%n",
                    client.getId(),
                    client.getName(),
                    client.getSurname(),
                    client.getRole()
            );
        }
    }

    private void createClient() {
        String name = readLine("Imie: ");
        String surname = readLine("Nazwisko: ");
        Role role = readRole();

        Client client = clientService.createClient(name, surname, role);
        System.out.println("Dodano klienta/uzytkownika o id: " + client.getId());
    }

    private void updateClient() {
        showClients();
        Long id = readLong("Id klienta do edycji: ");
        String name = readLine("Nowe imie: ");
        String surname = readLine("Nowe nazwisko: ");
        Role role = readRole();

        clientService.updateClient(id, name, surname, role);
        System.out.println("Zaktualizowano klienta.");
    }

    private Role readRole() {
        System.out.println("1. USER");
        System.out.println("2. ADMIN");
        int choice = readInt("Rola: ");

        return choice == 2 ? Role.ADMIN : Role.USER;
    }

    private void showOffers() {
        List<Offer> offers = offerService.findAll();

        System.out.println();
        System.out.println("Oferty:");
        for (Offer offer : offers) {
            System.out.printf(
                    "%d | %s | %s | %s zl%n",
                    offer.getId(),
                    offer.getMealType(),
                    offer.getName(),
                    offer.getPrice()
            );
        }
    }

    private void createOffer() {
        MealType mealType = readMealType();
        String name = readLine("Nazwa menu: ");
        BigDecimal price = readBigDecimal("Cena za jeden dzien: ");

        Offer offer = offerService.createOffer(mealType, name, price);
        System.out.println("Dodano oferte o id: " + offer.getId());
    }

    private void updateOffer() {
        showOffers();
        Long id = readLong("Id oferty do edycji: ");
        MealType mealType = readMealType();
        String name = readLine("Nowa nazwa menu: ");
        BigDecimal price = readBigDecimal("Nowa cena za jeden dzien: ");

        offerService.updateOffer(id, mealType, name, price);
        System.out.println("Zaktualizowano oferte.");
    }

    private MealType readMealType() {
        System.out.println("1. BREAKFAST");
        System.out.println("2. LUNCH");
        System.out.println("3. DINNER");
        int choice = readInt("Typ posilku: ");

        return switch (choice) {
            case 1 -> MealType.BREAKFAST;
            case 2 -> MealType.LUNCH;
            case 3 -> MealType.DINNER;
            default -> throw new IllegalArgumentException("Nieznany typ posilku.");
        };
    }

    private void createOrder(Client client) {
        showOffers();
        List<Long> offerIds = readOfferIds();
        LocalDate dateFrom = readDate("Data od (dd-MM-yyyy): ");
        LocalDate dateTo = readDate("Data do (dd-MM-yyyy): ");
        String address = readLine("Adres dostawy: ");

        MyOrder order = orderService.createOrder(client.getId(), offerIds, dateFrom, dateTo, address);
        System.out.println("Utworzono zamowienie o id: " + order.getId());
        System.out.println("Kwota do zaplaty: " + order.getSum() + " zl");
        System.out.println("Termin platnosci: " + order.getPaymentDeadline());
    }

    private List<Long> readOfferIds() {
        String rawIds = readLine("Podaj id ofert po przecinku, np. 1,4,7: ");
        String[] parts = rawIds.split(",");
        List<Long> ids = new ArrayList<>();

        for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                ids.add(Long.parseLong(trimmed));
            }
        }

        if (ids.isEmpty()) {
            throw new IllegalArgumentException("Trzeba wybrac co najmniej jedna oferte.");
        }

        return ids;
    }

    private void showOrders(List<MyOrder> orders) {
        System.out.println();
        System.out.println("Zamowienia:");

        if (orders.isEmpty()) {
            System.out.println("Brak zamowien.");
            return;
        }

        for (MyOrder order : orders) {
            System.out.printf(
                    "%d | klient: %s %s | %s - %s | status: %s | termin platnosci: %s | kwota: %s zl | adres: %s%n",
                    order.getId(),
                    order.getClient().getName(),
                    order.getClient().getSurname(),
                    order.getDateFrom(),
                    order.getDateTo(),
                    order.getStatus(),
                    order.getPaymentDeadline(),
                    order.getSum(),
                    order.getAddress()
            );
        }
    }

    private void payOrder(Client client) {
        showOrders(orderService.findByClientId(client.getId()));
        Long orderId = readLong("Id zamowienia do oplacenia: ");
        MyOrder order = orderService.getById(orderId);

        if (!order.getClient().getId().equals(client.getId())) {
            throw new IllegalArgumentException("To zamowienie nie nalezy do zalogowanego uzytkownika.");
        }

        System.out.println("Do zaplaty: " + order.getSum() + " zl");
        BigDecimal amount = readBigDecimal("Kwota wplaty: ");
        paymentService.registerPayment(orderId, amount);
        System.out.println("Zarejestrowano wplate.");
    }

    private void cancelOrder() {
        showOrders(orderService.findAll());
        Long orderId = readLong("Id zamowienia do anulowania: ");
        orderService.cancelOrder(orderId);
        System.out.println("Anulowano zamowienie.");
    }

    private void registerDelivery() {
        showOrders(orderService.findAll());
        Long orderId = readLong("Id zamowienia: ");
        System.out.println("1. Data aplikacji");
        System.out.println("2. Inna data");
        int choice = readInt("Wybor: ");

        if (choice == 1) {
            deliveryService.registerDelivery(orderId);
        } else if (choice == 2) {
            LocalDate date = readDate("Data dostawy (dd-MM-yyyy): ");
            deliveryService.registerDelivery(orderId, date);
        } else {
            throw new IllegalArgumentException("Nieznana opcja.");
        }

        System.out.println("Zarejestrowano dostawe.");
    }

    private void sendPaymentReminders() {
        int daysBeforeDeadline = readInt("Ile dni przed terminem platnosci przypominac: ");
        List<MyOrder> remindedOrders = reminderService.sendPaymentReminders(daysBeforeDeadline);
        System.out.println("Zapisano monity do logs/payment-reminders.log. Liczba monitow: " + remindedOrders.size());
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException exception) {
                System.out.println("Podaj liczbe calkowita.");
            }
        }
    }

    private Long readLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(readLine(prompt));
            } catch (NumberFormatException exception) {
                System.out.println("Podaj liczbe calkowita.");
            }
        }
    }

    private BigDecimal readBigDecimal(String prompt) {
        while (true) {
            try {
                return new BigDecimal(readLine(prompt).replace(",", "."));
            } catch (NumberFormatException exception) {
                System.out.println("Podaj kwote, np. 25.50.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(readLine(prompt), DATE_FORMATTER);
            } catch (RuntimeException exception) {
                System.out.println("Podaj date w formacie dd-MM-yyyy.");
            }
        }
    }
}
