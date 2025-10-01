package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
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

        TransactionStatusEnum statusEnum= TransactionStatusEnum.fromName(txnDTO.getTxnStatus());

        TxnStatusProcessor statusProcessor= statusFactory.getStatusProcessor(statusEnum);
        log.info("Retrieved StatusProcessor: {}", statusProcessor);

        if(statusProcessor == null) {
            throw new IllegalArgumentException("Invalid txnStatusId: " + txnDTO.getTxnStatus());
        }

        TransactionDTO response=statusProcessor.processStatus(txnDTO);
        log.info("Status processed: {}", response);

        return response;
    }
}
