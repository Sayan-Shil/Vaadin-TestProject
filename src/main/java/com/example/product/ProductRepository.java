package com.example.product;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

import java.util.Optional;

public interface ProductRepository extends PagingAndSortingRepository<ProductCatalogItem, Long> {
    Slice<ProductCatalogItem> findByNameContainingIgnoreCase(String name,
                                                             Pageable pageable);
    Optional<ProductCatalogItem> findById(Long id);
}
