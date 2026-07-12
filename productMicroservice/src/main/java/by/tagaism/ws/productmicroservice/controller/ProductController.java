package by.tagaism.ws.productmicroservice.controller;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.concurrent.ExecutionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

  private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

  public ProductController(ProductService productService) {
    this.productService = productService;
  }
  
  @PostMapping
  public ResponseEntity<Object> createProduct(@RequestBody CreateProductDto createBodyDto) {
    String productId;
    try {
      productId = productService.createProduct(createBodyDto);
    } catch (Exception e) {
      // TODO Auto-generated catch block
      LOGGER.error("Error creating product: {}", e.getMessage(), e);
      StringWriter stackTrace = new StringWriter();
      e.printStackTrace(new PrintWriter(stackTrace));
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorMessage(new Date(), e.getMessage(), stackTrace.toString()));
    }
    return ResponseEntity.status(HttpStatus.CREATED).body(productId);
  }
}