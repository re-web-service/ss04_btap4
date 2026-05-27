package com.bt01.controller;

import com.bt01.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    private List<Product> products = new ArrayList<>(
            Arrays.asList(
                    new Product(1L, "Laptop", 1500.0),
                    new Product(2L, "Phone", 800.0),
                    new Product(3L, "Mouse", 50.0)
            )
    );

    // PUT: cập nhật sản phẩm
    @PutMapping("/products/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long productId,
            @RequestBody Product updatedProduct) {

        for (Product p : products) {

            if (p.getId().equals(productId)) {

                p.setName(updatedProduct.getName());
                p.setPrice(updatedProduct.getPrice());

                return ResponseEntity.ok(p);
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Không tìm thấy sản phẩm với ID: " + productId);
    }

    // DELETE: xóa sản phẩm
    @DeleteMapping("/products/{productId}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable Long productId) {

        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {

            Product p = iterator.next();

            if (p.getId().equals(productId)) {

                iterator.remove();

                return ResponseEntity.ok(
                        "Đã xóa sản phẩm có ID: " + productId
                );
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Không tìm thấy sản phẩm với ID: " + productId);
    }
}