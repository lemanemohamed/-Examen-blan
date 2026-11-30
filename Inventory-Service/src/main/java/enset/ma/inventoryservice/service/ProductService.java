package enset.ma.inventoryservice.service;

import enset.ma.inventoryservice.entity.Produit;
import enset.ma.inventoryservice.repository.ProductRepos;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRepos productRepository;

    public ProductService(ProductRepos productRepos) {
        this.productRepository = productRepos;
    }
    public List<Produit> getallproduct() {
        return productRepository.findAll();
    }

    public Produit getproductbyid(Long id) {
        return productRepository.findById(id).orElseThrow();
    }

    public void saveproduct(Produit product) {
        productRepository.save(product);
    }

    public void deleteproduct(Long id) {
        productRepository.deleteById(id);
    }

}
