package ap1.victor.torreblanca.service;

import ap1.victor.torreblanca.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Mono<Product> create(Product product);
    Flux<Product> findAll();
    Mono<Product> findById(String id);
    Mono<Product> update(String id, Product product);
    Mono<Void> delete(String id);
}