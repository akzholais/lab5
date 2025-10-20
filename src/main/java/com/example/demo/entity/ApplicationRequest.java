package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "application_requests")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplicationRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false) private String userName;
    @Column(nullable=false, length=20) private String phone;
    @Column(nullable=false, length=2000) private String commentary;
    @Column(nullable=false) private boolean handled;

    @ManyToOne(optional=false, fetch = FetchType.LAZY)
    @JoinColumn(name="course_id")
    private Course course;

    @ManyToMany
    @JoinTable(
            name = "request_operator",
            joinColumns = @JoinColumn(name = "request_id"),
            inverseJoinColumns = @JoinColumn(name = "operator_id")
    )
    @Builder.Default
    private Set<Operator> operators = new LinkedHashSet<>();
}
