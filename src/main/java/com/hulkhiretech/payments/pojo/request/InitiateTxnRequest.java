package com.hulkhiretech.payments.pojo.request;

import lombok.Data;

import java.util.List;

@Data
public class InitiateTxnRequest {

    private String successUrl;
    private String cancelUrl;
    private List<LineItem> lineItems;

}
