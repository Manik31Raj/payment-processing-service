package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.pojo.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.InitateTxnRequest;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    @Override
    public String createTxn(CreateTxnRequest createTxnRequest) {
        log.info("Creating payment...");
        log.info("Payment details: {}", createTxnRequest);
        return "Payment created from service";
    }

    @Override
    public String initiateTxn(String id, InitateTxnRequest initateTxnRequest) {
        log.info("Initiating payment for id: {} ", id);
        log.info("Initiate payment details: {}", initateTxnRequest);
        return "Payment initiated from service  || id: " + id;
    }

}
