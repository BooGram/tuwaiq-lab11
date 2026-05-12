package com.example.tuwaiqlab11.Service;

import com.example.tuwaiqlab11.Api.ApiException;
import com.example.tuwaiqlab11.Model.Category;
import com.example.tuwaiqlab11.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryService {


    private final CategoryRepository categoryRepository;

    public List<Category> getCategorys() {
        return categoryRepository.findAll();
    }

    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    public void updateCategory(Integer id, Category category) {
        Category oldCategory = categoryRepository.findByCategoryId(id);

        if (oldCategory == null) {
            throw new ApiException("Category not found");
        }
        oldCategory.setName(category.getName());

        categoryRepository.save(oldCategory);
    }

    public void deleteCategory(Integer id) {
        Category selectedCategory = categoryRepository.findByCategoryId(id);

        if (selectedCategory == null) {
            throw new ApiException("Category not found");
        }
        categoryRepository.delete(selectedCategory);
    }
}
