package com.hulkhiretech.payments.service.impl.processor;

import com.hulkhiretech.payments.dao.interfaces.TransactionDao;
import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.entity.TransactionEntity;
import com.hulkhiretech.payments.service.interfaces.TxnStatusProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CreatedStatusProcessor implements TxnStatusProcessor {

    private final TransactionDao transactionDao;

    private final ModelMapper modelMapper;

    @Override
    public TransactionDTO processStatus(TransactionDTO txnDTO) {
        log.info("Processing Created Status");

        TransactionEntity txnEntity= modelMapper.map(txnDTO,TransactionEntity.class);
        log.info("Mapped TransactionEntity: {}", txnEntity);

        int pkId=transactionDao.insertTransaction(txnEntity);
        log.info("Transaction inserted with pkId: {}", pkId);

        txnDTO.setId(pkId);
        log.info("Updated TransactionDTO with generatedId: {}", txnDTO);

        return txnDTO;
    }
}
