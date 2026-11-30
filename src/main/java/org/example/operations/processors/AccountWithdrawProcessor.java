package org.example.operations.processors;

import org.example.account.AccountService;
import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;

import java.util.Scanner;

public class AccountWithdrawProcessor implements OperationCommandProcessor {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountWithdrawProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.print("Введите id счета: ");
        int accountId = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите сумму снятия: ");
        int amountToWithdraw = Integer.parseInt(scanner.nextLine());
        accountService.withdraw(accountId, amountToWithdraw);
        System.out.printf("Успешное снятие со счета id=%s суммы=%s", accountId, amountToWithdraw);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_WITHDRAW;
    }
}
