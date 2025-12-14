package org.example.repository;

import java.util.List;

import org.example.entity.Category;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface CategoryRepository extends MongoRepository<Category, String> {

  List<Category> findCategoryByParentId( String parentId );

}
