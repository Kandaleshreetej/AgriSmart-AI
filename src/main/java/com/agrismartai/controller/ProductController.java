package com.agrismartai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.agrismartai.model.Product;
import com.agrismartai.service.ImageUploadService;
import com.agrismartai.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

	@Autowired
    private final ProductService productService;
    @Autowired
    private ImageUploadService imageUploadService;

    public ProductController(
            ProductService productService
    ) {
        this.productService = productService;
    }

    // Add product
    @PostMapping
    public ResponseEntity<Product> addProduct(
            @RequestBody Product product
    ) {

        Product savedProduct =
                productService.addProduct(product);

        return new ResponseEntity<>(
                savedProduct,
                HttpStatus.CREATED
        );
    }
    @PostMapping("/upload")
    public Product uploadProduct(

            @RequestParam("product")
            String productJson,

            @RequestParam("image")
            MultipartFile image

    ) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        Product product =
                mapper.readValue(productJson,
                                 Product.class);

        String imageUrl =
                imageUploadService.uploadImage(image);

        product.setImageUrl(imageUrl);

        return productService.addProduct(product);
    }

    // Get all products
    @GetMapping
    public ResponseEntity<List<Product>>
    getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts()
        );
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product>
    getProductById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                productService.getProductById(id)
        );
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<Product>
    updateProduct(
            @PathVariable Long id,
            @RequestBody Product product
    ) {

        return ResponseEntity.ok(
                productService.updateProduct(
                        id,
                        product
                )
        );
    }
    @GetMapping("/search")
    public List<Product> searchProducts(

            @RequestParam String keyword

    ) {

        return productService.searchProducts(keyword);

    }

    @GetMapping("/category/{id}")
    public List<Product> getProductsByCategory(
            @PathVariable Long id) {

        return productService.getProductsByCategory(id);

    }
    
    @GetMapping("/location/{location}")
    public List<Product> getProductsByLocation(
            @PathVariable String location) {

        return productService.getProductsByLocation(location);

    }
    @GetMapping("/price")
    public List<Product> getProductsByPriceRange(

            @RequestParam Double min,

            @RequestParam Double max) {

        return productService.getProductsByPriceRange(min, max);

    }
    
    @GetMapping("/sale")
    public List<Product> getProductsForSale() {

        return productService.getProductsForSale();

    }
    
    @GetMapping("/rent")
    public List<Product> getProductsForRent() {

        return productService.getProductsForRent();

    }
    
    @GetMapping("/latest")
    public List<Product> getLatestProducts() {

        return productService.getLatestProducts();

    }
    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteProduct(
            @PathVariable Long id
    ) {

        productService.deleteProduct(id);

        return ResponseEntity.ok(
                "Product deleted successfully"
        );
    }
}