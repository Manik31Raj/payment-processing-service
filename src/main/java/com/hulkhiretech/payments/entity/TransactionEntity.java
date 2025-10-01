package com.hulkhiretech.payments.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class TransactionEntity {
    private Integer id; //created by DB
    private Timestamp creationDate; //DB creation time
    private Integer retryCount;
    private String providerReference; // reference from the payment provider creation{null}
    private String errorCode;
    private String errorMessage;

    //incoming from client (should think about these below fields)
    private Integer userId;
    private Integer paymentMethodId;
    private Integer providerId;
    private Integer paymentTypeId;
    private BigDecimal amount;
    private String currency;
    private String merchantTransactionReference;


    private Integer txnStatusId;
    private String txnReference; // unique reference for the transaction


}
