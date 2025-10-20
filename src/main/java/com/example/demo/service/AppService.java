package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
@RequiredArgsConstructor
public class AppService {
    private final CourseRepository courseRepo;
    private final OperatorRepository operatorRepo;
    private final ApplicationRequestRepository requestRepo;

    public List<ApplicationRequest> allRequests(){ return requestRepo.findAll(); }
    public List<Course> allCourses(){ return courseRepo.findAll(); }
    public List<Operator> allOperators(){ return operatorRepo.findAll(); }

    public ApplicationRequest createRequest(ApplicationRequest r, Long courseId){
        r.setCourse(courseRepo.findById(courseId).orElseThrow());
        r.setHandled(false);
        return requestRepo.save(r);
    }

    public ApplicationRequest getRequest(Long id){
        return requestRepo.findById(id).orElseThrow();
    }

    public ApplicationRequest assignOperators(Long requestId, Set<Long> operatorIds){
        ApplicationRequest req = getRequest(requestId);
        req.getOperators().addAll(new LinkedHashSet<>(operatorRepo.findAllById(operatorIds)));
        if (!req.isHandled()) req.setHandled(true);
        return requestRepo.save(req);
    }


    public void deleteRequest(Long id) {
        ApplicationRequest r = getRequest(id);
        requestRepo.delete(r);
    }


    public ApplicationRequest removeOperator(Long requestId, Long operatorId){
        ApplicationRequest req = getRequest(requestId);
        req.getOperators().removeIf(o -> o.getId().equals(operatorId));
        return requestRepo.save(req);
    }
}
