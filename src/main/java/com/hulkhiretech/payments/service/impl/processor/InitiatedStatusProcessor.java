package com.hulkhiretech.payments.service.impl.processor;

import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.service.interfaces.TxnStatusProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InitiatedStatusProcessor implements TxnStatusProcessor {

    @Override
    public TransactionDTO processStatus(TransactionDTO txnDTO) {
        log.info("Processing Initiated Status");

        return txnDTO;
    }
}
