package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.service.factory.PaymentStatusFactory;
import com.hulkhiretech.payments.service.interfaces.PaymentStatusService;
import com.hulkhiretech.payments.service.interfaces.TxnStatusProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentStatusServiceImpl implements PaymentStatusService {

    private final PaymentStatusFactory statusFactory;

    @Override
    public TransactionDTO processStatus(TransactionDTO txnDTO) {
        log.info("Processing status for txnStatusId: {}", txnDTO);

        TxnStatusProcessor statusProcessor= statusFactory.getStatusProcessor(txnDTO.getTxnStatusId());
        log.info("Retrieved StatusProcessor: {}", statusProcessor);

        if(statusProcessor == null) {
            throw new IllegalArgumentException("Invalid txnStatusId: " + txnDTO.getTxnStatusId());
        }

        TransactionDTO response=statusProcessor.processStatus(txnDTO);
        log.info("Status processed: {}", response);

        return response;
    }
}
