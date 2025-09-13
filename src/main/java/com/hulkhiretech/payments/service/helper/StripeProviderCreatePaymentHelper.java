package com.hulkhiretech.payments.service.helper;

import com.hulkhiretech.payments.constant.ErrorCodeEnum;
import com.hulkhiretech.payments.exception.ProcessingException;
import com.hulkhiretech.payments.http.HttpRequest;
import com.hulkhiretech.payments.pojo.request.InitiateTxnRequest;
import com.hulkhiretech.payments.stripeProvider.CreatePaymentRequest;
import com.hulkhiretech.payments.stripeProvider.PaymentResponse;
import com.hulkhiretech.payments.util.convertor.Json.JsonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class StripeProviderCreatePaymentHelper {

    @Value("${stripe-provider.create-payment-url}")
    private String createPaymentUrl;

    private final ModelMapper modelMapper;

    private final JsonUtil jsonUtil;

    public HttpRequest prepareHttpRequest(InitiateTxnRequest initiateTxnRequest) {

        log.info("Preparing HTTP request for Stripe payment creation...");

        HttpHeaders httpheaders=new HttpHeaders();
        httpheaders.setContentType(MediaType.APPLICATION_JSON);

        CreatePaymentRequest reqObj =modelMapper.map
                (initiateTxnRequest, CreatePaymentRequest.class);

        String reqJson=jsonUtil.convertObjectToJson(reqObj);
        log.info("Converted InitiateTxnRequest to CreatePaymentRequest JSON: {}", reqJson);

        if(reqJson==null || reqJson.isEmpty())
        {
            throw new ProcessingException(
                    ErrorCodeEnum.UNABLE_TO_INITIATE_PAYMENT.getErrorCode(),
                    ErrorCodeEnum.UNABLE_TO_INITIATE_PAYMENT.getErrorMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
                );
        }

        HttpRequest httpRequest=HttpRequest.builder()
                .httpMethod(HttpMethod.POST)
                .url(createPaymentUrl)
                .httpHeaders(httpheaders)
                .requestBody(reqJson)
                .build();

        log.info("Prepared HttpRequest: {}", httpRequest);

        return httpRequest;
    }

    public PaymentResponse processResponse(ResponseEntity<String> response) {
        log.info("Processing response from Stripe payment creation...");
        if(response.getStatusCode().equals(HttpStatus.OK)){
            PaymentResponse resObj = jsonUtil.convertJsonToObject(
                    response.getBody(),
                    PaymentResponse.class
            );

            log.info("Converted response JSON to PaymentResponse object: {}", resObj);

            if(resObj!=null
                    && resObj.getId()!=null
                    && !resObj.getUrl().isEmpty()){
                log.info("Stripe Provider PaymentResponse is valid!");
                return resObj;
            }
        }

        return null;
    }
}
