package com.examly.toystore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.toystore.model.Category;
import com.examly.toystore.model.Toy;
import com.examly.toystore.repository.CategoryRepository;
import com.examly.toystore.repository.ToyRepository;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ToyRepository toyRepository;

    public CategoryService(CategoryRepository categoryRepository, ToyRepository toyRepository) {
    this.categoryRepository=categoryRepository;
    this.toyRepository=toyRepository;
    }
 

public List<Category> getAllCategeries() {
    return categoryRepository.findAll();
}

public boolean  isCategoryListEmpty() {
    return categoryRepository.count()==0;
}

public Optional<Category> getCategoryById(Long id) 
{
    return categoryRepository.findById(id);
}
public Category createCategory(Category category) {
    if(categoryRepository.existsByName(category.getName())) {
        throw new RuntimeException("Category with name already exists");
    }
    return categoryRepository.save(category);
}

public Category updateCategory(Long id, Category updatedCategory) {
    return categoryRepository.findById(id).map(category ->{
        category.setName(updatedCategory.getName());
        return categoryRepository.save(category);
    }).orElse(null);
}

public boolean deleteCategory(Long id) {
    if(categoryRepository.existsById(id)) {
        List<Toy> toys =toyRepository.findByCategoryId(id);
        if(!toys.isEmpty()) {
            throw new RuntimeException("Cannot delete category with existing toys.");
        }
       

        categoryRepository.deleteById(id);
        return true;
    }
    return false;
}
}


