package com.hulkhiretech.payments.util.convertor.nameToId;

import com.hulkhiretech.payments.constant.enums.PaymentTypeEnum;
import org.modelmapper.AbstractConverter;

public class PaymentTypeEnumConverter extends AbstractConverter<String, Integer> {
    @Override
    protected Integer convert(String source) {

        return PaymentTypeEnum.fromName(source).getId();
    }
}

