
package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Course;
import com.example.demo.entity.Operator;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.OperatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class ApplicationRequestRestController {

    private final ApplicationRequestRepository applicationRequestRepository;
    private final CourseRepository courseRepository;
    private final OperatorRepository operatorRepository;

    @GetMapping
    public List<ApplicationRequest> getAll() {
        return applicationRequestRepository.findAll();
    }

    @GetMapping("/{id}")
    public ApplicationRequest getOne(@PathVariable Long id) {
        return applicationRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    @PostMapping
    public ApplicationRequest create(@RequestBody ApplicationRequestDto dto) {
        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        ApplicationRequest req = new ApplicationRequest();
        req.setUserName(dto.getUserName());
        req.setPhone(dto.getPhone());
        req.setCommentary(dto.getCommentary());
        req.setHandled(dto.isHandled());
        req.setCourse(course);

        if (dto.getOperatorIds() != null) {
            dto.getOperatorIds().forEach(opId ->
                    operatorRepository.findById(opId)
                            .ifPresent(op -> req.getOperators().add(op))
            );
        }

        return applicationRequestRepository.save(req);
    }

    @PutMapping("/{id}")
    public ApplicationRequest update(@PathVariable Long id,
                                     @RequestBody ApplicationRequestDto dto) {
        ApplicationRequest req = applicationRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        req.setUserName(dto.getUserName());
        req.setPhone(dto.getPhone());
        req.setCommentary(dto.getCommentary());
        req.setHandled(dto.isHandled());
        req.setCourse(course);

        req.getOperators().clear();
        if (dto.getOperatorIds() != null) {
            dto.getOperatorIds().forEach(opId ->
                    operatorRepository.findById(opId)
                            .ifPresent(op -> req.getOperators().add(op))
            );
        }

        return applicationRequestRepository.save(req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        applicationRequestRepository.deleteById(id);
    }

    @lombok.Data
    public static class ApplicationRequestDto {
        private String userName;
        private String phone;
        private String commentary;
        private boolean handled;
        private Long courseId;
        private List<Long> operatorIds;
    }
}
