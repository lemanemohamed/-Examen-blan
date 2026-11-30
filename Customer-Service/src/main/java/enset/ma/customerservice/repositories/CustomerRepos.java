package enset.ma.customerservice.repositories;

import enset.ma.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepos extends JpaRepository<Customer,String> {
    List<Customer> findAllById(String id);
}
