package model.dto;

import model.entities.enums.ProductUnitStatus;

import java.util.Objects;
import java.util.UUID;

public class ProductUnitPostRequest {

    private UUID id;
    private String referenceNumber;
    private UUID productId;
    private ProductUnitStatus status;

    public ProductUnitPostRequest() {
    }

    public ProductUnitPostRequest(UUID id, String referenceNumber, UUID productId, ProductUnitStatus status) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.productId = productId;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public ProductUnitStatus getStatus() {
        return status;
    }

    public void setStatus(ProductUnitStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductUnitPostRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
