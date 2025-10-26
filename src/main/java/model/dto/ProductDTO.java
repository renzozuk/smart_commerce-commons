package model.dto;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class ProductDTO {

    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private Set<ProductUnitResponse> units;
    private Set<ViewResponse> views;

    public ProductDTO() {
    }

    public ProductDTO(UUID id, String name, String description, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.units = new HashSet<>();
        this.views = new HashSet<>();
    }

    public ProductDTO(UUID id, String name, String description, BigDecimal price, Set<ProductUnitResponse> units, Set<ViewResponse> views) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.units = units;
        this.views = views;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Set<ProductUnitResponse> getUnits() {
        return units;
    }

    public void setUnits(Set<ProductUnitResponse> units) {
        this.units = units;
    }

    public Set<ViewResponse> getViews() {
        return views;
    }

    public void setViews(Set<ViewResponse> views) {
        this.views = views;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductDTO that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
