package com.order.service;

import com.order.client.CustomerClient;
import com.order.model.Customer;
import com.order.model.CustomerResponse;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerClient customerClient;

    @CircuitBreaker(name = "customerServiceCB", fallbackMethod = "fallbackGetCustomer")
    public CustomerResponse getCustomer(Long id){

        CustomerResponse custResp = new CustomerResponse();
        Customer customerById = customerClient.getCustomerById(id);

        if(customerById != null){
            custResp.setCustomer(customerById);
            custResp.setError(false);
        }else {
            custResp.setCustomer(null);
            custResp.setError(true);
            custResp.setErrorMsg("Customer Not Found"); //this else block is redundant as our customer service will never return 200ok with null customer object
        }//for safer condition we added. as we throw he custome exception with 404 when customer is not there so feign exception circuitbreker call back is invoked
        return custResp;
    }

    public CustomerResponse fallbackGetCustomer(Long id, Throwable t){

        CustomerResponse custResp = new CustomerResponse();
        custResp.setError(true);
        custResp.setCustomer(null);

        if(t instanceof FeignException.NotFound){//this way
            custResp.setErrorMsg("Customer Not Found");
            custResp.setErrorCode("NOT_FOUND");
        }else if (t instanceof FeignException){//or this way
            FeignException ex = (FeignException) t;
            if(ex.status() == 500) {
                custResp.setErrorMsg("Customer service Temporarily Unavailable, Please try later.");
                custResp.setErrorCode("SERVICE_UNAVAILABLE");
            }
        }
        return  custResp;
    }


}
