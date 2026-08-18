package com.agrismartai.service;

import com.agrismartai.model.Product;
import com.agrismartai.repository.CategoryRepository;
import com.agrismartai.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.agrismartai.model.Category;

import java.util.List;

@Service
public class ProductService {
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

    public ProductService(
            ProductRepository productRepository,
            CategoryRepository categoryRepository
    ) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }


    // Add a new product
    public Product addProduct(Product product) {

        Long categoryId = product.getCategory().getId();

        Category category = categoryRepository
                .findById(categoryId)
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        product.setCategory(category);

        return productRepository.save(product);
    }
    
    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get product by ID
    public Product getProductById(Long id) {

        return productRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Product not found with ID: " + id
                        )
                );
    }

    // Update a product
    public Product updateProduct(
            Long id,
            Product updatedProduct
    ) {

        Product existingProduct =
                getProductById(id);

        existingProduct.setProductName(
                updatedProduct.getProductName()
        );

        Long categoryId = updatedProduct.getCategory().getId();

        Category category = categoryRepository
                .findById(categoryId)
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        existingProduct.setCategory(category);

        existingProduct.setBrand(
                updatedProduct.getBrand()
        );

        existingProduct.setModel(
                updatedProduct.getModel()
        );

        existingProduct.setPrice(
                updatedProduct.getPrice()
        );

        existingProduct.setRentalPricePerDay(
                updatedProduct.getRentalPricePerDay()
        );

        existingProduct.setProductCondition(
                updatedProduct.getProductCondition()
        );

        existingProduct.setManufacturingYear(
                updatedProduct.getManufacturingYear()
        );

        existingProduct.setDescription(
                updatedProduct.getDescription()
        );

        existingProduct.setLocation(
                updatedProduct.getLocation()
        );

        existingProduct.setAvailableForSale(
                updatedProduct.isAvailableForSale()
        );

        existingProduct.setAvailableForRent(
                updatedProduct.isAvailableForRent()
        );

        return productRepository.save(
                existingProduct
        );
    }
    
 // Search Products
    public List<Product> searchProducts(String keyword) {

        return productRepository.searchProducts(keyword);

    
    }
    
    public List<Product> getProductsByCategory(Long categoryId) {

        return productRepository.findByCategoryId(categoryId);

    }
    public List<Product> getProductsByLocation(String location) {

        return productRepository.findByLocationIgnoreCase(location);

    }
    public List<Product> getProductsByPriceRange(Double min, Double max) {

        return productRepository.findByPriceBetween(min, max);

    }
    
    public List<Product> getProductsForSale() {

        return productRepository.findByAvailableForSaleTrue();

    }
    
    public List<Product> getProductsForRent() {

        return productRepository.findByAvailableForRentTrue();

    }
    
    public List<Product> getLatestProducts() {

        return productRepository.findTop10ByOrderByIdDesc();

    }

    // Delete a product
    public void deleteProduct(Long id) {

        Product product = getProductById(id);

        productRepository.delete(product);
    }
}

