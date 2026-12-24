package com.bms.bms_backend.transaction;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransferService {
    private FeePolicy defaultFeePolicy;
    private FeePolicy vipFeePolicy;

    public TransferService(FeePolicy defaultFeePolicy ,@Qualifier("vipFeePolicy") FeePolicy vipFeePolicy){
        this.defaultFeePolicy=defaultFeePolicy;
        this.vipFeePolicy=vipFeePolicy;
    }

    @PostConstruct
    void init(){
      System.out.println("TransferService Initialiser avec les politiques de frais. ");
    }

    public BigDecimal estimerFee(BigDecimal amount , boolean isVip){
        return isVip?vipFeePolicy.calculateFee(amount):defaultFeePolicy.calculateFee(amount);
    }
}
