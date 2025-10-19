package model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "purchases")
public class Purchase implements Serializable {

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
    @JoinTable(name = "purchases_units",
        joinColumns = @JoinColumn(name = "purchase_id"),
        inverseJoinColumns = @JoinColumn(name = "unit_id")
    )
    private Set<ProductUnit> units;

    private Instant instant;

    public Purchase() {
    }

    public Purchase(String id, Consumer consumer, Instant instant) {
        this.id = id;
        this.consumer = consumer;
        this.instant = instant;
    }

    public Purchase(String id, Consumer consumer, Set<ProductUnit> units, Instant instant) {
        this.id = id;
        this.consumer = consumer;
        this.units = units;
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

    public Instant getInstant() {
        return instant;
    }

    public void setInstant(Instant instant) {
        this.instant = instant;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Purchase purchase)) return false;
        return Objects.equals(id, purchase.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
