package org.example.countryservice1.beans;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Table(name="country")
public class Country {

    @Id
    @Column(name = "id")
    private int idCountry;

    @Column(name = "name_country")
    private String name;

    @Column(name = "capital_name")
    private String capital;

    // ✅ Getters
    public int getIdCountry() {
        return idCountry;
    }

    public String getName() {
        return name;
    }

    public String getCapital() {
        return capital;
    }

    // ✅ Setters
    public void setIdCountry(int idCountry) {
        this.idCountry = idCountry;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }


}