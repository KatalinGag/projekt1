package com.engeto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Plant implements Comparable<Plant>{
    private String name;         // nazev kvetiny
    private String notes;        // poznamky
    private LocalDate planted;   // datum zasazeni
    private LocalDate watering;  // datum posledni zalivky
    private int frequencyOfWatering; // frekvence zalivky ve dnech


    public Plant(String name, String notes, LocalDate planted, LocalDate watering, int frequencyOfWatering) throws PlantException {
        this.name = name;
        this.notes = notes;
        setPlanted(planted);
        setWatering(watering);
        setFrequencyOfWatering(frequencyOfWatering);
    }

    public Plant(String name, int frequencyOfWatering) throws PlantException {
        this(name, "", LocalDate.now(), LocalDate.now(), frequencyOfWatering);
    }

    public Plant(String name) throws PlantException {
        this(name, 7);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getPlanted() {
        return planted;
    }

    public void setPlanted(LocalDate planted) {
        if (planted == null) { throw new NullPointerException("Datum zasazení květiny je prázdné.");
        }
        this.planted = planted;
    }

    public LocalDate getWatering() {
        return watering;
    }

    public void setWatering(LocalDate watering) throws PlantException {
        //zadávání data poslední zálivky —  nesmí být starší než datum zasazení rostliny
        if (watering == null) { throw new NullPointerException("Datum poslední zálivky je prázdné.");
        }
        if (watering.isBefore(planted)) {
            throw new PlantException("(setWatering) Datum poslední zálivky ( " + watering
                    + " ) nesmí být starší než datum zasazení rostliny ( " + planted + " )");
        }
        this.watering = watering;
    }

    public int getFrequencyOfWatering() {
        return frequencyOfWatering;
    }

    public void setFrequencyOfWatering(int frequencyOfWatering) throws PlantException {
        //zadávání frekvence zálivky — chyba pokud je parametrem 0 nebo záporné číslo
        if (frequencyOfWatering <= 0 ) {
            throw new PlantException("(setFrequencyOfWatering) Frekvence zálivky musí být číslo větší než 0." + " ( zadáno: "
                    + frequencyOfWatering + " )");
        }
        this.frequencyOfWatering = frequencyOfWatering;
    }

    public String getWateringInfo () {
        // Vrátí textovou informaci obsahující název květiny, datum poslední zálivky a datum doporučené další zálivky
        // Predpokladam, ze frekvence udává za kolik dni, ne kolikatý den. Napr. 7 znamena za 7 dni, ne kazdý 7. den.
        DateTimeFormatter mujFormatovac = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return "Název rostliny: "+name + " Datum zálivky: " + watering.format(mujFormatovac) + " Datum doporučené další zálivky: "
                + watering.plusDays(frequencyOfWatering+1).format(mujFormatovac);

    }

    public void doWateringNow() {
        this.watering = LocalDate.now();
    }

    @Override
    public int compareTo(Plant second) {
        return this.name.compareTo(second.name);
    }


    @Override
    public String toString() {
        return name + " Pozn.:" + notes +
                " :Zasazena: " + planted +
                " :Poslední zálivka: " + watering +
                " :Frekvence zálivky: " + frequencyOfWatering;
    }



}