package model.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class PurchasePostRequest {

    private String id;
    private Set<String> unitsIds;
    private Instant instant;

    public PurchasePostRequest() {
    }

    public PurchasePostRequest(String id, Instant instant) {
        this.id = id;
        this.unitsIds = new HashSet<>();
        this.instant = instant;
    }

    public PurchasePostRequest(String id, Set<String> unitsIds, Instant instant) {
        this.id = id;
        this.unitsIds = unitsIds;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getUnitsIds() {
        return unitsIds;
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
        if (!(o instanceof PurchasePostRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
