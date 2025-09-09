package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.pojo.response.CreateTxnResponse;

public interface PaymentService {

    public CreateTxnResponse createTxn(CreateTxnRequest createTxnRequest);

    public TransactionDTO initiateTxn(String id, InitiateTxnRequest initiateTxnRequest);
}
