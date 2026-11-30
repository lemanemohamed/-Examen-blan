package enset.ma.orderservice.repository;

import enset.ma.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepos extends JpaRepository<Order,Long> {
}
