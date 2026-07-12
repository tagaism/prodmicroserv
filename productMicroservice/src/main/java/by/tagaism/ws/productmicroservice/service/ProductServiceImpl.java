package by.tagaism.ws.productmicroservice.service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;

import by.tagaism.ws.productmicroservice.service.dto.CreateProductDto;
import by.tagaism.ws.productmicroservice.service.event.ProductCreatedEvent;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService{

  private final KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;
  private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

  public ProductServiceImpl(KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  @Override
  public String createProduct(CreateProductDto createProductDto) throws InterruptedException, ExecutionException {
    //TODO save to DB
    String productId = UUID.randomUUID().toString();

    ProductCreatedEvent productCreatedEvent = new ProductCreatedEvent(
      productId, createProductDto.getTitle(),
      createProductDto.getPrice(), createProductDto.getQuantity()
    );

    SendResult<String, ProductCreatedEvent> result = kafkaTemplate.send("product-create-events-topic", productId, productCreatedEvent).get();

    LOGGER.info("Topic: {}", result.getRecordMetadata().topic());
    LOGGER.info("Partition: {}", result.getRecordMetadata().partition());
    LOGGER.info("Offset: {}", result.getRecordMetadata().offset());
    LOGGER.info("Timestamp: {}", result.getRecordMetadata().timestamp());

    LOGGER.info("Return: {}", productId);

    return productId ;
  }
}
