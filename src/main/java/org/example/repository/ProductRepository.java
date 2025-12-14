package org.example.repository;

import java.util.List;

import org.example.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ProductRepository extends MongoRepository<Product, String> {

  // 分页 + 包含查询
  Page<Product> findByNameContaining(String keyword, Pageable pageable);

  // 分页 + 忽略大小写
  Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

  Page<Product> findByDescContaining(String keyword, Pageable pageable);

  // 分页 + 忽略大小写
  Page<Product> findByDescContainingIgnoreCase(String keyword, Pageable pageable);

}
