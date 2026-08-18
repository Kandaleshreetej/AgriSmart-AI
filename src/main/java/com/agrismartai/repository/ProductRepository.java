package com.agrismartai.repository;

import com.agrismartai.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agrismartai.model.Product;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface ProductRepository 
	extends JpaRepository<Product, Long> {
	@Query("""
			SELECT p
			FROM Product p
			WHERE LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%'))
			   OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))
			   OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
			""")
			List<Product> searchProducts(@Param("keyword") String keyword);
	        List<Product> findByCategoryId(Long categoryId);
	        List<Product> findByLocationIgnoreCase(String location);
	        List<Product> findByPriceBetween(Double min, Double max);
	        List<Product> findByAvailableForSaleTrue();
	        List<Product> findByAvailableForRentTrue();
	        List<Product> findTop10ByOrderByIdDesc();

}
