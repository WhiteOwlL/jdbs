package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserHibernateDaoImpl implements UserDao {

    public UserHibernateDaoImpl() {
    }

    @Override
    public void createUsersTable() {
        // not implemented for this task
    }

    @Override
    public void dropUsersTable() {
        // not implemented for this task
    }

    @Override
    public void saveUser(String name, String lastName, Byte age) {
        // not implemented for this task
    }

    @Override
    public void removeUserById(long id) {
        // not implemented for this task
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>();
    }

    @Override
    public void cleanUsersTable() {
        // not implemented for this task
    }
}
