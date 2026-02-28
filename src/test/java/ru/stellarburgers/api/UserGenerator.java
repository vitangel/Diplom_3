package ru.stellarburgers.api;

import ru.stellarburgers.api.models.User;
import java.util.Random;

public class UserGenerator {
    private static final Random random = new Random();

    public static User getRandomUser() {
        String email = "testuser" + System.currentTimeMillis() + "@example.com";
        String password = "password" + random.nextInt(10000);
        String name = "TestUser" + random.nextInt(1000);
        return new User(email, password, name);
    }

    public static User getUserWithInvalidPassword() {
        String email = "testuser" + System.currentTimeMillis() + "@example.com";
        String password = "12345";
        String name = "TestUser";
        return new User(email, password, name);
    }
}