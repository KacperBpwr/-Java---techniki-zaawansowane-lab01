package pl.edu.pwr.ztjlab06.lab06.service;

import org.springframework.stereotype.Service;
import pl.edu.pwr.ztjlab06.lab06.entity.*;
import pl.edu.pwr.ztjlab06.lab06.repo.ClientRepository;
import pl.edu.pwr.ztjlab06.lab06.repo.MyOrderRepository;
import pl.edu.pwr.ztjlab06.lab06.repo.OfferRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class OrderService {
    private final MyOrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final OfferRepository offerRepository;
    private final ClockService clockService;


    public OrderService(
            MyOrderRepository orderRepository,
            ClientRepository clientRepository,
            OfferRepository offerRepository,
            ClockService clockService
    ) {
        this.orderRepository = orderRepository;
        this.clientRepository = clientRepository;
        this.offerRepository = offerRepository;
        this.clockService = clockService;
    }

    public MyOrder createOrder(Long clientId, List<Long> offerIds, LocalDate dateFrom, LocalDate dateTo, String address) {

        if (dateTo.isBefore(dateFrom)) {
            throw new IllegalArgumentException("Data końcowa nie może być wcześniejsza niż początkowa.");
        }


        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono klienta."));

        List<Offer> offers = offerRepository.findAllById(offerIds);

        if (offers.size() != offerIds.size()) {
            throw new IllegalArgumentException("Niektóre wybrane oferty nie istnieją.");
        }

        MyOrder order = new MyOrder();
        order.setClient(client);
        order.setDateFrom(dateFrom);
        order.setDateTo(dateTo);
        order.setAddress(address);
        order.setStatus(OrderStatus.WAITING_PAYMENT);
        order.setPaymentDeadline(clockService.getCurrentDate().plusDays(10));


        long days = ChronoUnit.DAYS.between(dateFrom, dateTo) + 1;
        BigDecimal sumFinal = BigDecimal.ZERO;

        for (Offer offer : offers) {
            OrderItem item = new OrderItem();
            item.setOrders(order);
            item.setOffer(offer);
            item.setCount((int)days);
            item.setUnitPrice(offer.getPrice());

            order.getItems().add(item);

            sumFinal = sumFinal.add(offer.getPrice().multiply(BigDecimal.valueOf(days)));
        }

        order.setSum(sumFinal);



        return orderRepository.save(order);
    }

    public List<MyOrder> findAll() {
        return orderRepository.findAll();
    }

    public List<MyOrder> findByClientId(Long clientId) {
        return orderRepository.findByClientId(clientId);
    }

    public MyOrder getById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono zamowienia."));
    }

    public MyOrder cancelOrder(Long orderId) {
        MyOrder order = getById(orderId);

        if (order.getStatus() == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Nie mozna anulowac zrealizowanego zamowienia.");
        }

        order.setStatus(OrderStatus.CANCELED);
        return orderRepository.save(order);
    }

}
