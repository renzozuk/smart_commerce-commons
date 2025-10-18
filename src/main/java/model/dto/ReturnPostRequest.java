package model.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ReturnPostRequest {

    private String id;
    private Set<String> unitsIds;
    private String reason;
    private Instant instant;

    public ReturnPostRequest() {
    }

    public ReturnPostRequest(String id, String reason, Instant instant) {
        this.id = id;
        this.unitsIds = new HashSet<>();
        this.reason = reason;
        this.instant = instant;
    }

    public ReturnPostRequest(String id, Set<String> unitsIds, String reason, Instant instant) {
        this.id = id;
        this.unitsIds = unitsIds;
        this.reason = reason;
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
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
        if (!(o instanceof ReturnPostRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
