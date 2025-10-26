package model.dto;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class ViewResponse {

    private UUID id;
    private ProductDTO product;
    private ConsumerDTO consumer;
    private LocalDateTime instant;

    public ViewResponse() {
    }

    public ViewResponse(UUID id, ProductDTO product, ConsumerDTO consumer, LocalDateTime instant) {
        this.id = id;
        this.product = product;
        this.consumer = consumer;
        this.instant = instant;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }

    public ConsumerDTO getConsumer() {
        return consumer;
    }

    public void setConsumer(ConsumerDTO consumer) {
        this.consumer = consumer;
    }

    public LocalDateTime getInstant() {
        return instant;
    }

    public void setInstant(LocalDateTime instant) {
        this.instant = instant;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ViewResponse viewResponse)) return false;
        return Objects.equals(id, viewResponse.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
