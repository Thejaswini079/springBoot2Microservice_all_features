package com.customer.service;

import com.customer.entity.Customer;

import java.util.*;

public interface CustomerService {

    List<Customer> fetchAllCustomers();
    Optional<Customer> getCustomerById(Long id);
    Customer createCustomer(Customer newCustomer);
    Customer updateCustomer(Customer customer, Long id);
    String deleteCustomer(Long id);
    Customer getCustomerByEmail(String email);

}
