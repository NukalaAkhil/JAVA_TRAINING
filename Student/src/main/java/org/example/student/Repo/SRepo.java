package org.example.student.Repo;

import org.example.student.Entity.SEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SRepo extends JpaRepository<SEntity,Integer> {
}