package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        // 1. Создать таблицу
        userService.createUsersTable();

        // 2. Добавить 4 пользователя
        userService.saveUser("Ivan", "Ivanov", (byte) 30);
        System.out.println("User с именем — Ivan добавлен в базу данных");

        userService.saveUser("Petr", "Petrov", (byte) 25);
        System.out.println("User с именем — Petr добавлен в базу данных");

        userService.saveUser("Sergey", "Sergeev", (byte) 28);
        System.out.println("User с именем — Sergey добавлен в базу данных");

        userService.saveUser("Anna", "Ivanova", (byte) 22);
        System.out.println("User с именем — Anna добавлен в базу данных");

        // 3. Получить всех пользователей и вывести
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }

        // 4. Очистить таблицу
        userService.cleanUsersTable();

        // 5. Удалить таблицу
        userService.dropUsersTable();
    }
}
