package com.example.schools.service;

import com.example.schools.dto.FullSchoolResponse;
import com.example.schools.dto.SchoolStudentDto;
import com.example.schools.feign.StudentClient;
import com.example.schools.model.School;
import com.example.schools.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SchoolService {

    private final SchoolRepository repository;
    private final StudentClient client;

    public void saveSchool(School school) {
        repository.save(school);
    }

    public List<School> findAllSchools() {
        return repository.findAll();
    }

    // ✅ Main method fix: correct method name used in controller
    public FullSchoolResponse findSchoolWithStudents(Long schoolId) {
        School school = repository.findById(schoolId)
                .orElse(School.builder()
                        .name("NOT_FOUND")
                        .email("NOT_FOUND")
                        .build());

        List<SchoolStudentDto> students = client.findAllStudentsBySchool(schoolId);

        return FullSchoolResponse.builder()
                .name(school.getName())
                .email(school.getEmail())
                .students(students)
                .build();
    }
}
