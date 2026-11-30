package enset.ma.inventoryservice.repository;

import enset.ma.inventoryservice.entity.Catégorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepos extends JpaRepository<Catégorie,Long> {
}
