package main.java.example.repository;

import main.java.example.dto.User;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {
    private final ConcurrentHashMap<String, User> users = new ConcurrentHashMap<>();

    public Optional<User> findByMsisdn(String msisdn) {
        return Optional.ofNullable(users.get(msisdn));
    }

    public void put(String msisdn, User user) {
        users.put(msisdn, user);
    }
}
