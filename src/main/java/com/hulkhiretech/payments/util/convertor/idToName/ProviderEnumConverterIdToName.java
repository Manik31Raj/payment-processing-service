package com.hulkhiretech.payments.util.convertor.idToName;

import com.hulkhiretech.payments.constant.enums.ProviderEnum;
import org.modelmapper.AbstractConverter;

public class ProviderEnumConverterIdToName extends AbstractConverter<Integer, String> {
    @Override
    protected String convert(Integer source) {

        return ProviderEnum.fromId(source).getName();
    }
}

