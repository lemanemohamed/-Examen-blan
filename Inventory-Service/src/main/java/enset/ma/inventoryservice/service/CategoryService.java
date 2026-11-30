package enset.ma.inventoryservice.service;

import enset.ma.inventoryservice.entity.Catégorie;
import enset.ma.inventoryservice.repository.CategoryRepos;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryService {
    private CategoryRepos categoryRepository;

    public CategoryService(CategoryRepos categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Catégorie> getallcategory() {
        return categoryRepository.findAll();
    }

    public Catégorie getcategorybyid(Long id) {
        return categoryRepository.findById(id).orElseThrow();
    }

    public void savecategory(Catégorie category) {
        categoryRepository.save(category);
    }

    public void deletecategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
