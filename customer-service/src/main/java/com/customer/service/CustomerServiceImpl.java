package com.customer.service;

import com.customer.entity.Customer;
import com.customer.exception.CustomerAlreadyExistsException;
import com.customer.exception.CustomerNotFoundException;
import com.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * @return
     */
    @Override
    public List<Customer> fetchAllCustomers() {
        return customerRepository.findAll();
    }

    /**
     * @param id
     * @return
     */
    @Override
    public Optional<Customer> getCustomerById(Long id) {
        Optional<Customer> cust = customerRepository.findById(id);//here Optional know if empty what to return but adding custome exception
        if(cust.isEmpty()){
            throw new CustomerNotFoundException(id);
        }
        return cust;
    }

    /*
    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No customer with id : "+ id));
    }*/ // here directly returning cutomer so throwing custom exception

    /**
     * @param newCustomer
     * @return
     */
    @Override
    public Customer createCustomer(Customer newCustomer) {
        Customer customerByEmail = customerRepository.getCustomerByEmail(newCustomer.getEmail());
        if(customerByEmail != null){
            throw new CustomerAlreadyExistsException(newCustomer.getEmail());
        }
        return customerRepository.save(newCustomer);
    }

    /**
     * @param updatecustomer
     * @param id
     * @return
     */
    @Override
    public Customer updateCustomer(Customer updatecustomer, Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        Customer custObj = null;
        if(customer.isPresent()){
            custObj = customer.get();
            custObj.setEmail(updatecustomer.getEmail());
            custObj.setName(updatecustomer.getName());
            custObj.setLocation(updatecustomer.getLocation());
        }
        return  customerRepository.save(custObj);
    }

    /**
     * @param id
     * @return
     */
    @Override
    public String deleteCustomer(Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        Customer custObj = null;
        String deleteMsg = null;
        if(customer.isPresent()){
            custObj = customer.get();
            customerRepository.delete(custObj);
            deleteMsg = "Customer Successfully deleted for id:"+id;
        }
        return deleteMsg;
    }

    /**
     * @param email
     * @return
     */
    @Override
    public Customer getCustomerByEmail(String email) {
        return customerRepository.getCustomerByEmail(email);
    }
}

