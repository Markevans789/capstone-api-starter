package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    // Get all categories
    public List<Category> getAllCategories()
    {
        return categoryRepository.findAll();
    }

    // Get category by ID
    public Category getById(int categoryId)
    {
        return categoryRepository.findById(categoryId)
                .orElse(null);
    }

    // Create a new category
    public Category create(Category category)
    {
        return categoryRepository.save(category);
    }

    // Update an existing category
    public Category update(int categoryId, Category category)
    {
        Category existingCategory = categoryRepository
                .findById(categoryId)
                .orElse(null);

        if (existingCategory == null)
        {
            return null;
        }

        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());

        return categoryRepository.save(existingCategory);
    }

    // Delete a category
    public void delete(int categoryId)
    {
        if (categoryRepository.existsById(categoryId))
        {
            categoryRepository.deleteById(categoryId);
        }
    }
}