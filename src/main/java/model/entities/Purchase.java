package model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.Set;

@Table(name = "purchases")
public class Purchase implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    private String id;

    @Column("consumer_id")
    private String consumerId;

    @MappedCollection(idColumn = "purchase_id", keyColumn = "unit_id")
    @JsonIgnore
    @org.springframework.data.annotation.Transient
    private Set<ProductUnit> units;

    private Instant instant;

    public Purchase() {
    }

    public Purchase(String id, String consumerId, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.instant = instant;
    }

    public Purchase(String id, String consumerId, Set<ProductUnit> units, Instant instant) {
        this.id = id;
        this.consumerId = consumerId;
        this.units = units;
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
