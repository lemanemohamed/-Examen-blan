package enset.ma.customerservice.web;

import enset.ma.customerservice.entities.Customer;
import enset.ma.customerservice.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-service")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @GetMapping("/customer")
    public List<Customer> findall(){
        return customerService.getallcustomer();
    }
    @GetMapping("/customer/{id}")
    public Customer findById(@PathVariable String id){
        return customerService.getcustommerbyid(id);
    }
    @PostMapping("/customers")
    public void save(@RequestBody Customer customer){
        customerService.savecustomer(customer);
    }
}
