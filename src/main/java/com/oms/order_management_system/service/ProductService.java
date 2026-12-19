package com.oms.order_management_system.service;

import org.springframework.stereotype.Service;

import com.oms.order_management_system.dto.ProductRequest;
import com.oms.order_management_system.dto.ProductResponse;
import com.oms.order_management_system.entity.Product;
import com.oms.order_management_system.exception.ProductNotFoundException;
import com.oms.order_management_system.repository.ProductRepository;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public ProductResponse getProductById(Long id){
        Product product = productRepository.findById(id)
            .orElseThrow(() ->
                new ProductNotFoundException(
                    "Product not found with id: " + id
                )
            );
        return mapToResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request){
        Product product = mapToEntity(request);
        product = productRepository.save(product);
        return mapToResponse(product);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product = productRepository.save(product);
        return mapToResponse(product);
    }

    public void deleteProduct(Long id) {
        if(productRepository.existsById(id)){
            productRepository.deleteById(id);

        } else{
            throw new ProductNotFoundException("Product not found with id: " + id);
        }
       
    }

    private Product mapToEntity(ProductRequest request){
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        return product;  
    }

    private ProductResponse mapToResponse(Product product){
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());
        return response;
    }


}
