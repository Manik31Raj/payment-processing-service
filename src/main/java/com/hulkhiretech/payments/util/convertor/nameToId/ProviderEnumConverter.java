package com.hulkhiretech.payments.util.convertor.nameToId;

import com.hulkhiretech.payments.constant.enums.ProviderEnum;
import org.modelmapper.AbstractConverter;

public class ProviderEnumConverter extends AbstractConverter<String, Integer> {
    @Override
    protected Integer convert(String source) {

        return ProviderEnum.fromName(source).getId();
    }
}

