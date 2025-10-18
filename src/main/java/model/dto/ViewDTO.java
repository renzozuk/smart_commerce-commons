package model.dto;

import java.time.Instant;
import java.util.Objects;

public class ViewDTO {

    private String id;
    private Instant instant;

    public ViewDTO() {
    }

    public ViewDTO(String id, Instant instant) {
        this.id = id;
        this.instant = instant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
        if (!(o instanceof ViewDTO viewDTO)) return false;
        return Objects.equals(id, viewDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
