package model.entities;

import jakarta.persistence.*;
import model.entities.enums.Gender;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "consumers")
public class Consumer implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private Date dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(length = 2)
    private String countryCode;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Purchase> purchases;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Return> returns;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<View> views;

    public Consumer() {
    }

    public Consumer(String id, String name, Date dateOfBirth, Gender gender, String countryCode) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.countryCode = countryCode;
        this.purchases = new ArrayList<>();
        this.returns = new ArrayList<>();
        this.views = new ArrayList<>();
    }

    public Consumer(String id, String name, Date dateOfBirth, Gender gender, String countryCode, List<Purchase> purchases, List<Return> returns, List<View> views) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.countryCode = countryCode;
        this.purchases = purchases;
        this.returns = returns;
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

    public List<Purchase> getPurchases() {
        return purchases;
    }

    public List<Return> getReturns() {
        return returns;
    }

    public List<View> getViews() {
        return views;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Consumer consumer)) return false;
        return Objects.equals(id, consumer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
