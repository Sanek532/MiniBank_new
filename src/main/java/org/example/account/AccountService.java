package org.example.account;

import org.example.user.User;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class AccountService {
    private int idCounter = 0;
    private final AccountProperties accountProperties;
    private final Map<Integer, Account> accountMap = new HashMap<>();

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
    }

    public Account createAccount(int userId) {
        if (userId < 1)
            throw new IllegalArgumentException("userId не может быть <0");

        idCounter++;
        accountMap.put(idCounter, new Account(idCounter, userId, accountProperties.getDefaultAmount()));
        return accountMap.get(idCounter);
    }

    public List<Account> getUserAccounts(Integer userId) {
        return accountMap.values().stream()
                .filter(it -> userId.equals(it.getUserId()))
                .toList();
    }

    public void deposit(int idAccount, int amount) {
        validateId(idAccount);
        validateAmount(amount);
        Account targetAccount = findAccountById(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=%s не найден".formatted(idAccount)));

        targetAccount.setMoney(targetAccount.getMoneyAmount() + amount);
    }

    public void withdraw(int idAccount, int amount) {
        validateId(idAccount);
        validateAmount(amount);
        Account targetAccount = findAccountById(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=%s не найден".formatted(idAccount)));

        if (amount > targetAccount.getMoneyAmount())
            throw new IllegalArgumentException("На указанном счете id=%s недостаточно средств. Баланс счета=%s, попытка снять сумму=%s".formatted(idAccount, targetAccount.getMoneyAmount(), amount));

        targetAccount.setMoney(targetAccount.getMoneyAmount() - amount);

    }

    public void transfer(int fromAccount, int toAccount, int amount) {
        validateId(fromAccount);
        validateId(toAccount);
        validateAmount(amount);

        Account accountFrom = findAccountById(fromAccount)
                .orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=%s не найден".formatted(fromAccount)));
        Account accountTo = findAccountById(toAccount)
                .orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=%s не найден".formatted(toAccount)));

        if (amount > accountFrom.getMoneyAmount())
            throw new IllegalArgumentException("На указанном счете id=%s недостаточно средств. Баланс счета=%s, попытка перевести сумму=%s".formatted(accountFrom, accountFrom.getMoneyAmount(), amount));

        int amountToTransfer = accountFrom.getUserId() == accountTo.getUserId()
                ? amount
                : Math.round(amount * (1 - accountProperties.getTransferCommission()));

        int balanceSource = Math.subtractExact(accountFrom.getMoneyAmount(), amount);
        int balanceTarget = Math.addExact(accountTo.getMoneyAmount(), amountToTransfer);
        accountFrom.setMoney(balanceSource);
        accountTo.setMoney(balanceTarget);
    }

    public Account closeAccount(int idAccount) {
        validateId(idAccount);
        Account accountToClose = findAccountById(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=%s не найден".formatted(idAccount)));
        int userId = accountToClose.getUserId();
        List<Account> userAccounts = getUserAccounts(userId);
        if (userAccounts.size() == 1)
            throw new IllegalStateException("Нельзя закрыть один единственный счет");

        Account accountToTransferMoney = userAccounts.stream()
                .filter(it -> it.getId() != idAccount)
                .min(Comparator.comparingInt(Account::getId))
                .orElseThrow();
        int newAmount = Math.addExact(accountToClose.getMoneyAmount(), accountToTransferMoney.getMoneyAmount());
        accountToTransferMoney.setMoney(newAmount);
        accountMap.remove(idAccount);
        return accountToClose;
    }

    public Optional<Account> findAccountById(int idAccount) {
        validateId(idAccount);
        return Optional.ofNullable(accountMap.get(idAccount));
    }

    public void validateId(int idAccount) {
        if (idAccount < 1)
            throw new IllegalArgumentException("idAccount не может быть <1");
    }

    public void validateAmount(int amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Сумма не может быть <=0");
    }
}