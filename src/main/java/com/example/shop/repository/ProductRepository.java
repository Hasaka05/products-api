package com.example.shop.repository;

import uk.ac.westminster.products_api.Product;
import com.example.shop.repository.ProductRepository;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save (Product product);

    void delete (Long id);
}
