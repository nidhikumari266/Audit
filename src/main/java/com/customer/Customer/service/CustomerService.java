package com.customer.Customer.service;


import com.customer.Customer.entity.Customer;
import com.customer.Customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customer create(Customer customer) {
        System.out.println("Customer ID: " + customer.getId());
        return customerRepository.save(customer);

    }

    public Customer update(Customer customer) {
        return customerRepository.save(customer);
    }
}
