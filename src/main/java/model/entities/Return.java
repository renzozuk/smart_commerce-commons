package model.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Table(name = "returns")
public class Return implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    private UUID id;

    @Transient
    private Consumer consumer;

    @Column("consumer_id")
    private UUID consumerId;

    @Transient
    private Set<ProductUnit> units = new HashSet<>();

    @Column
    private String reason;

    @Column
    private LocalDateTime instant;

    public Return() {
    }

    public Return(UUID id, Consumer consumer, UUID consumerId, Set<ProductUnit> units, String reason, LocalDateTime instant) {
        this.id = id;
        this.consumer = consumer;
        this.consumerId = consumerId;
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

    public Consumer getConsumer() {
        return consumer;
    }

    public void setConsumer(Consumer consumer) {
        this.consumer = consumer;
    }

    public UUID getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(UUID consumerId) {
        this.consumerId = consumerId;
    }

    public Set<ProductUnit> getUnits() {
        return units;
    }

    public void setUnits(Set<ProductUnit> units) {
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
}
