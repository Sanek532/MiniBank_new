package org.example.operations.processors;

import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;
import org.example.user.UserService;

import java.util.Scanner;

public class CreateUserProcessor implements OperationCommandProcessor {
    private final Scanner scanner;
    private final UserService userService;

    public CreateUserProcessor(Scanner scanner, UserService userService) {
        this.scanner = scanner;
        this.userService = userService;
    }

    @Override
    public void processOperation() {
        System.out.print("Введите логин полльзователя: ");
        String userName = scanner.nextLine().trim();
        if (userName.isBlank())
            throw new IllegalArgumentException("Логин не может быть пустым");

        userService.createUser(userName);
        System.out.printf("Пользователь с логином %s успешно создан!%n", userName);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.USER_CREATE;
    }
}
