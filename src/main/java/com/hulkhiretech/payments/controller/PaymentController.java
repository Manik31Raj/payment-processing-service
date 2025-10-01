package com.hulkhiretech.payments.controller;

import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.pojo.request.NotificationRequest;
import com.hulkhiretech.payments.pojo.response.TxnResponse;
import com.hulkhiretech.payments.service.interfaces.NotificationService;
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

    private final NotificationService notificationService;

    @PostMapping
    public TxnResponse createTxn(@RequestBody CreateTxnRequest createTxnRequest) {
        log.info("Request received in controller: {}", createTxnRequest);

        TxnResponse response=paymentService.createTxn(createTxnRequest);
        log.info("Response from service: {}", response);

        return response;
    }

    @PostMapping("/{txnReference}/initiate")
    public TxnResponse initiateTxn(@PathVariable String txnReference,@RequestBody InitiateTxnRequest initiateTxnRequest) {
        log.info("Request received in controller: {} || id: {}", initiateTxnRequest,txnReference);

        TxnResponse txnResponse=paymentService.initiateTxn(txnReference, initiateTxnRequest);
        log.info("Response from service: {}", txnResponse);

        return txnResponse;
    }

    @PostMapping("/notifications")
    public String processNotification(@RequestBody NotificationRequest notificationRequest) {

        log.info("Processing payment notification || notificationRequest : {}", notificationRequest);

        notificationService.processNotification(notificationRequest);

        return "Notification processed";
    }

}
