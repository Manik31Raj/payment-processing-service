package com.hulkhiretech.payments.config;

import com.hulkhiretech.payments.dto.TransactionDTO;
import com.hulkhiretech.payments.entity.TransactionEntity;
import com.hulkhiretech.payments.util.convertor.idToName.PaymentMethodEnumConverterIdToName;
import com.hulkhiretech.payments.util.convertor.idToName.PaymentTypeEnumConverterIdToName;
import com.hulkhiretech.payments.util.convertor.idToName.ProviderEnumConverterIdToName;
import com.hulkhiretech.payments.util.convertor.idToName.TransactionMethodEnumConverterIdToName;
import com.hulkhiretech.payments.util.convertor.nameToId.PaymentMethodEnumConverter;
import com.hulkhiretech.payments.util.convertor.nameToId.PaymentTypeEnumConverter;
import com.hulkhiretech.payments.util.convertor.nameToId.ProviderEnumConverter;
import com.hulkhiretech.payments.util.convertor.nameToId.TransactionMethodEnumConverter;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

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

        Converter<Integer, String> paymentMethodIdToName = new PaymentMethodEnumConverterIdToName();
        Converter<Integer, String> providerEnumIdToName = new ProviderEnumConverterIdToName();
        Converter<Integer, String> paymentTypeEnumIdToName = new PaymentTypeEnumConverterIdToName();
        Converter<Integer, String> transactionMethodIdToName = new TransactionMethodEnumConverterIdToName();

        modelMapper.addMappings(new PropertyMap<TransactionEntity, TransactionDTO>() {
            @Override
            protected void configure() {
                using(paymentMethodIdToName).map(source.getPaymentMethodId(), destination.getPaymentMethod());
                using(providerEnumIdToName).map(source.getProviderId(), destination.getProvider());
                using(paymentTypeEnumIdToName).map(source.getPaymentTypeId(), destination.getPaymentType());
                using(transactionMethodIdToName).map(source.getTxnStatusId(), destination.getTxnStatus());
            }
        });

        return modelMapper;
    }
    @Bean
    @LoadBalanced
    RestClient.Builder loadBalancedRestClientBuilder() {
        return RestClient.builder();
    }

}
