package com.hulkhiretech.payments.controller;

import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.pojo.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.InitateTxnRequest;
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
    public String createTxn(@RequestBody CreateTxnRequest createTxnRequest) {
        log.info("Request received in controller: {}", createTxnRequest);

        String response=paymentService.createTxn(createTxnRequest);
        log.info("Response from service: {}", response);

        return response;
    }

    @PostMapping("/{id}/initiate")
    public String initiateTxn(@PathVariable String id,@RequestBody InitateTxnRequest initateTxnRequest) {
        log.info("Request received in controller: {} || id: {}", initateTxnRequest,id);

        String response=paymentService.initiateTxn(id,initateTxnRequest);
        log.info("Response from service: {}", response);

        return response;
    }
}
