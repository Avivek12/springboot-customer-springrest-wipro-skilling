package com.example.springrest.service;

import com.example.springrest.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    public List<Customer> getAllCustomers() {
        
        return List.of(
            new Customer(101, "Jade", "Foo", "jyong@gmail.com", "111-222-3445", "1987-04-13"),
            new Customer(201, "Beck", "Heck", "beck@gmail.com", "999-555-156", "1987-06-09"),
            new Customer(301, "Laura", "Williams", "lwilli@gmail.com", "777-667-290", "1987-06-25")
        );
    }
}