package com.example.student.service;

import java.util.Optional;
import java.util.List;

import com.example.student.entity.EducationInformation;
import com.example.student.entity.ExtracurricularInformation;
import com.example.student.entity.PersonalInformation;
import com.example.student.entity.Student;

public interface StudentService {

    Student login(String email, String password);

    boolean register(String fullName, String email, String password);

    List<Student> getAllStudents();

    Optional<PersonalInformation> getPersonalInformation(Long studentId);
    Optional<EducationInformation> getEducationInformation(Long studentId);
    Optional<ExtracurricularInformation> getExtracurricularInformation(Long studentId);

    void savePersonalInformation(Long studentId, PersonalInformation information);
    void saveEducationInformation(Long studentId, EducationInformation information);
    void saveExtracurricularInformation(Long studentId, ExtracurricularInformation information);

    void deletePersonalInformation(Long studentId);
    void deleteEducationInformation(Long studentId);
    void deleteExtracurricularInformation(Long studentId);
}
