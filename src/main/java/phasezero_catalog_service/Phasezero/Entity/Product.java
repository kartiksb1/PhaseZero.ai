package phasezero_catalog_service.Phasezero.Entity;


import java.time.Instant;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    private String partNumber;
    private String partName;
    private String category;
    private double price;
    private int stock;
    private Instant createdAt;

}

