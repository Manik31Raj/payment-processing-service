package com.hulkhiretech.payments.util.convertor.idToName;

import com.hulkhiretech.payments.constant.enums.PaymentTypeEnum;
import org.modelmapper.AbstractConverter;

public class PaymentTypeEnumConverterIdToName extends AbstractConverter<Integer, String> {
    @Override
    protected String convert(Integer source) {

        return PaymentTypeEnum.fromId(source).getName();
    }
}

