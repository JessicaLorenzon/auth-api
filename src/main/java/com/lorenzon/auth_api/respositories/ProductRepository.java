package com.lorenzon.auth_api.respositories;

import com.lorenzon.auth_api.domain.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
