package com.example.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student.entity.EducationInformation;
import java.util.Optional;

public interface EducationInformationRepository extends JpaRepository<EducationInformation, Long> {
    Optional<EducationInformation> findByStudentId(Long studentId);
    void deleteByStudentId(Long studentId);
}
