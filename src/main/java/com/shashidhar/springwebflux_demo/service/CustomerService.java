package com.shashidhar.springwebflux_demo.service;

import com.shashidhar.springwebflux_demo.dao.CustomerDao;
import com.shashidhar.springwebflux_demo.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerDao dao;

    public List<Customer> loadAllCustomers() {
        long start = System.currentTimeMillis();
        List<Customer> customers = dao.getCustomers();
        long end = System.currentTimeMillis();
        System.out.println("Time taken to load all customers : " + (end - start) + " ms");
        return customers;
    }
    public Flux<Customer> loadAllCustomersStream() {
        long start = System.currentTimeMillis();
        Flux<Customer> customers = dao.getCustomersStream();
        long end = System.currentTimeMillis();
        System.out.println("Time taken to load all customers : " + (end - start) + " ms");
        return customers;
    }
}
