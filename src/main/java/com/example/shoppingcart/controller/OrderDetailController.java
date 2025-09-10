package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.Order;
import com.example.shoppingcart.model.OrderDetail;
import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.repository.OrderDetailRepository;
import com.example.shoppingcart.repository.OrderRepository;
import com.example.shoppingcart.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/order-details")
public class OrderDetailController {

    private final OrderDetailRepository detailRepo;
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderDetailController(OrderDetailRepository detailRepo, OrderRepository orderRepo, ProductRepository productRepo) {
        this.detailRepo = detailRepo;
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    // добавить позицию
    @PostMapping
    public ResponseEntity<?> add(@RequestParam Long orderId,
                                 @RequestParam Long productId,
                                 @RequestParam Integer quantity,
                                 @RequestParam(required = false) BigDecimal price) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));

        OrderDetail d = new OrderDetail();
        d.setOrder(order);
        d.setProduct(product);
        d.setQuantity(quantity);
        d.setPrice(price != null ? price : product.getPrice());
        OrderDetail saved = detailRepo.save(d);
        return ResponseEntity.created(URI.create("/api/order-details/" + saved.getId())).body(saved.getId());
    }

    // удалить позицию
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!detailRepo.existsById(id)) return ResponseEntity.notFound().build();
        detailRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // отобразить все позиции по order_id
    @GetMapping
    public ResponseEntity<List<OrderDetail>> byOrder(@RequestParam("orderId") Long orderId) {
        return ResponseEntity.ok(detailRepo.findByOrder_Id(orderId));
    }
}
