package com.example.orchestrator.controller;

import com.example.orchestrator.dto.ProductDTO;
import com.example.orchestrator.service.OrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orchestrator")
public class OrchestratorController {

    @Autowired
    private OrchestratorService orchestratorService;

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<ProductDTO> products = orchestratorService.fetchAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        ProductDTO product = orchestratorService.fetchProductById(id);
        return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }

    @PostMapping("/products")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO product) {
        ProductDTO createdProduct = orchestratorService.createNewProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO product) {
        ProductDTO updatedProduct = orchestratorService.updateExistingProduct(id, product);
        return updatedProduct != null ? ResponseEntity.ok(updatedProduct) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        orchestratorService.removeProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/products/{id}/discount")
    public ResponseEntity<ProductDTO> getProductWithDiscount(
            @PathVariable Long id,
            @RequestParam(defaultValue = "10") Double discountPercent) {
        ProductDTO product = orchestratorService.getProductWithDiscount(id, discountPercent);
        return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }
}

