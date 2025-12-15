package se.chasacademy.databaser.jpastart.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String courseCode;

    // Ägande sida för 1:N (FK hamnar i course-tabellen)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    // Ägande sida för M:N (join-tabell skapas av JPA)
    @ManyToMany
    @JoinTable(
            name = "course_student",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private Set<Student> students = new HashSet<>();

    public Course() {}

    public Course(String title, String courseCode) {
        this.title = title;
        this.courseCode = courseCode;
    }

    // convenience för M:N (håll båda sidor synkade)
    public void addStudent(Student student) {
        students.add(student);
        student.getCourses().add(this);
    }

    public void removeStudent(Student student) {
        students.remove(student);
        student.getCourses().remove(this);
    }

    // getters/setters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCourseCode() { return courseCode; }
    public Teacher getTeacher() { return teacher; }
    public Set<Student> getStudents() { return students; }

    public void setTitle(String title) { this.title = title; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
}
