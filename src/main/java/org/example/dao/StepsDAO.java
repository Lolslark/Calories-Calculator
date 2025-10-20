package org.example.dao;

import org.example.model.Steps;
import org.example.model.User;
import org.springframework.stereotype.Component;


import java.time.LocalDate;

import static org.example.Main.sessionFactory;

@Component
public class StepsDAO {
// Установить шаги, изменить шаги, удалить шаги, получить шаги по юзеру(и дате)

    public void saveSteps(Steps steps) {
        sessionFactory.inTransaction(session ->
                session.persist(steps)
        );
    }

    public Steps getSteps(LocalDate date, User user) {
        return sessionFactory.fromTransaction(session ->
                session.createSelectionQuery("from Steps s join s.id as stepsId where stepsId.date = :date and " +
                                "stepsId.userId = :user", Steps.class)
                        .setParameter("date", date)
                        .setParameter("user", user.getId())
                        .uniqueResult()
        );
    }

    public Steps updateSteps(Steps steps) {
        return sessionFactory.fromTransaction(session ->
                session.merge(steps));
    }

    public void deleteSteps(Steps steps) {
        sessionFactory.inTransaction(session ->
                session.remove(steps));
    }

}
