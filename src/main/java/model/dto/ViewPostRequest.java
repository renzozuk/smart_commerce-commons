package model.dto;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class ViewPostRequest {

    private UUID uuid;
    private UUID productId;
    private UUID consumerId;
    private LocalDateTime instant;

    public ViewPostRequest() {
    }

    public ViewPostRequest(UUID uuid, UUID productId, UUID consumerId, LocalDateTime instant) {
        this.uuid = uuid;
        this.productId = productId;
        this.consumerId = consumerId;
        this.instant = instant;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public UUID getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(UUID consumerId) {
        this.consumerId = consumerId;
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
        if (!(o instanceof ViewPostRequest that)) return false;
        return Objects.equals(uuid, that.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(uuid);
    }
}
