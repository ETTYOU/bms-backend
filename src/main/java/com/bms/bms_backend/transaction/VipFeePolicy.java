package com.bms.bms_backend.transaction;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
@Component("vipFeePolicy")
public class VipFeePolicy implements FeePolicy{
    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        return BigDecimal.ZERO; //)% pour les clients VIP
    }
}
