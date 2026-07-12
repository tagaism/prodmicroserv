package by.tagaism.ws.productmicroservice.service;

import by.tagaism.ws.productmicroservice.service.dto.CreateProductDto;

import java.util.concurrent.ExecutionException;

public interface ProductService {
  String createProduct(CreateProductDto createProductDto) throws InterruptedException, ExecutionException;
}
