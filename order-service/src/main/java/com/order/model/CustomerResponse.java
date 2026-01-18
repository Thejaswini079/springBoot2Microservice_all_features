package com.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public @Data class CustomerResponse {

    private Customer customer;
    private boolean isError;
    private String errorMsg;
    private String errorCode;

}
