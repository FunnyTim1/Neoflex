package com.example.shoppingcart.controller;

import com.example.shoppingcart.enums.OrderStatus;
import com.example.shoppingcart.model.Customer;
import com.example.shoppingcart.model.Order;
import com.example.shoppingcart.repository.CustomerRepository;
import com.example.shoppingcart.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;

    public OrderController(OrderRepository orderRepo, CustomerRepository customerRepo) {
        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
    }

    // создать заказ
    @PostMapping
    public ResponseEntity<?> create(@RequestParam("customerId") Long customerId,
                                    @RequestParam("paymentMethod") String paymentMethod) {
        Customer c = customerRepo.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerId));
        Order o = new Order();
        o.setCustomer(c);
        o.setPaymentMethod(Enum.valueOf(com.example.shoppingcart.enums.PaymentMethod.class, paymentMethod));
        Order saved = orderRepo.save(o);
        return ResponseEntity.created(URI.create("/api/orders/" + saved.getId())).body(saved.getId());
    }


    // удалить заказ
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!orderRepo.existsById(id)) return ResponseEntity.notFound().build();
        orderRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // поменять статус заказа
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> changeStatus(@PathVariable Long id, @RequestParam String status) {
        return orderRepo.findById(id)
                .map(o -> {
                    o.setOrderStatus(Enum.valueOf(OrderStatus.class, status));
                    orderRepo.save(o);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // отобразить заказ по id
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return orderRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
