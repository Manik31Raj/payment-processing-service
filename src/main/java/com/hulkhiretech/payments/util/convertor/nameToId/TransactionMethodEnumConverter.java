package com.hulkhiretech.payments.util.convertor.nameToId;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
import org.modelmapper.AbstractConverter;

public class TransactionMethodEnumConverter extends AbstractConverter<String, Integer> {
    @Override
    protected Integer convert(String source) {
        return TransactionStatusEnum.fromName(source).getId();
    }
}

