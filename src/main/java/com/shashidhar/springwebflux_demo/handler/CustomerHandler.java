package com.shashidhar.springwebflux_demo.handler;

import com.shashidhar.springwebflux_demo.dao.CustomerDao;
import com.shashidhar.springwebflux_demo.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerHandler {
    @Autowired
    private CustomerDao dao;
    public Mono<ServerResponse> loadCustomers(ServerRequest request) {
        Flux<Customer> customerList = dao.getCustomerList();
        return ServerResponse.ok().body(customerList, Customer.class);
    }
    public Mono<ServerResponse> findCustomer(ServerRequest request) {
        Integer customerId = Integer.valueOf(request.pathVariable("input"));

        Mono<Customer> next = dao.getCustomerList().filter(c -> c.getId() == customerId).next();
        return ServerResponse.ok().body(next, Customer.class);
    }
    public Mono<ServerResponse> saveCustomer(ServerRequest request) {
        Mono<Customer> customerMono = request.bodyToMono(Customer.class);
        Mono<String> map = customerMono.map(dto -> dto.getId() + ":" + dto.getName());

        return ServerResponse.ok().body(map, String.class);
    }



}
