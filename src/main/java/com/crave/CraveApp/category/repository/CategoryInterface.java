package com.crave.CraveApp.category.repository;

import com.crave.CraveApp.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryInterface extends JpaRepository<Category, Long> {


}
