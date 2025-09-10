package com.hulkhiretech.payments.config;

import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.entity.TransactionEntity;
import com.hulkhiretech.payments.util.convertor.nameToId.PaymentMethodEnumConverter;
import com.hulkhiretech.payments.util.convertor.nameToId.PaymentTypeEnumConverter;
import com.hulkhiretech.payments.util.convertor.nameToId.ProviderEnumConverter;
import com.hulkhiretech.payments.util.convertor.nameToId.TransactionMethodEnumConverter;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);

        Converter<String, Integer> paymentMethodEnumConverter = new PaymentMethodEnumConverter();
        Converter<String, Integer> provideEnumConverter = new ProviderEnumConverter();
        Converter<String, Integer> paymentTypeEnumConverter = new PaymentTypeEnumConverter();
        Converter<String, Integer> transactionMethodEnumConverter = new TransactionMethodEnumConverter();

        modelMapper.addMappings(new PropertyMap<TransactionDTO, TransactionEntity>() {
            @Override
            protected void configure() {
                using(paymentMethodEnumConverter).map(source.getPaymentMethod(), destination.getPaymentMethodId());
                using(provideEnumConverter).map(source.getProvider(),destination.getProviderId());
                using(paymentTypeEnumConverter).map(source.getPaymentType(),destination.getPaymentTypeId());
                using(transactionMethodEnumConverter).map(source.getTxnStatus(),destination.getTxnStatusId());
            }
        });

        return modelMapper;
    }
}
