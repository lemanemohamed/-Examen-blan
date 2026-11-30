package enset.ma.inventoryservice.web;

import enset.ma.inventoryservice.entity.Produit;
import enset.ma.inventoryservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-service")
public class ProuitController {
    @Autowired
    private ProductService productService;
    @GetMapping("/products")
    public List<Produit> getallproduct() {
        return productService.getallproduct();
    }
    @GetMapping("/{id}")
    public Produit getproductbyid(@PathVariable Long id) {
        return productService.getproductbyid(id);
    }

    @PostMapping
    public void saveproduct(@RequestBody Produit product) {
        productService.saveproduct(product);
    }

    @DeleteMapping("/{id}")
    public void deleteproduct(@PathVariable Long id) {
        productService.deleteproduct(id);
    }

}
