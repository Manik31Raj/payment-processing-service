package com.hulkhiretech.payments.service.factory;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
import com.hulkhiretech.payments.service.impl.processor.CreatedStatusProcessor;
import com.hulkhiretech.payments.service.impl.processor.InitiatedStatusProcessor;
import com.hulkhiretech.payments.service.impl.processor.PendingStatusProcessor;
import com.hulkhiretech.payments.service.interfaces.TxnStatusProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.valves.CrawlerSessionManagerValve;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentStatusFactory {

    private final ApplicationContext context;

    public TxnStatusProcessor getStatusProcessor(TransactionStatusEnum statusEnum) {
        log.info("Fetching Status Processor for txnStatusId: {}", statusEnum);

        switch (statusEnum) {
            case CREATED:
                log.info("Returning CreatedStatusProcessor");
                return context.getBean(CreatedStatusProcessor.class);
            case INITIATED:
                log.info("Returning InitiatedStatusProcessor");
                return context.getBean(InitiatedStatusProcessor.class);
            case PENDING:
                log.info("Returning PendingStatusProcessor");
                return context.getBean(PendingStatusProcessor.class);
            default:
                return null;
        }
    }
}
