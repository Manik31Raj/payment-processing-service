package com.hulkhiretech.payments.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class TransactionDTO {
    private Integer id; //created by DB
    private Timestamp creationDate; //DB creation time
    private Integer retryCount;
    private String providerReference; // reference from the payment provider creation{null}
    private String errorCode;
    private String errorMessage;

    //incoming from client (should think about these below fields)
    private Integer userId;

    private String paymentMethod;
    private String provider;
    private String paymentType;
    private BigDecimal amount;
    private String currency;
    private String merchantTransactionReference;


    private String txnStatus;
    private String txnReference; // unique reference for the transaction


}
