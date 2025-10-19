package model.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.Instant;
import java.util.Objects;

public class ViewDTO {

    private String id;
    private String productId;
    private String consumerId;
    private Instant instant;

    public ViewDTO() {
    }

    public ViewDTO(String id, String productId, String consumerId, Instant instant) {
        this.id = id;
        this.productId = productId;
        this.consumerId = consumerId;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(String consumerId) {
        this.consumerId = consumerId;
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
