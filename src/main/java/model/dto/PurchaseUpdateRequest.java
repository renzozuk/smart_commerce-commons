package model.dto;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class PurchaseUpdateRequest {

    private UUID id;
    private LocalDateTime instant;

    public PurchaseUpdateRequest() {
    }

    public PurchaseUpdateRequest(UUID id, LocalDateTime instant) {
        this.id = id;
        this.instant = instant;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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
        if (!(o instanceof PurchaseUpdateRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
