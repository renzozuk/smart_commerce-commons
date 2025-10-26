package model.dto;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class PurchasePostRequest {

    private UUID id;
    private UUID consumerId;
    private Set<UUID> unitsIds = new HashSet<>();
    private LocalDateTime instant;

    public PurchasePostRequest() {
    }

    public PurchasePostRequest(UUID id, UUID consumerId, Set<UUID> unitsIds, LocalDateTime instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.unitsIds = unitsIds;
        this.instant = instant;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(UUID consumerId) {
        this.consumerId = consumerId;
    }

    public Set<UUID> getUnitsIds() {
        return unitsIds;
    }

    public void setUnitsIds(Set<UUID> unitsIds) {
        this.unitsIds = unitsIds;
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
        if (!(o instanceof PurchasePostRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
