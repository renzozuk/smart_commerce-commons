package model.entities;

import model.entities.enums.ProductUnitStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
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

    @Column("purchase_ids")
    private Set<UUID> purchaseIds = new HashSet<>();

    @Column("return_ids")
    private Set<UUID> returnIds = new HashSet<>();

    @Column
    private ProductUnitStatus status;

    public ProductUnit() {
    }

    public ProductUnit(UUID id, String referenceNumber, Product product, UUID productId, Set<UUID> purchaseIds, Set<UUID> returnIds, ProductUnitStatus status) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.product = product;
        this.productId = productId;
        this.purchaseIds = purchaseIds;
        this.returnIds = returnIds;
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

    public Set<UUID> getPurchaseIds() {
        return purchaseIds;
    }

    public void setPurchaseIds(Set<UUID> purchaseIds) {
        this.purchaseIds = purchaseIds;
    }

    public Set<UUID> getReturnIds() {
        return returnIds;
    }

    public void setReturnIds(Set<UUID> returnIds) {
        this.returnIds = returnIds;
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
