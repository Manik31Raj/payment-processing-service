package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
import com.hulkhiretech.payments.dao.interfaces.TransactionDao;
import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.http.HttpServiceEngine;
import com.hulkhiretech.payments.pojo.request.CreateTxnRequest;
import com.hulkhiretech.payments.pojo.response.TxnResponse;
import com.hulkhiretech.payments.service.helper.StripeProviderCreatePaymentHelper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class PaymentServiceImplTest {

    @Mock
    private PaymentStatusServiceImpl paymentStatusServiceImpl;

    @Mock
    private  ModelMapper modelMapper;

    @Mock
    private  TransactionDao transactionDao;

    @Mock
    private  HttpServiceEngine httpServiceEngine;

    @Mock
    private  StripeProviderCreatePaymentHelper stripeProviderCreatePaymentHelper;

    @InjectMocks
    private PaymentServiceImpl paymentServiceImpl;

    @Test
    public void testCreateTxn() {

        CreateTxnRequest createTxnRequest = new CreateTxnRequest();
        TransactionDTO transactionDTO = new TransactionDTO();

        when(modelMapper.map(createTxnRequest, TransactionDTO.class))
                .thenReturn(transactionDTO);

        when(paymentStatusServiceImpl.processStatus(transactionDTO))
                .thenReturn(transactionDTO);

        TxnResponse txnResponse =paymentServiceImpl.createTxn(createTxnRequest);
        assertNotNull(txnResponse);
        assertNotNull(txnResponse.getTxnReference());
        assertNotNull(txnResponse.getTxnStatus());
        assertNull(txnResponse.getRedirectUrl());

        assertEquals(36, txnResponse.getTxnReference().length());
        assertEquals("CREATED", txnResponse.getTxnStatus());

        assertDoesNotThrow(() -> UUID.fromString(txnResponse.getTxnReference()));

        assertTrue(Arrays.stream(TransactionStatusEnum.values())
        .anyMatch(status -> status.name().equals(txnResponse.getTxnStatus())));

        verify(modelMapper, times(1)).map(createTxnRequest, TransactionDTO.class);
        verify(paymentStatusServiceImpl, times(1)).processStatus(transactionDTO);
        verifyNoMoreInteractions(modelMapper,paymentStatusServiceImpl);

        log.info("Test createTxn method");
    }
}
