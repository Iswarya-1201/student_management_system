package com.example.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student.entity.PersonalInformation;
import java.util.Optional;

public interface PersonalInformationRepository extends JpaRepository<PersonalInformation, Long> {
    Optional<PersonalInformation> findByStudentId(Long studentId);
    void deleteByStudentId(Long studentId);
}
