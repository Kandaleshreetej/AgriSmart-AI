package com.agrismartai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.agrismartai.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}