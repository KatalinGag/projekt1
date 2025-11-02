package com.engeto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


public class Plants {
    private List<Plant> plants = new ArrayList<>();

    public List<Plant> getPlants() {
        // získání kopie seznamu květin
        return new ArrayList<>(plants);
    }

    public Plants getCopyPlants() {
        // získání kopie seznamu květin jako Plants
        Plants plantsCopy = new Plants();
        plantsCopy.addPlants(plants);
        return plantsCopy;
    }

    public void addPlants(List <Plant> plants) {
        // pridani seznamu kvetin
        this.plants.addAll(plants);
    }

    public void addPlant(Plant plant) {
        // přidání nové květiny do seznammu
        this.plants.add(plant);
    }

    public Plant getPlantInd(int ind) {
        // získání květiny na zadaném indexu
        return plants.get(ind);
    }

    public int getPlansSize() {
        return plants.size();
    }


    public void removePlantInd(int ind) {
        //odebrání květiny ze seznamu podle indexu
        plants.remove(ind);
    }

    public void removePlant(Plant plant) {
        // odebrani kvetiny ze seznamu podle kvetiny
        plants.remove(plant);
    }

    public void printPlants(){
        // tisk seznamu, pouzivam pro kontrolni tisky
        plants.forEach(System.out ::println);
    };

    public void sortPlantsNameWatering() {
        // Serazeni seznamu kvetin podle nazvu a data zalivky
        plants.sort(Comparator.comparing(Plant::getName).thenComparing(Comparator.comparing(Plant::getWatering)));
    }

    public void sortPlantsFrequencyWatering() {
        // Serazeni seznamu kvetin podle frekvece zalivani reveryne a data posledni zalivky
        plants.sort(Comparator.comparing(Plant::getFrequencyOfWatering).reversed().thenComparing(Comparator.comparing(Plant::getWatering)));
    }

    public void loadPlantsFromFile(String fileName, String delimiter) throws PlantException {
        int lineNumber = 0;
        try (Scanner scanner = new Scanner(new BufferedReader(new FileReader(fileName)))) {
            while (scanner.hasNextLine()) {
                lineNumber++;
                String record = scanner.nextLine();
                String[] arrayOfAttributes = record.split(delimiter);
                Plant plant = parsePlant(arrayOfAttributes, lineNumber);
                addPlant(plant);
            }

        } catch (IOException e) {
            throw new PlantException("(loadPlantsFromFile) Chyba čtení souboru: " + e.getLocalizedMessage());
        }
    }

    private static Plant parsePlant(String[] arrayOfAttributes, int lineNumber) throws PlantException {
        if (arrayOfAttributes == null) {
            throw new PlantException("(parsePlant) Prázdné pole položek zpracovávaného souboru, pořadí řádku " + lineNumber + ".");
        }

        if (arrayOfAttributes.length != 5) {
            throw new PlantException("(parsePlant) Chybný počet položek zpracovávaného souboru, pořadí řádku " + lineNumber + ".");
        }

        String name = arrayOfAttributes[0];
        String notes = arrayOfAttributes[1];

        try {
            int frequencyOfWatering = Integer.parseInt(arrayOfAttributes[2]);
            LocalDate watering = LocalDate.parse(arrayOfAttributes[3]);
            LocalDate planted = LocalDate.parse(arrayOfAttributes[4]);
            Plant plant = new Plant(name, notes, planted, watering, frequencyOfWatering);
            return plant;

        } catch (DateTimeException e) {
            throw new PlantException("(parsePlant) Chybná položka datumu, pořadí řádku " + lineNumber + ". "
                    +e.getLocalizedMessage());
        } catch (NumberFormatException e) {
            throw new PlantException("(parsePlant) Chybná položka frekvence, pořadí řádku " + lineNumber + ". "
                    +e.getLocalizedMessage());
        } catch (PlantException e) {
            throw new PlantException("(parsePlant) Nevytvořil se objekt, pořadí řádku " + lineNumber + ". "
                    + e.getLocalizedMessage());
        } catch (NullPointerException e){
            throw new PlantException("(parsePlant) Nevytvořil se objekt, nepovolená null hodnota, pořadí řádku " + lineNumber + ". "
                    + e.getLocalizedMessage());
        }
    }

    public void unloadPlantsToFile(String filename, String delimiter) throws PlantException {
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (Plant plant : plants) {
                writer.println(
                        plant.getName() + delimiter
                                + plant.getNotes() + delimiter
                                + plant.getFrequencyOfWatering() + delimiter
                                + plant.getWatering() + delimiter
                                + plant.getPlanted());
            }
        } catch (IOException e) {
            throw new PlantException("(unloadPlantsToFile) Chyba při zápisu do souboru " + filename + "`: " + e.getMessage());
        }
    }
}

