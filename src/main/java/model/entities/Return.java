package model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Table(name = "returns")
public class Return implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    private String id;

    @Column("consumer_id")
    private String consumerId;

    @MappedCollection(idColumn = "return_id", keyColumn = "unit_id")
    @JsonIgnore
    @org.springframework.data.annotation.Transient
    private Set<ProductUnit> units;

    private String reason;
    private Instant instant;

    public Return() {
    }

    public Return(String id, String consumerId, String reason, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.units = new HashSet<>();
        this.reason = reason;
        this.instant = instant;
    }

    public Return(String id, String consumerId, Set<ProductUnit> units, String reason, Instant instant) {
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

    public Instant getInstant() {
        return instant;
    }

    public void setInstant(Instant instant) {
        this.instant = instant;
    }
}
