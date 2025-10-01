package com.hulkhiretech.payments.dao.interfaces;

import com.hulkhiretech.payments.entity.TransactionEntity;

public interface TransactionDao {

    public Integer insertTransaction(TransactionEntity txn);

    public TransactionEntity getTransactionByReference(String txnReference);

    public  Integer updateTransactionDetailByTxnReference(TransactionEntity txn);

    public TransactionEntity getTransactionByProviderReference(String providerReference, int providerId);
}
