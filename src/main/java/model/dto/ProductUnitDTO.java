package model.dto;

import model.entities.enums.ProductUnitStatus;

import java.util.Objects;

public class ProductUnitDTO {

    private String id;
    private String referenceNumber;
    private ProductDTO product;
    private ProductUnitStatus status;

    public ProductUnitDTO() {
    }

    public ProductUnitDTO(String id, String referenceNumber, ProductDTO product, ProductUnitStatus status) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.product = product;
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

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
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
