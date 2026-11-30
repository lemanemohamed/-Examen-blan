package enset.ma.orderservice.web;

import enset.ma.orderservice.entity.Order;
import enset.ma.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-service")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public List<Order> getallorder() {
        return orderService.getallorder();
    }

    @GetMapping("/orders/{id}")
    public Order getorderbyid(@PathVariable Long id) {
        return orderService.getorderbyid(id);
    }

    @PostMapping("/orders")
    public void saveorder(@RequestBody Order order) {
        orderService.saveorder(order);
    }

    @DeleteMapping("/orders/{id}")
    public void deleteorder(@PathVariable Long id) {
        orderService.deleteorder(id);
    }
}
