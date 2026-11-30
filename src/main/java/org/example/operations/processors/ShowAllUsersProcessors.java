package org.example.operations.processors;

import org.example.operations.ConsoleOperationType;
import org.example.operations.OperationCommandProcessor;
import org.example.user.User;
import org.example.user.UserService;

public class ShowAllUsersProcessors implements OperationCommandProcessor {
    private final UserService userService;

    public ShowAllUsersProcessors(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void processOperation() {
        System.out.println("Список пользователей:");
        for (User user : userService.showAllUsers()) {
            System.out.println(user.toString());
        }
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.SHOW_ALL_USERS;
    }
}
