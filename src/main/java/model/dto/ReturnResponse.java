package model.dto;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class ReturnResponse {

    private UUID id;
    private ConsumerDTO consumer;
    private Set<ProductUnitResponse> units = new HashSet<>();
    private String reason;
    private LocalDateTime instant;

    public ReturnResponse() {
    }

    public ReturnResponse(UUID id, ConsumerDTO consumer, Set<ProductUnitResponse> units, String reason, LocalDateTime instant) {
        this.id = id;
        this.consumer = consumer;
        this.units = units;
        this.reason = reason;
        this.instant = instant;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public ConsumerDTO getConsumer() {
        return consumer;
    }

    public void setConsumer(ConsumerDTO consumer) {
        this.consumer = consumer;
    }

    public Set<ProductUnitResponse> getUnits() {
        return units;
    }

    public void setUnits(Set<ProductUnitResponse> units) {
        this.units = units;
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
        if (!(o instanceof ReturnResponse that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
