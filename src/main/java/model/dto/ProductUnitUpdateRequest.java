package model.dto;

import model.entities.enums.ProductUnitStatus;

import java.util.Objects;
import java.util.UUID;

public class ProductUnitUpdateRequest {

    private UUID id;
    private String referenceNumber;
    private ProductUnitStatus status;

    public ProductUnitUpdateRequest() {
    }

    public ProductUnitUpdateRequest(UUID id, String referenceNumber, ProductUnitStatus status) {
        this.id = id;
        this.referenceNumber = referenceNumber;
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

    public ProductUnitStatus getStatus() {
        return status;
    }

    public void setStatus(ProductUnitStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductUnitUpdateRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
