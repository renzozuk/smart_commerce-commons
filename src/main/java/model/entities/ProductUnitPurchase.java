package model.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Objects;
import java.util.UUID;

@Table("product_units_purchases")
public class ProductUnitPurchase {

    @Id
    private UUID id;

    @Column("product_unit_id")
    private UUID productUnitId;

    @Column("purchase_id")
    private UUID purchaseId;

    public ProductUnitPurchase() {
    }

    public ProductUnitPurchase(UUID id, UUID productUnitId, UUID purchaseId) {
        this.id = id;
        this.productUnitId = productUnitId;
        this.purchaseId = purchaseId;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getProductUnitId() {
        return productUnitId;
    }

    public void setProductUnitId(UUID productUnitId) {
        this.productUnitId = productUnitId;
    }

    public UUID getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(UUID purchaseId) {
        this.purchaseId = purchaseId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductUnitPurchase that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
