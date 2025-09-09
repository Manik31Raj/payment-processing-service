package com.hulkhiretech.payments.controller;

import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.pojo.response.CreateTxnResponse;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(Constant.V1_PAYMENTS)
@RequiredArgsConstructor
public class PaymentController {


    private final PaymentService paymentService;
    @PostMapping
    public CreateTxnResponse createTxn(@RequestBody CreateTxnRequest createTxnRequest) {
        log.info("Request received in controller: {}", createTxnRequest);

        CreateTxnResponse response=paymentService.createTxn(createTxnRequest);
        log.info("Response from service: {}", response);

        return response;
    }

    @PostMapping("/{txnReference}/initiate")
    public TransactionDTO initiateTxn(@PathVariable String txnReference,@RequestBody InitiateTxnRequest initiateTxnRequest) {
        log.info("Request received in controller: {} || id: {}", initiateTxnRequest,txnReference);

        TransactionDTO response=paymentService.initiateTxn(txnReference, initiateTxnRequest);
        log.info("Response from service: {}", response);

        return response;
    }
}
