package by.tagaism.ws.productmicroservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import by.tagaism.ws.productmicroservice.service.ProductService;
import by.tagaism.ws.productmicroservice.service.dto.CreateProductDto;

@RestController
@RequestMapping("/product")

public class ProductController {
  private ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }
  
  @PostMapping
  public ResponseEntity<String> createProduct(@RequestBody CreateProductDto createBodyDto) {
    String productId = productService.createProduct(createBodyDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(productId);
  }
}