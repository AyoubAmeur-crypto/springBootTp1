package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.demo.Repo;
import com.example.demo.models.Product;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/api/products")
public class RestController {

    @Autowired
    Repo ProductRepository;

    @GetMapping
    public List<Product> listerProducts() {
        return ProductRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Integer id) {
        return ProductRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> creerProduct(@RequestBody Product product) {
        Product savedProduct = ProductRepository.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> modifierProduct(@PathVariable Integer id, @RequestBody Product ProductDetails) {
        return ProductRepository.findById(id)
                .map(ProductExistant -> {
                    ProductExistant.setNom(ProductDetails.getNom());
                    ProductExistant.setDescription(ProductDetails.getDescription());
                    ProductExistant.setPrix(ProductDetails.getPrix());
                    ProductExistant.setCodeBarre(ProductDetails.getCodeBarre());
                    ProductExistant.setDateExpiration(ProductDetails.getDateExpiration());
                    ProductExistant.setCategorie(ProductDetails.getCategorie());
                    ProductExistant.setFournisseur(ProductDetails.getFournisseur());
                    ProductExistant.setDetaildProduct(ProductDetails.getDetaildProduct());
                    ProductExistant.setTags(ProductDetails.getTags());

                    return ResponseEntity.ok(ProductRepository.save(ProductExistant));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> supprimerProduct(@PathVariable Integer id) {
        return ProductRepository.findById(id)
                .map(Product -> {
                    ProductRepository.delete(Product);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
