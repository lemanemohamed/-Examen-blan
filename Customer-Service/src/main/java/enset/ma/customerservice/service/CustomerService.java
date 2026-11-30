package enset.ma.customerservice.service;

import enset.ma.customerservice.entities.Customer;
import enset.ma.customerservice.repositories.CustomerRepos;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private CustomerRepos customerRepos;
    public CustomerService(CustomerRepos customerRepos) {
        this.customerRepos = customerRepos;
    }


    public List<Customer> getallcustomer(){
        return customerRepos.findAll();
    }
    public Customer getcustommerbyid(String id){
        return customerRepos.findById(id).orElseThrow();
    }
    public void savecustomer(Customer customer){
        customerRepos.save(customer);
    }
}

