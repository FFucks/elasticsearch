package com.ffucks.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.GetResponse;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.ffucks.model.Product;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    private final ElasticsearchClient client;
    private final String INDEX = "products";

    public ProductService(ElasticsearchClient client) {
        this.client = client;
    }

    public void save(Product product) throws IOException {
        client.index(i -> i
            .index(INDEX)
            .id(product.getId())
            .document(product)
        );
    }

    public Product findById(String id) throws IOException {
        GetResponse<Product> response = client.get(g -> g
                        .index(INDEX)
                        .id(id),
                Product.class
        );

        return response.source();
    }

    public List<Product> search(String text) throws IOException {
        SearchResponse<Product> response = client.search(s -> s
                        .index(INDEX)
                        .query(q -> q
                                .match(m -> m
                                        .field("name")
                                        .query(text)
                                )
                        ),
                Product.class
        );

        return response.hits().hits().stream()
                .map(hit -> hit.source())
                .toList();
    }

    public void delete(String id) throws IOException {
        client.delete(d -> d
                .index(INDEX)
                .id(id)
        );
    }
}
