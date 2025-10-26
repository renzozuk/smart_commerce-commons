package model.dto;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class ReturnPostRequest {

    private UUID id;
    private UUID consumerId;
    private Set<UUID> unitsIds = new HashSet<>();
    private String reason;
    private LocalDateTime instant;

    public ReturnPostRequest() {
    }

    public ReturnPostRequest(UUID id, UUID consumerId, Set<UUID> unitsIds, String reason, LocalDateTime instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.unitsIds = unitsIds;
        this.reason = reason;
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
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
        if (!(o instanceof ReturnPostRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
