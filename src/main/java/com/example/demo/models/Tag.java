

package com.example.demo.models;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;


@Entity
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String libelle;

    // Relation ManyToMany inverse [cite: 43, 44]
    @ManyToMany(mappedBy = "tags")
    private Set<Product> Products;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    
    @JsonIgnore
    public Set<Product> getProducts() {
        return Products;
    }

    @JsonIgnore

    public void setProducts(Set<Product> Products) {
        this.Products = Products;
    }

}
