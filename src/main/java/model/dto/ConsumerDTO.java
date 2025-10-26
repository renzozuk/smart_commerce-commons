package model.dto;

import model.entities.enums.Gender;

import java.time.LocalDate;
import java.util.*;

public class ConsumerDTO {

    private UUID id;
    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String countryCode;

    private Set<PurchaseResponse> purchases;
    private Set<ReturnResponse> returns;
    private Set<ViewResponse> views;

    public ConsumerDTO() {
    }

    public ConsumerDTO(UUID id, String name, LocalDate dateOfBirth, Gender gender, String countryCode) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.countryCode = countryCode;
        this.purchases = new HashSet<>();
        this.returns = new HashSet<>();
        this.views = new HashSet<>();
    }

    public ConsumerDTO(UUID id, String name, LocalDate dateOfBirth, Gender gender, String countryCode, Set<PurchaseResponse> purchases, Set<ReturnResponse> returns, Set<ViewResponse> views) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.countryCode = countryCode;
        this.purchases = purchases;
        this.returns = returns;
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

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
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

    public Set<PurchaseResponse> getPurchases() {
        return purchases;
    }

    public void setPurchases(Set<PurchaseResponse> purchases) {
        this.purchases = purchases;
    }

    public Set<ReturnResponse> getReturns() {
        return returns;
    }

    public void setReturns(Set<ReturnResponse> returns) {
        this.returns = returns;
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
        if (!(o instanceof ConsumerDTO that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
