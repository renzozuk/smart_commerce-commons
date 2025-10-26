package model.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Objects;
import java.util.UUID;

@Table("product_units_returns")
public class ProductUnitReturn {

    @Id
    private UUID id;

    @Column("product_unit_id")
    private UUID productUnitId;

    @Column("return_id")
    private UUID returnId;

    public ProductUnitReturn() {
    }

    public ProductUnitReturn(UUID id, UUID productUnitId, UUID returnId) {
        this.id = id;
        this.productUnitId = productUnitId;
        this.returnId = returnId;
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

    public UUID getReturnId() {
        return returnId;
    }

    public void setReturnId(UUID returnId) {
        this.returnId = returnId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductUnitReturn that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
