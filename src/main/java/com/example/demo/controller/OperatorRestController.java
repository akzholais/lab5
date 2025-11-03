package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operator;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.OperatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
@RequiredArgsConstructor
public class OperatorRestController {

    private final OperatorRepository operatorRepository;
    private final ApplicationRequestRepository applicationRequestRepository;

    @GetMapping
    public List<Operator> getAll() {
        return operatorRepository.findAll();
    }

    @PostMapping
    public Operator create(@RequestBody Operator operator) {
        return operatorRepository.save(operator);
    }

    @PutMapping("/{id}/assign/{requestId}")
    public ApplicationRequest assign(
            @PathVariable Long id,
            @PathVariable Long requestId
    ) {
        Operator operator = operatorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operator not found"));
        ApplicationRequest request = applicationRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        request.getOperators().add(operator);
        return applicationRequestRepository.save(request);
    }
}
