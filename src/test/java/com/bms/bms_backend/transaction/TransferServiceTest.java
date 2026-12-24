package com.bms.bms_backend.transaction;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TransferServiceTest {
    @Autowired
    private TransferService transferService ;
    @Test
    void shouldApplyStandardAndVipFee(){
        assertThat(transferService.estimerFee(new BigDecimal("1000"),false))
                .isEqualByComparingTo("10.00");
        assertThat(transferService.estimerFee(new BigDecimal("1000"),true))
                .isEqualByComparingTo("0");
    }
}