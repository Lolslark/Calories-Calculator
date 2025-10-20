package org.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Embeddable
public class StepsId implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    public StepsId() {}

    public StepsId(LocalDate date, Integer userId) {
        this.date = date;
        this.userId = userId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StepsId)) return false;
        StepsId other = (StepsId) o;
        return Objects.equals(date, other.date) && Objects.equals(userId, other.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, userId);
    }

}




//    private LocalDate date;
//    private User user;
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public User getUser() {
//        return user;
//    }
//
//    public void setUser(User user) {
//        this.user = user;
//    }
//
//    public int hashCode() {
//        int result = date != null ? date.hashCode() : 0;
//        result = 31 * result + (user != null ? user.hashCode() : 0);
//        return result;
//    }
//
//    public boolean equals(StepsId stepsId) {
//        if (stepsId == this) {
//            return true;
//        } else if (stepsId instanceof StepsId) {
//            StepsId other = (StepsId) stepsId;
//            return this.date.equals(other.date) && this.user.equals(other.user);
//        }
//        else return false;
//    }