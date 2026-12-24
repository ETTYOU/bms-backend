package com.bms.bms_backend.transaction;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
@Component("defaultFeePolicy")
@Primary
public class StandardFeePolicy implements FeePolicy{
    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.01"));//1% pour les clients Standard
    }
}
