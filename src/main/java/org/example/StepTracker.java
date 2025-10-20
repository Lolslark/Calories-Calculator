package org.example;

import java.sql.*;
import java.util.HashMap;

import static org.example.Constants.DATABASE_URL;

public class StepTracker {
    Connection connection = null;
    private HashMap<Integer, MonthData> monthData = new HashMap<>();
    private int goal = 10000;

    public StepTracker () {
        for (int i = 0; i < 12; i++) {
            monthData.put(i, new MonthData());
        }
        try {
            connection = DriverManager.getConnection(DATABASE_URL);
        }
        catch (SQLException exc) {
            System.err.println(exc.getMessage());
        }
    }

    // Метод для заполнения базы данных и мапы
    public void setSteps (int month, int day, int steps) {
        if (month > 11 || month < 0) {
            System.out.println("Введен неверный месяц.");
            return;
        }
        if (day > 29 || day < 0) {
            System.out.println("Введен неверный день.");
            return;
        }
        if (steps < 0) {
            System.out.println("Введено неверное количество шагов.");
            return;
        }
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT OR REPLACE INTO steps_data(month, day, steps) VALUES(?, ?, ?)");
            ps.setInt(1,month);
            ps.setInt(2,day);
            ps.setInt(3,steps);
            ps.executeUpdate();
        }
        catch (SQLException exc) {
            System.err.println(exc.getMessage());
        }
        MonthData x = monthData.get(month);
        x.days[day] = steps;
    }

    public void setGoal(int goal) {
        if (goal < 0){
            System.out.println("Введено неверное количество шагов.");
            return;
        }
        this.goal = goal;
    }

    // Метод для вывода статистики из мапы
    public void printStatistic (int month) {
        MonthData x = monthData.get(month);
        int overallSteps = 0;
        int maxSteps = 0;
        int streak = 0;
        int maxStreak = 0;
        //Вывод статистики по дням
        for (int i = 0; i < 30; i++) {
            overallSteps += x.days[i];
            if (i != 29) {
                System.out.print(i + 1 + " день: " + x.days[i] + ", ");
            }
            else System.out.println(i + 1 + " день: " + x.days[i] + ".");

            if (x.days[i] > maxSteps) {
                maxSteps = x.days[i];
            }
            // Считаем максимальное количество дней, где шаги >= нашей цели(goal)
            if (x.days[i] >= goal) {
                streak++;
            }
            else {
                if (maxStreak < streak) {
                    maxStreak = streak;
                }
                streak = 0;
            }
        }

        System.out.println();
        System.out.println("Общее количество шагов за месяц: " + overallSteps + ".");
        System.out.println("Максимальное пройденное количество шагов в месяце: " + maxSteps + ".");
        System.out.println("Среднее количество шагов за месяц: " + overallSteps/30 + ".");
        System.out.println("Пройденная дистанция: " + Converter.stepToDistance(overallSteps) + " км.");
        System.out.println("Количество сожжённых килокалорий: " + Converter.stepToCalories(overallSteps) + " ккал.");
        System.out.println("Лучшая серия: " + maxStreak + " дней.");
    }

    //Метод для вывода статистики из базы данных
    public void printMonthStats(int month) throws SQLException {
        String sql = "SELECT * " +
                "FROM steps_data WHERE month = ? " +
                "ORDER BY day";

        try (Connection conn = DriverManager.getConnection(DATABASE_URL)) {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, month);
            ResultSet rs = pstmt.executeQuery();
            int overallSteps = 0;
            int maxSteps = 0;
            int streak = 0;
            int maxStreak = 0;

            while (rs.next()) {
                int steps = rs.getInt("steps");
                overallSteps += steps; //Считаем общее количество шагов за месяц

                //Подсчет максимальных пройденных шагов
                if (steps > maxSteps) {
                    maxSteps = steps;
                }

                //Подсчет максимального стрика
                if (steps >= goal) {
                    streak++;
                }
                else {
                    if (maxStreak < streak) {
                        maxStreak = streak;
                    }
                    streak = 0;
                }
            }

//            if (!((JDBC4ResultSet) rs).emptyResultSet) {
//                System.out.println("Общее количество шагов за месяц: " + overallSteps + ".");
//                System.out.println("Максимальное пройденное количество шагов в месяце: " + maxSteps);
//                System.out.println("Среднее количество шагов за месяц: " + overallSteps/30);
//                System.out.println("Пройденная дистанция: " + Converter.stepToDistance(overallSteps) + " км.");
//                System.out.println("Количество сожжённых килокалорий: " + Converter.stepToCalories(overallSteps) + " ккал.");
//                System.out.println("Лучшая серия: " + maxStreak + " дней.");
//            } else {
//                System.out.println("Нет данных за указанный месяц");
//            }
        }
    }

    class MonthData {
        int [] days = new int[30];
    }
}
