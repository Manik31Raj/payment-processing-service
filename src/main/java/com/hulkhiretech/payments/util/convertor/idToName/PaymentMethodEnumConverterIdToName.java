package com.hulkhiretech.payments.util.convertor.idToName;

import com.hulkhiretech.payments.constant.enums.PaymentMethodEnum;
import org.modelmapper.AbstractConverter;

public class PaymentMethodEnumConverterIdToName extends AbstractConverter<Integer, String> {
    @Override
    protected String convert(Integer source) {
        return PaymentMethodEnum.fromId(source).getName();
    }
}

