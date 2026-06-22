package by.tagaism.ws.productmicroservice.service;

import by.tagaism.ws.productmicroservice.service.dto.CreateProductDto;

public interface ProductService {
  String createProduct(CreateProductDto createProductDto);
}
