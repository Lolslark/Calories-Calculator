package org.example;

import java.time.LocalDate;
import java.util.Scanner;

import org.example.dao.StepsDAO;
import org.example.dao.UserDAO;
import org.example.model.Steps;
import org.example.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Main {

    public static SessionFactory sessionFactory = createSessionFactory();

    private static SessionFactory createSessionFactory() {
        final StandardServiceRegistry registry =
                new StandardServiceRegistryBuilder()
                        .configure("hibernate.cfg.xml")
                        .build();
        try {
            return new MetadataSources(registry)
//                    .addPackage("org.example.model")
                    .addAnnotatedClass(Steps.class)
                    .addAnnotatedClass(User.class)
                    .buildMetadata()
                    .buildSessionFactory();
        } catch (Exception e) {
            StandardServiceRegistryBuilder.destroy(registry);
            return null;
        }
    }

    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);

//        UserDAO userDAO = new UserDAO();
//
//        StepsDAO stepsDAO = new StepsDAO();
//        Scanner scanner = new Scanner(System.in);
//        printMenu();
//        int userInput = scanner.nextInt();
//        while (userInput != 5) {
//            switch (userInput) {
//                case 1: {
//                    System.out.println("Введите логин: ");
//                    String login = scanner.next();
//                    System.out.println("Введите пароль: ");
//                    String password = scanner.next();
//                    System.out.println("Введите год: ");
//                    int year = scanner.nextInt();
//                    System.out.println("Введите месяц: ");
//                    int month = scanner.nextInt();
//                    System.out.println("Введите день: ");
//                    int day = scanner.nextInt();
//                    System.out.println("Введите количество шагов: ");
//                    int stepsCount = scanner.nextInt();
//                    Steps steps = new Steps(LocalDate.of(year,month,day),stepsCount, userDAO.logIn(login,password));
//                    stepsDAO.saveSteps(steps);
//                    break;
//                }
//
//                case 2: {
//                    System.out.println("Введите логин: ");
//                    String login = scanner.next();
//                    System.out.println("Введите пароль: ");
//                    String password = scanner.next();
//                    System.out.println("Введите год: ");
//                    int year = scanner.nextInt();
//                    System.out.println("Введите месяц: ");
//                    int month = scanner.nextInt();
//                    System.out.println("Введите день: ");
//                    int day = scanner.nextInt();
//                    System.out.println(stepsDAO.getSteps(LocalDate.of(year,month,day),userDAO.logIn(login,password)).getStepsCount());
//                    break;
//                    }
//
//                case 3: {
//                    System.out.println("Введите id пользователя: ");
//                    int id = scanner.nextInt();
//                    System.out.println(userDAO.getUserById(id));
//                    break;
//                }
//
//                case 4: {
//                    System.out.println("Введите логин: ");
//                    String login = scanner.next();
//                    System.out.println("Введите пароль: ");
//                    String password = scanner.next();
//                    System.out.println("Введите год: ");
//                    int year = scanner.nextInt();
//                    System.out.println("Введите месяц: ");
//                    int month = scanner.nextInt();
//                    System.out.println("Введите день: ");
//                    int day = scanner.nextInt();
//                    System.out.println("Введите новое количество шагов: ");
//                    int stepsCount = scanner.nextInt();
//                    Steps steps = new Steps(LocalDate.of(year,month,day),stepsCount, userDAO.logIn(login,password));
//                    stepsDAO.updateSteps(steps);
//                    break;
//                }
//                default:
//                    System.out.println("Введите корректное значение.");
//            }
//            printMenu();
//            userInput = scanner.nextInt();
//        }
//
//        scanner.close();
//        System.out.println("Программа завершена.");
    }

//    private static void printMenu () {
//        System.out.println("Введите команду:");
//        System.out.println("1 - Ввести количество шагов за определенный день;");
//        System.out.println("2 - Напечатать статистику за определенный день;");
////        System.out.println("3 - Изменить цель по количеству шагов;");
//        System.out.println("3 - Получить пользователя по id.");
//        System.out.println("4 - Изменить количество шагов.");
//        System.out.println("4 - Выйти из приложения.");
//
//    }
}
