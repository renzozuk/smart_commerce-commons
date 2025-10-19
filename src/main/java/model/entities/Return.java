package model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "returns")
public class Return implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "consumer_id", referencedColumnName = "id")
    private Consumer consumer;

    @ManyToMany
    @JsonIgnore
    @JoinTable(name = "returns_units",
            joinColumns = @JoinColumn(name = "return_id"),
            inverseJoinColumns = @JoinColumn(name = "unit_id")
    )
    private Set<ProductUnit> units;

    private String reason;
    private Instant instant;

    public Return() {
    }

    public Return(String id, Consumer consumer, String reason, Instant instant) {
        this.id = id;
        this.consumer = consumer;
        this.units = new HashSet<>();
        this.reason = reason;
        this.instant = instant;
    }

    public Return(String id, Consumer consumer, Set<ProductUnit> units, String reason, Instant instant) {
        this.id = id;
        this.consumer = consumer;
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

    public Consumer getConsumer() {
        return consumer;
    }

    public void setConsumer(Consumer consumer) {
        this.consumer = consumer;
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
