
package com.example.student.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "education_information")
public class EducationInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id")
    private Long studentId;

    private String tenthSchool;
    private String tenthPercentage;
    private String twelfthSchool;
    private String twelfthPercentage;
    private String ugCollege;
    private String ugDegree;
    private String ugPercentage;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getTenthSchool() {
        return tenthSchool;
    }

    public void setTenthSchool(String tenthSchool) {
        this.tenthSchool = tenthSchool;
    }

    public String getTenthPercentage() {
        return tenthPercentage;
    }

    public void setTenthPercentage(String tenthPercentage) {
        this.tenthPercentage = tenthPercentage;
    }

    public String getTwelfthSchool() {
        return twelfthSchool;
    }

    public void setTwelfthSchool(String twelfthSchool) {
        this.twelfthSchool = twelfthSchool;
    }

    public String getTwelfthPercentage() {
        return twelfthPercentage;
    }

    public void setTwelfthPercentage(String twelfthPercentage) {
        this.twelfthPercentage = twelfthPercentage;
    }

    public String getUgCollege() {
        return ugCollege;
    }

    public void setUgCollege(String ugCollege) {
        this.ugCollege = ugCollege;
    }

    public String getUgDegree() {
        return ugDegree;
    }

    public void setUgDegree(String ugDegree) {
        this.ugDegree = ugDegree;
    }

    public String getUgPercentage() {
        return ugPercentage;
    }

    public void setUgPercentage(String ugPercentage) {
        this.ugPercentage = ugPercentage;
    }
}
