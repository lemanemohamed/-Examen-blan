package enset.ma.inventoryservice.web;

import enset.ma.inventoryservice.entity.Catégorie;
import enset.ma.inventoryservice.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/catagory-service")
public class CatogoryController {
    @Autowired
    private CategoryService categoryService;


    @GetMapping
    public List<Catégorie> getallcategory() {
        return categoryService.getallcategory();
    }

    @GetMapping("/{id}")
    public Catégorie getcategorybyid(@PathVariable Long id) {
        return categoryService.getcategorybyid(id);
    }

    @PostMapping
    public void savecategory(@RequestBody Catégorie category) {
        categoryService.savecategory(category);
    }

    @DeleteMapping("/{id}")
    public void deletecategory(@PathVariable Long id) {
        categoryService.deletecategory(id);
    }
}
