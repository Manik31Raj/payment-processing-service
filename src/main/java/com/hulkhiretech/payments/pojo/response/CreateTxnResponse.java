package com.hulkhiretech.payments.pojo.response;

import lombok.Data;

@Data
public class CreateTxnResponse {
    private String txnReference;
    private String txnStatus;
}
