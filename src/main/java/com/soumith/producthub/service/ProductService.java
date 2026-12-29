package com.soumith.producthub.service;

import com.soumith.producthub.client.FakeStoreClient;
import com.soumith.producthub.dto.ProductRequest;
import com.soumith.producthub.dto.ProductResponse;
import com.soumith.producthub.entity.Product;
import com.soumith.producthub.exception.ProductNotFoundException;
import com.soumith.producthub.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductService {
    private final ProductRepository repository;
    private final FakeStoreClient fakeStoreClient;

    public ProductService(ProductRepository repository, FakeStoreClient fakeStoreClient) {
        this.repository = repository;
        this.fakeStoreClient = fakeStoreClient;
    }

    public ProductResponse create(ProductRequest request) {
        Product product = new Product(request.title().trim(), request.price(),
                request.category().trim(), request.description().trim(), normalizeImage(request.imageUrl()));
        return ProductResponse.from(repository.save(product));
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(ProductResponse::from);
    }

    @Transactional(readOnly = true)
    public ProductResponse findOne(Long id) {
        return ProductResponse.from(requireProduct(id));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = requireProduct(id);
        product.setTitle(request.title().trim());
        product.setPrice(request.price());
        product.setCategory(request.category().trim());
        product.setDescription(request.description().trim());
        product.setImageUrl(normalizeImage(request.imageUrl()));
        return ProductResponse.from(repository.save(product));
    }

    public void delete(Long id) {
        repository.delete(requireProduct(id));
    }

    @Transactional(readOnly = true)
    public List<FakeStoreClient.RemoteProduct> fakeStoreAll() {
        return fakeStoreClient.findAll();
    }

    @Transactional(readOnly = true)
    public FakeStoreClient.RemoteProduct fakeStoreById(Long id) {
        return fakeStoreClient.findById(id);
    }

    private Product requireProduct(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    private String normalizeImage(String imageUrl) {
        return imageUrl == null || imageUrl.isBlank() ? null : imageUrl.trim();
    }
}
