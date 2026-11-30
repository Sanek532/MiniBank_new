package org.example.account;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class AccountProperties {
    private final int defaultAmount;
    private final float transferCommission;

    public AccountProperties(@Value("${account.default-amount}") int defaultAmount,
                             @Value("${account.transfer-commission}") float transferCommission) {
        if (defaultAmount < 0) {
            throw new IllegalArgumentException("Неверно заданы настройки начальных параметров в application.properties: account.default-amount < 0");
        }
        if (!Double.isFinite(transferCommission) || transferCommission < 0 || transferCommission > 1) {
            throw new IllegalArgumentException("Неверно заданы настройки начальных параметров в application.properties: account.transfer-commission должен быть [0;1]");
        }
        this.defaultAmount = defaultAmount;
        this.transferCommission = transferCommission;
    }

    @PostConstruct
    public void validateProperties() {

    }

    public int getDefaultAmount() {
        return defaultAmount;
    }

    public float getTransferCommission() {
        return transferCommission;
    }
}
