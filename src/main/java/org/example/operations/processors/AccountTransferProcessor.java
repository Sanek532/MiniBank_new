package org.example.operations.processors;

import org.example.account.AccountService;
import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;

import java.util.Scanner;

public class AccountTransferProcessor implements OperationCommandProcessor {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountTransferProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.print("Введите id счета для списания: ");
        int accountFromTransfer = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите id счета для зачисления: ");
        int accountToTransfer = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите сумму перевода: ");
        int amountForTransfer = Integer.parseInt(scanner.nextLine());
        accountService.transfer(accountFromTransfer, accountToTransfer, amountForTransfer);
        System.out.print("Перевод со счета id=%s на счет id=%s на сумму %s успешно выполнен!".formatted(accountFromTransfer, accountToTransfer, amountForTransfer));
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_TRANSFER;
    }
}
