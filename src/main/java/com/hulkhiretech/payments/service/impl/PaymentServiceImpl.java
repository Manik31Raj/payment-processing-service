package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
import com.hulkhiretech.payments.dao.interfaces.TransactionDao;
import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.entity.TransactionEntity;
import com.hulkhiretech.payments.http.HttpRequest;
import com.hulkhiretech.payments.http.HttpServiceEngine;
import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.pojo.response.TxnResponse;
import com.hulkhiretech.payments.service.helper.StripeProviderCreatePaymentHelper;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import com.hulkhiretech.payments.stripeProvider.PaymentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentStatusServiceImpl paymentStatusService;

    private final ModelMapper modelMapper;

    private final TransactionDao transactionDao;

    private  final HttpServiceEngine httpServiceEngine;

    private final StripeProviderCreatePaymentHelper stripeProviderCreatePaymentHelper;

    @Override
    public TxnResponse createTxn(CreateTxnRequest createTxnRequest) {
        log.info("Creating payment...");
        log.info("Payment details: {}", createTxnRequest);

        TransactionDTO txnDTO = modelMapper.map(createTxnRequest, TransactionDTO.class);
        log.info("Mapped TransactionDTO: {}", txnDTO);

        String txnStatus = TransactionStatusEnum.CREATED.name(); // status ID for "Created"
        String txnReference = generateUniqueTxnRef();  //UUID

        txnDTO.setTxnStatus(txnStatus);
        txnDTO.setTxnReference(txnReference);
        log.info("Final TransactionDTO to be saved : {}", txnDTO);

        TransactionDTO response=paymentStatusService.processStatus(txnDTO);
        log.info("Response from PaymentStatusService: {}", response);

        TxnResponse txnResponse = new TxnResponse();
        txnResponse.setTxnStatus(response.getTxnStatus());
        txnResponse.setTxnReference(response.getTxnReference());

        log.info("CreateTxnResponse: {}", txnResponse);

        return txnResponse;
    }

    private String generateUniqueTxnRef() {
        return UUID.randomUUID().toString();
    }

    @Override
    public TxnResponse initiateTxn(String txnReference, InitiateTxnRequest initiateTxnRequest) {
        log.info("Initiating payment for txnReference: {}", txnReference);

        TransactionEntity txnEntity=transactionDao.getTransactionByReference(txnReference);
        TransactionDTO txnDTO=modelMapper.map(txnEntity,TransactionDTO.class);
        log.info("Mapped TransactionDTO from Entity: {}", txnDTO);

        txnDTO.setTxnStatus(TransactionStatusEnum.INITIATED.name());
        txnDTO =paymentStatusService.processStatus(txnDTO);
        log.info("Updated txnDTO to initiated: {}", txnDTO);

        HttpRequest httpRequest =stripeProviderCreatePaymentHelper.prepareHttpRequest(initiateTxnRequest);
        log.info("Prepared HttpRequest for InitialTxnRequest: {}", initiateTxnRequest);

        ResponseEntity<String> response=httpServiceEngine.makeHttpCall(httpRequest);
        log.info("Prepared HttpRequest: {}", httpRequest);

        PaymentResponse successResponse=stripeProviderCreatePaymentHelper.processResponse(response);
        log.info("Received PaymentResponse from Stripe: {}", successResponse);

        txnDTO.setTxnStatus(TransactionStatusEnum.PENDING.name());
        txnDTO.setProviderReference(successResponse.getId());

        txnDTO= paymentStatusService.processStatus(txnDTO);
        log.info("Updated txnDTO to pending: {}", txnDTO);

        TxnResponse txnResponse=new TxnResponse();
        txnResponse.setTxnReference(txnDTO.getTxnReference());
        txnResponse.setTxnStatus(txnDTO.getTxnStatus());
        txnResponse.setRedirectUrl(successResponse.getUrl());
        log.info("InitiateTxnResponse: {}", txnResponse);

        return txnResponse;
    }

}
