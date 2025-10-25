package model.dto;

import model.entities.Consumer;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class PurchaseResponse {

    private UUID id;
    private Consumer consumer;
    private Set<ProductUnitDTO> units = new HashSet<>();
    private LocalDateTime instant;

    public PurchaseResponse() {
    }

    public PurchaseResponse(UUID id, Consumer consumer, Set<ProductUnitDTO> units, LocalDateTime instant) {
        this.id = id;
        this.consumer = consumer;
        this.units = units;
        this.instant = instant;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Consumer getConsumer() {
        return consumer;
    }

    public void setConsumer(Consumer consumer) {
        this.consumer = consumer;
    }

    public Set<ProductUnitDTO> getUnits() {
        return units;
    }

    public void setUnits(Set<ProductUnitDTO> units) {
        this.units = units;
    }

    public LocalDateTime getInstant() {
        return instant;
    }

    public void setInstant(LocalDateTime instant) {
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
