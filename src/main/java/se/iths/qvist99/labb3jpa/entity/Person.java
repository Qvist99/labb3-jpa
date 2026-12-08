package se.iths.qvist99.labb3jpa.entity;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "person")

public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer personId;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    private LocalDate dob;
    private Double income;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
        task.setPerson(this);
    }


    public Person(String firstName, String lastName, LocalDate dob, Double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Person() {

    }


    public Integer getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    @Override
    public String toString() {
        return personId + " " + firstName + " " + lastName + " " + dob + " " + income;
    }
}
