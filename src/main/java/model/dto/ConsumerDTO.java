package model.dto;

import model.entities.enums.Gender;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class ConsumerDTO {

    private String id;
    private String name;
    private Date dateOfBirth;
    private Gender gender;
    private String countryCode;
    private List<ViewDTO> views;

    public ConsumerDTO() {
    }

    public ConsumerDTO(String id, String name, Date dateOfBirth, Gender gender, String countryCode) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.countryCode = countryCode;
    }

    public ConsumerDTO(String id, String name, Date dateOfBirth, Gender gender, String countryCode, List<ViewDTO> views) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.countryCode = countryCode;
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

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public List<ViewDTO> getViews() {
        return views;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ConsumerDTO that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
