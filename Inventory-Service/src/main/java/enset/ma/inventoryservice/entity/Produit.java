package enset.ma.inventoryservice.entity;

import enset.ma.inventoryservice.enumerations.StatusProduct;
import jakarta.persistence.*;

public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double price;

    private int quantity;

    @Enumerated(EnumType.STRING)
    private StatusProduct status;

    @ManyToOne
    private Catégorie category;
}
