package ecommerce_backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="products")
public class Product {
    @Id 
    private Integer productId;
    private String name;
    private Double price;

    public Product(){
    }

    public Integer getProductId() {
            return productId;
    }
    public String getName() {
        return name;
    }
    public Double getPrice() {
        return price;
    }

}
