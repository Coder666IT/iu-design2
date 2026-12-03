package com.example.likeherotozero.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "emission_records")
public class EmissionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Der Ländername darf nicht leer sein.")
    @Column(nullable = false)
    private String countryName;

    @Min(value = 1900, message = "Das Jahr muss mindestens 1900 sein.")
    @Max(value = 2100, message = "Das Jahr darf höchstens 2100 sein.")
    @Column(name = "emission_year", nullable = false)
    private int year;

    @PositiveOrZero(message = "Der CO2-Ausstoß darf nicht negativ sein.")
    @Column(nullable = false)
    private double co2Kt;

    public EmissionRecord() {}

    public EmissionRecord(String countryName, int year, double co2Kt) {
        this.countryName = countryName;
        this.year = year;
        this.co2Kt = co2Kt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getCo2Kt() {
        return co2Kt;
    }

    public void setCo2Kt(double co2Kt) {
        this.co2Kt = co2Kt;
    }
}