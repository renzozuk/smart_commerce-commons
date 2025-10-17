package model.dto;

import model.entities.ProductUnit;
import model.entities.View;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;

public class ProductDTO {

    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private Set<ProductUnit> units;
    private Set<View> views;

    public ProductDTO() {
    }

    public ProductDTO(String id, String name, String description, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public ProductDTO(String id, String name, String description, BigDecimal price, Set<ProductUnit> units, Set<View> views) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.units = units;
        this.views = views;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public Set<ProductUnit> getUnits() {
        return units;
    }

    public Set<View> getViews() {
        return views;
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
