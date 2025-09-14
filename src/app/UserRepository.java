package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        // Демо-дані
        users.add(new User(185, "Alice", "alice@example.com"));
        users.add(new User(234, "Bob", "bob@example.com"));
        users.add(new User(334, "Charlie", "charlie@example.com"));
    }

    // a. Пошук користувача за ID
    public Optional<User> findUserById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }

    // b. Пошук користувача за Email
    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    // c. Повернути всіх користувачів як Optional
    public Optional<List<User>> findAllUsers() {
        return users.isEmpty() ? Optional.empty() : Optional.of(users);
    }
}
