package model.entities;

import model.entities.enums.ProductUnitStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Table(name = "product_units")
public class ProductUnit implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    private UUID id;

    @Column
    private String referenceNumber;

    @Transient
    private Product product;

    @Column("product_id")
    private UUID productId;

    @Column
    private ProductUnitStatus status;

    public ProductUnit() {
    }

    public ProductUnit(UUID id, String referenceNumber, Product product, UUID productId, ProductUnitStatus status) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.product = product;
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

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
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
        if (!(o instanceof ProductUnit that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
