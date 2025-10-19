package model.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class PurchaseResponse {

    private String id;
    private String consumerId;
    private Set<ProductUnitDTO> units;
    private Instant instant;

    public PurchaseResponse() {
    }

    public PurchaseResponse(String id, String consumerId, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.units = new HashSet<>();
        this.instant = instant;
    }

    public PurchaseResponse(String id, String consumerId, Set<ProductUnitDTO> units, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.units = units;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(String consumerId) {
        this.consumerId = consumerId;
    }

    public Set<ProductUnitDTO> getUnits() {
        return units;
    }

    public void setUnits(Set<ProductUnitDTO> units) {
        this.units = units;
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
        if (!(o instanceof PurchaseResponse that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
