package org.example;

import org.example.account.Account;
import org.example.account.AccountService;
import org.example.config.ApplicationConfiguration;
import org.example.console.OperationsConsoleListener;
import org.example.user.User;
import org.example.user.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
        OperationsConsoleListener listener = context.getBean(OperationsConsoleListener.class);
        listener.initListener();
        listener.startListening();
    }
}
