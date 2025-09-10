package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.pojo.response.CreateTxnResponse;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentStatusServiceImpl paymentStatusService;

    private final ModelMapper modelMapper;

    @Override
    public CreateTxnResponse createTxn(CreateTxnRequest createTxnRequest) {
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

        CreateTxnResponse createTxnResponse = new CreateTxnResponse();
        createTxnResponse.setTxnStatus(response.getTxnStatus());
        createTxnResponse.setTxnReference(response.getTxnReference());

        log.info("CreateTxnResponse: {}", createTxnResponse);

        return createTxnResponse;
    }

    private String generateUniqueTxnRef() {
        return UUID.randomUUID().toString();
    }

    @Override
    public TransactionDTO initiateTxn(String id, InitiateTxnRequest initiateTxnRequest) {
        log.info("Initiating payment for id: {} ", id);

        String txnStatus = TransactionStatusEnum.INITIATED.name(); // status ID for "Initiated"

        TransactionDTO txnDTO = new TransactionDTO();
        txnDTO.setTxnStatus(txnStatus);

        TransactionDTO response = paymentStatusService.processStatus(txnDTO);
        log.info("Response from PaymentStatusService: {}", response);

        log.info("Initiate payment details: {}", initiateTxnRequest);
        return response;
    }

}
