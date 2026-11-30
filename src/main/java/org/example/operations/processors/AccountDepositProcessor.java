package org.example.operations.processors;

import org.example.account.AccountService;
import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;

import java.util.Scanner;

public class AccountDepositProcessor implements OperationCommandProcessor {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountDepositProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.print("Введите id счета: ");
        int accountId = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите сумму пополнения: ");
        int amountToDeposit = Integer.parseInt(scanner.nextLine());
        accountService.deposit(accountId, amountToDeposit);
        System.out.printf("Успешное зачисление на счет id=%s суммы=%s", accountId, amountToDeposit);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_DEPOSIT;
    }
}
