package com.hulkhiretech.payments.service.interfaces;

import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.pojo.response.TxnResponse;

public interface PaymentService {

    public TxnResponse createTxn(CreateTxnRequest createTxnRequest);

    public TxnResponse initiateTxn(String txnReference, InitiateTxnRequest initiateTxnRequest);

}
