package com.hulkhiretech.payments.util.convertor.idToName;

import com.hulkhiretech.payments.constant.enums.TransactionStatusEnum;
import org.modelmapper.AbstractConverter;

public class TransactionMethodEnumConverterIdToName extends AbstractConverter<Integer, String> {
    @Override
    protected String convert(Integer source) {

        return TransactionStatusEnum.fromId(source).getName();
    }
}

