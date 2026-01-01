package com.cats.cat.repository;

import com.cats.cat.entity.Cat;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<Cat, Long>{
    List<Cat> findByNameContainingIgnoreCase(String name);

    List<Cat> findByOwnerUsername(String username);
}
