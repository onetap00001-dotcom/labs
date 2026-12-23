package ru.voronin.lab6;

@ToString
public class User {
    private final String login;
    @ToString(Mode.NO)
    private final String password;
    @ToString(Mode.YES)
    private final int age;

    public User(String login, String password, int age) {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Логин и пароль не должны быть пустыми");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
        }
        this.login = login;
        this.password = password;
        this.age = age;
    }

    @Override
    public String toString() {
        return Handlers.stringOf(this);
    }
}
