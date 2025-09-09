package com.hulkhiretech.payments.pojo.request;


import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreateTxnRequest {

    private Integer userId;
    private Integer paymentMethodId;
    private Integer providerId;
    private Integer paymentTypeId;
    private BigDecimal amount;
    private String currency;
    private String merchantTransactionReference;
}
