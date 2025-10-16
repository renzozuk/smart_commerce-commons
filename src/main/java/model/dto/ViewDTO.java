package model.dto;

import java.time.Instant;
import java.util.Objects;

public class ViewDTO {

    private String id;
    private ProductDTO product;
    private ConsumerDTO consumer;
    private Instant instant;

    public ViewDTO() {
    }

    public ViewDTO(String id, ProductDTO product, ConsumerDTO consumer, Instant instant) {
        this.id = id;
        this.product = product;
        this.consumer = consumer;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public Instant getInstant() {
        return instant;
    }

    public void setInstant(Instant instant) {
        this.instant = instant;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ViewDTO viewDTO)) return false;
        return Objects.equals(id, viewDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
