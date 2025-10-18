package model.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

public class ReturnResponse {

    private String id;
    private Set<ProductUnitDTO> units;
    private String reason;
    private Instant instant;

    public ReturnResponse() {
    }

    public ReturnResponse(String id, String reason, Instant instant) {
        this.id = id;
        this.units = new HashSet<>();
        this.reason = reason;
        this.instant = instant;
    }

    public ReturnResponse(String id, Set<ProductUnitDTO> units, String reason, Instant instant) {
        this.id = id;
        this.units = units;
        this.reason = reason;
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
}
