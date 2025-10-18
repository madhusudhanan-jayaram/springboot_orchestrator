package com.example.orchestrator.service;

import com.example.orchestrator.client.CrudServiceClient;
import com.example.orchestrator.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrchestratorService {

    @Autowired
    private CrudServiceClient crudServiceClient;

    public List<ProductDTO> fetchAllProducts() {
        // You can add additional orchestration logic here
        // For example: logging, data transformation, calling multiple services, etc.
        System.out.println("Orchestrator: Fetching all products from CRUD service");
        return crudServiceClient.getAllProducts();
    }

    public ProductDTO fetchProductById(Long id) {
        System.out.println("Orchestrator: Fetching product with id: " + id);
        return crudServiceClient.getProductById(id);
    }

    public ProductDTO createNewProduct(ProductDTO product) {
        System.out.println("Orchestrator: Creating new product: " + product.getName());
        // Add any business logic or validation here
        return crudServiceClient.createProduct(product);
    }

    public ProductDTO updateExistingProduct(Long id, ProductDTO product) {
        System.out.println("Orchestrator: Updating product with id: " + id);
        return crudServiceClient.updateProduct(id, product);
    }

    public void removeProduct(Long id) {
        System.out.println("Orchestrator: Deleting product with id: " + id);
        crudServiceClient.deleteProduct(id);
    }

    // Example of orchestration: Get product and calculate discount
    public ProductDTO getProductWithDiscount(Long id, Double discountPercent) {
        ProductDTO product = crudServiceClient.getProductById(id);
        if (product != null && discountPercent != null && discountPercent > 0) {
            Double discountedPrice = product.getPrice() * (1 - discountPercent / 100);
            product.setPrice(discountedPrice);
            product.setDescription(product.getDescription() + " (Discount applied: " + discountPercent + "%)");
        }
        return product;
    }
}

