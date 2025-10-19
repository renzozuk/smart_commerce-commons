package model.dto;

import model.entities.enums.ProductUnitStatus;

import java.util.Objects;

public class ProductUnitDTO {

    private String id;
    private String referenceNumber;
    private String productId;
    private ProductUnitStatus status;

    public ProductUnitDTO() {
    }

    public ProductUnitDTO(String id, String referenceNumber, String productId, ProductUnitStatus status) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.productId = productId;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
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
        if (!(o instanceof ProductUnitDTO that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
