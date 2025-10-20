package org.example.dao;

import static org.example.Main.sessionFactory;
import org.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserDAO {

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void saveUser(User user) {
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        sessionFactory.inTransaction(session ->
                session.persist(user)
        );
    }

    public User getUserById(int id) {
        return sessionFactory.fromTransaction(session ->
                session.find(User.class, id)
        );
    }

    public User logIn(String username, String password) {
            return sessionFactory.fromTransaction(session ->
                    session.createSelectionQuery("from User as u where u.username = :uname and u.password = :pass", User.class)
                            .setParameter("uname", username)
                            .setParameter("pass", password)
                            .uniqueResultOptional()
                            .orElse(null)
            );

    }

    public User updateUser(User user) {
        return sessionFactory.fromTransaction(session ->
                session.merge(user));
    }

    public void deleteUser(User user) {
        sessionFactory.inTransaction(session ->
                session.remove(user));
    }

    public void deleteUserById(int id) {
        sessionFactory.inTransaction(session ->
                session.remove(session.find(User.class, id)));
    }

    public User getUserByUserName(String userName) {
        return sessionFactory.fromTransaction(session ->
                session.createSelectionQuery("from User as u where u.username = :uname", User.class)
                        .setParameter("uname", userName)
                        .uniqueResultOptional()
                        .orElse(null)
        );
    }

}
