package com.order.controller;

import com.order.entity.Orders;
import com.order.model.CustomerResponse;
import com.order.service.CustomerService;
import com.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private OrderService orderService;

    @PostMapping("/orders/placeOrder")
    public ResponseEntity<?> postOrder(@RequestBody Orders newOrder){

        CustomerResponse custResponse = customerService.getCustomer(newOrder.getCustomerId());

       /* if(custResponse.getErrorMsg()!=null && custResponse.getErrorMsg().contains("Customer Not Found")){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(custResponse.getErrorMsg());
        } else if(custResponse.getErrorMsg()!=null && custResponse.getErrorMsg().contains("Customer service Temporarily Unavailable")){
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Customer service Temporarily Unavailable. Please try later");
        }*/

        if (custResponse.isError()) {//instead of comparing message comparing statuscode
            switch (custResponse.getErrorCode()) {
                case "NOT_FOUND":
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(custResponse);
                case "SERVICE_UNAVAILABLE":
                    return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(custResponse);
            }
        }

        return ResponseEntity.ok("Order placed for customer : " + orderService.createOrder(newOrder));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Orders>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}
