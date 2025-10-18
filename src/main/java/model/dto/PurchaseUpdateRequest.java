package model.dto;

import java.time.Instant;
import java.util.Objects;

public class PurchaseUpdateRequest {

    private String id;
    private Instant instant;

    public PurchaseUpdateRequest() {
    }

    public PurchaseUpdateRequest(String id, Instant instant) {
        this.id = id;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        if (!(o instanceof PurchaseUpdateRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
