package model.dto;

import java.time.Instant;
import java.util.Objects;
import java.util.Set;

public class PurchaseDTO {

    private String id;
    private Set<ProductUnitDTO> units;
    private Instant instant;

    public PurchaseDTO() {
    }

    public PurchaseDTO(String id, Instant instant) {
        this.id = id;
        this.instant = instant;
    }

    public PurchaseDTO(String id, Set<ProductUnitDTO> units, Instant instant) {
        this.id = id;
        this.units = units;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<ProductUnitDTO> getUnits() {
        return units;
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
        if (!(o instanceof PurchaseDTO that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
