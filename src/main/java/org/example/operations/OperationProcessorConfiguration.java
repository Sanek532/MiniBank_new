package org.example.operations;

import org.example.account.AccountService;
import org.example.operations.processors.*;
import org.example.user.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

@Configuration
public class OperationProcessorConfiguration {

    @Bean
    public CreateAccountProcessor createAccountProcessor(
            Scanner scanner,
            AccountService accountService,
            UserService userService
    ) {
        return new CreateAccountProcessor(scanner, accountService, userService);
    }

    @Bean
    public CreateUserProcessor createUserProcessor(
            Scanner scanner,
            UserService userService
    ) {
        return new CreateUserProcessor(scanner, userService);
    }

    @Bean
    public ShowAllUsersProcessors showAllUsersProcessors(UserService userService) {
        return new ShowAllUsersProcessors(userService);
    }

    @Bean
    public AccountDepositProcessor accountDepositProcessor(Scanner scanner, AccountService accountService) {
        return new AccountDepositProcessor(scanner, accountService);
    }

    @Bean
    public AccountWithdrawProcessor accountWithdrawProcessor(Scanner scanner, AccountService accountService) {
        return new AccountWithdrawProcessor(scanner, accountService);
    }

    @Bean
    public CloseAccountProcessor closeAccountProcessor(Scanner scanner, AccountService accountService, UserService userService) {
        return new CloseAccountProcessor(scanner, accountService, userService);
    }

    @Bean
    public AccountTransferProcessor accountTransferProcessor(Scanner scanner, AccountService accountService) {
        return new AccountTransferProcessor(scanner, accountService);
    }

    @Bean
    public ExitProcessor exitProcessor() {
        return new ExitProcessor();
    }
}
