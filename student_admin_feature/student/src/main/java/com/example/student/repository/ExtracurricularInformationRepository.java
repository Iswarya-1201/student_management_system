package com.example.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student.entity.ExtracurricularInformation;
import java.util.Optional;

public interface ExtracurricularInformationRepository extends JpaRepository<ExtracurricularInformation, Long> {
    Optional<ExtracurricularInformation> findByStudentId(Long studentId);
    void deleteByStudentId(Long studentId);
}
