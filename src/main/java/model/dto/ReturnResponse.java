package model.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

public class ReturnResponse {

    private String id;
    private String consumerId;
    private Set<ProductUnitDTO> units;
    private String reason;
    private Instant instant;

    public ReturnResponse() {
    }

    public ReturnResponse(String id, String consumerId, String reason, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.units = new HashSet<>();
        this.reason = reason;
        this.instant = instant;
    }

    public ReturnResponse(String id, String consumerId, Set<ProductUnitDTO> units, String reason, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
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
