package enset.ma.inventoryservice.repository;

import enset.ma.inventoryservice.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepos extends JpaRepository<Produit,Long> {
}
