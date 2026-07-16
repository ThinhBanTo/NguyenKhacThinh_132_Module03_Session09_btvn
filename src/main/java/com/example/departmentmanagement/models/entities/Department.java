package com.example.departmentmanagement.models.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long id;

    private String name;
    private String description;

    @OneToMany(mappedBy = "department")
    @JsonIgnore   //Ignore thằng này tránh Deadlock
    private Set<Employee> employees;
}
