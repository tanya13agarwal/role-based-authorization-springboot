package com.Auth.RoleBasedAuthorization.repository;

import com.Auth.RoleBasedAuthorization.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}