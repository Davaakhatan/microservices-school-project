package com.example.schools.feign;

import com.example.schools.dto.SchoolStudentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@FeignClient(name = "students")  // this should match the 'spring.application.name' of student-service
public interface StudentClient {

    @GetMapping("/api/v1/students/school/{school-id}")
    List<SchoolStudentDto> findAllStudentsBySchool(@PathVariable("school-id") Long schoolId);
}