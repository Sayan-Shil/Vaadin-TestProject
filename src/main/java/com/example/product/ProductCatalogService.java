package com.example.product;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductCatalogService {
    private final ProductRepository productRepository;
    private final ProductDetailsRepository productDetailsRepository;

    public ProductCatalogService(ProductRepository productRepository, ProductDetailsRepository productDetailsRepository) {
        this.productRepository = productRepository;
        this.productDetailsRepository = productDetailsRepository;
    }

    public List<ProductCatalogItem> findItems(String searchTerm,
                                              Pageable pageable) {
        return productRepository
                .findByNameContainingIgnoreCase(searchTerm, pageable).getContent();
    }

    public Optional<ProductDetails> findDetailsById(Long id) {
        return productDetailsRepository.findById(id);
    }

    public Optional<ProductCatalogItem> findItemById(Long id) {
        return productRepository.findById(id);
    }

    @Transactional
    public ProductDetails save(ProductDetails productDetails) {
        return productDetailsRepository.save(new ProductDetails(productDetails));
    }
}
