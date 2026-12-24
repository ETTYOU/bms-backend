package com.bms.bms_backend.transaction;

import java.math.BigDecimal;

public interface FeePolicy {
    BigDecimal calculateFee(BigDecimal amount);
}
