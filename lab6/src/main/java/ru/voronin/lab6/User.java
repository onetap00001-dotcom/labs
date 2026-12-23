package ru.voronin.lab6;

/** Пример класса для {@link ToString}: пароль скрыт. */
@ToString
public class User {
    /** Логин. */
    private final String login;
    /** Пароль, в строку не выводится. */
    @ToString(Mode.NO)
    private final String password;
    /** Возраст в годах. */
    @ToString(Mode.YES)
    private final int age;

    /**
     * Создаёт пользователя.
     *
     * @param login    логин
     * @param password пароль
     * @param age      возраст
     * @throws IllegalArgumentException если логин или пароль пусты либо возраст вне 0-150
     */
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

    /**
     * Строит строку по правилам {@link ToString}.
     *
     * @return строка без скрытых полей
     * @throws IllegalStateException если значение поля нельзя прочитать
     */
    @Override
    public String toString() {
        return Handlers.stringOf(this);
    }
}
