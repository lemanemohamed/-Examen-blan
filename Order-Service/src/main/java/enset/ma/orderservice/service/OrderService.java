package enset.ma.orderservice.service;

import enset.ma.orderservice.entity.Order;
import enset.ma.orderservice.repository.OrderRepos;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private OrderRepos orderRepos;

    public OrderService(OrderRepos orderRepos) {
        this.orderRepos = orderRepos;
    }

    public List<Order> getallorder() {
        return orderRepos.findAll();
    }

    public Order getorderbyid(Long id) {
        return orderRepos.findById(id).orElseThrow();
    }

    public void saveorder(Order order) {
        orderRepos.save(order);
    }

    public void deleteorder(Long id) {
        orderRepos.deleteById(id);
    }
}
