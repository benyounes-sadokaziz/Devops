package org.example.countryservice1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.countryservice1.beans.Country;

public interface CountryRepository extends JpaRepository<Country,Integer> {

}