package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.pojo.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.InitateTxnRequest;

public interface PaymentService {

    public String createTxn(CreateTxnRequest createTxnRequest);

    public String initiateTxn(String id, InitateTxnRequest initateTxnRequest);
}
