package org.example.console;

import org.example.account.AccountService;
import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;
import org.example.user.User;
import org.example.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Scanner;

@Component
public class OperationsConsoleListener {
    private final Scanner scanner;
    private boolean isRunning;
    private final Map<ConsoleOperationType, OperationCommandProcessor> processorMap;

    public OperationsConsoleListener(Scanner scanner, Map<ConsoleOperationType, OperationCommandProcessor> processorMap) {
        this.scanner = scanner;
        this.processorMap = processorMap;
        this.isRunning = false;
    }

    public void startListening() {
        while (isRunning) {
            ConsoleOperationType operationType = getNextOperation();
            processOperation(operationType);
        }
        endListener();
    }

    private ConsoleOperationType getNextOperation() {
        while (true) {
            System.out.print("Доступные команды:\n");
            printAllAvailableOperations();
            System.out.print("Введите команду для исполнения: ");
            var nextOperationType = scanner.nextLine().trim().toUpperCase();
            try {
                return ConsoleOperationType.valueOf(nextOperationType);
            } catch (IllegalArgumentException e) {
                System.out.println("Указаная команда не существует!");
            }
        }
    }

    private void processOperation(ConsoleOperationType commandOperationType) {
        try {
            var processor = processorMap.get(commandOperationType);
            processor.processOperation();
            if (commandOperationType == ConsoleOperationType.EXIT) {
                this.isRunning = false;
            }
        } catch (Exception e) {
            System.out.printf(
                    "Ошибка выполнения команды %s: Ошибка=%s%n", commandOperationType, e.getMessage()
            );
        }
    }

    public void printAllAvailableOperations() {
        processorMap.keySet()
                .forEach(System.out::println);
    }

    public void initListener() {
        this.isRunning = true;
        System.out.println("Слушатель консоли настроен!");
    }

    public void endListener() {
        System.out.println("Работа слушателя консоли завершена!");
    }
}
