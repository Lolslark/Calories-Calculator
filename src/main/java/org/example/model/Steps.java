package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "steps")
public class Steps {

    @EmbeddedId
    private StepsId id;

    @Column(name = "steps_count", nullable = false)
    private int stepsCount;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @MapsId("userId") // связывает поле userId в StepsId с этим полем
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Steps() {}

    public Steps(LocalDate date, int stepsCount, User user) {
        this.id = new StepsId(date, user != null ? user.getId() : null);
        this.stepsCount = stepsCount;
        this.user = user;
    }

    public StepsId getId() {
        return id;
    }

    public void setId(StepsId id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return id != null ? id.getDate() : null;
    }

    public void setDate(LocalDate date) {
        if (id == null) id = new StepsId();
        id.setDate(date);
    }

    public int getStepsCount() {
        return stepsCount;
    }

    public void setStepsCount(int stepsCount) {
        this.stepsCount = stepsCount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
        if (id == null) id = new StepsId();
        id.setUserId(user != null ? user.getId() : null);
    }
}






//    @Column(name = "date", nullable = false)
//    private LocalDate date;
//
//    @Column(name = "steps_count", nullable = false)
//    private int stepsCount;
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//
//    @OneToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;
//
//    public Steps(LocalDate date, int stepsCount, User user) {
//        this.date = date;
//        this.stepsCount = stepsCount;
//        this.user = user;
//    }
//
//    public int getId() { return id; }
//
//    public void setId(int id) { this.id = id; }
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public int getStepsCount() {
//        return stepsCount;
//    }
//
//    public void setStepsCount(int stepsCount) {
//        this.stepsCount = stepsCount;
//    }
//
//    public User getUser() {
//        return user;
//    }
//
//    public void setUser(User user) {
//        this.user = user;
//    }