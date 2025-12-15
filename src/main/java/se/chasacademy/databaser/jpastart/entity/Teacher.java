package se.chasacademy.databaser.jpastart.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // mappedBy = fältet i Course som äger relationen
    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Course> courses = new ArrayList<>();

    public Teacher() {}

    public Teacher(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // convenience
    public void addCourse(Course course) {
        courses.add(course);
        course.setTeacher(this);
    }

    // getters/setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Course> getCourses() { return courses; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
}