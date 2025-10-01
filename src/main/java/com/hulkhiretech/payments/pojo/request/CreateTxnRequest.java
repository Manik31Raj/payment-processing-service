package com.hulkhiretech.payments.pojo.request;


import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreateTxnRequest {

    private Integer userId;
    private String paymentMethod;
    private String provider;
    private String paymentType;

    private BigDecimal amount;
    private String currency;
    private String merchantTransactionReference;
}
