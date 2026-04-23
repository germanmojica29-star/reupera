package com.example.RecuGerman.repository;

import com.example.RecuGerman.model.Tirito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiritoRepository extends JpaRepository<Tirito, Long> {
}