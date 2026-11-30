package org.example.user;

import org.example.account.Account;
import org.example.account.AccountService;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class UserService {
    private int idCounter;
    private final Set<String> uniqLogins;
    private final Map<Integer, User> userMap;
    private final AccountService accountService;

    public UserService(AccountService accountService) {
        this.idCounter = 0;
        this.uniqLogins = new HashSet<>();
        this.userMap = new HashMap<>();
        this.accountService = accountService;
    }

    public User createUser(String login) {
        String validLogin = validateLogin(login);
        if (uniqLogins.contains(validLogin))
            throw new IllegalArgumentException("Указанный логин \"%s\" уже существует".formatted(validLogin));

        idCounter++;
        User user = new User(
                idCounter,
                validLogin,
                new ArrayList<>()
        );
        user.getAccountList().add(accountService.createAccount(idCounter));

        userMap.put(idCounter, user);
        uniqLogins.add(validLogin);
        return user;
    }

    public Optional<User> findUserById(int userId) {

        return Optional.ofNullable(userMap.get(userId));
    }

    public List<User> showAllUsers() {
        return new ArrayList<>(userMap.values());
    }

    public String validateLogin(String login) {
        if (login == null || login.isBlank() || login.length() < 3)
            throw new IllegalArgumentException("Логин должен содержать не менее трех символов");
        return login.trim();
    }

}
