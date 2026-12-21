package com.example.student.service;

import java.util.Optional;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student.entity.EducationInformation;
import com.example.student.entity.ExtracurricularInformation;
import com.example.student.entity.PersonalInformation;
import com.example.student.entity.Student;
import com.example.student.repository.EducationInformationRepository;
import com.example.student.repository.ExtracurricularInformationRepository;
import com.example.student.repository.PersonalInformationRepository;
import com.example.student.repository.StudentRepository;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final PersonalInformationRepository personalRepository;
    private final EducationInformationRepository educationRepository;
    private final ExtracurricularInformationRepository extracurricularRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentServiceImpl(StudentRepository studentRepository,
            PersonalInformationRepository personalRepository,
            EducationInformationRepository educationRepository,
            ExtracurricularInformationRepository extracurricularRepository,
            PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.personalRepository = personalRepository;
        this.educationRepository = educationRepository;
        this.extracurricularRepository = extracurricularRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public Student login(String email, String password) {
        Student student = studentRepository.findByEmail(email);
        if (student != null && passwordEncoder.matches(password, student.getPassword())) {
            return student;
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public boolean register(String fullName, String email, String password) {
        if (studentRepository.findByEmail(email) != null) {
            return false;
        }
        Student student = new Student();
        student.setFullName(fullName);
        student.setEmail(email);
        student.setPassword(passwordEncoder.encode(password));
        studentRepository.save(student);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PersonalInformation> getPersonalInformation(Long studentId) {
        return personalRepository.findByStudentId(studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EducationInformation> getEducationInformation(Long studentId) {
        return educationRepository.findByStudentId(studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ExtracurricularInformation> getExtracurricularInformation(Long studentId) {
        return extracurricularRepository.findByStudentId(studentId);
    }

    @Override
    public void savePersonalInformation(Long studentId, PersonalInformation information) {
        personalRepository.findByStudentId(studentId).ifPresent(old -> information.setId(old.getId()));
        information.setStudentId(studentId);
        personalRepository.save(information);
    }

    @Override
    public void saveEducationInformation(Long studentId, EducationInformation information) {
        educationRepository.findByStudentId(studentId).ifPresent(old -> information.setId(old.getId()));
        information.setStudentId(studentId);
        educationRepository.save(information);
    }

    @Override
    public void saveExtracurricularInformation(Long studentId, ExtracurricularInformation information) {
        extracurricularRepository.findByStudentId(studentId).ifPresent(old -> information.setId(old.getId()));
        information.setStudentId(studentId);
        extracurricularRepository.save(information);
    }

    @Override
    public void deletePersonalInformation(Long studentId) {
        personalRepository.deleteByStudentId(studentId);
    }

    @Override
    public void deleteEducationInformation(Long studentId) {
        educationRepository.deleteByStudentId(studentId);
    }

    @Override
    public void deleteExtracurricularInformation(Long studentId) {
        extracurricularRepository.deleteByStudentId(studentId);
    }
}
