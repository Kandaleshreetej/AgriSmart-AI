package com.agrismartai.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agrismartai.model.Category;
import com.agrismartai.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Save Category
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    // Get All Categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Get Category By Id
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    // Update Category
    public Category updateCategory(Long id, Category updatedCategory) {

        Category existingCategory =
                categoryRepository.findById(id).orElse(null);

        if (existingCategory != null) {

            existingCategory.setCategoryName(updatedCategory.getCategoryName());
            existingCategory.setDescription(updatedCategory.getDescription());
            existingCategory.setImageUrl(updatedCategory.getImageUrl());

            return categoryRepository.save(existingCategory);
        }

        return null;
    }

    // Delete Category
    public String deleteCategory(Long id) {

        categoryRepository.deleteById(id);

        return "Category Deleted Successfully";
    }
}