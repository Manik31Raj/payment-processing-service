package com.hulkhiretech.payments.pojo.response;

import lombok.Data;

@Data
public class TxnResponse {
    private String txnReference;
    private String txnStatus;
    private String redirectUrl;
}
