import com.engeto.Plant;
import com.engeto.PlantException;
import com.engeto.Plants;
import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {

        Plants plants = new Plants();

        // 1. nacteni souboru kvetiny settings.getFileName()
        try {
            plants.loadPlantsFromFile(Settings.getFileName(), Settings.getDelimiter());
        } catch (PlantException e) {
            System.err.println("Chyba načítání souboru: " + e.getMessage());
            return;
        }

        // 2. Zobrazeni informaci o zalivce
        System.out.println("Informace o zálivce");
        for (int i = 0; i < plants.getPlansSize(); i++) {
            System.out.println(plants.getPlantInd(i).getWateringInfo());
        }

        // 3. Pridani nove kvetiny - Kaktus
        try {
            plants.addPlant(new Plant("Kaktus"));
        } catch (PlantException e) {
            System.err.println("Chyba vložení nové květiny: " + e.getMessage());
            return;
        } catch (NullPointerException e) {
            System.err.println("Chyba vložení nové květiny ( null ): " + e.getMessage());
            return;
        }


        // 4. Pridani 10 tulipanu
        String tulipan = "Tulipán na prodej ";
        try {
            for (int i = 1; i <= 10; i++) {
                plants.addPlant(new Plant(tulipan + i, "Tulipan červený", LocalDate.now(),
                        LocalDate.now(), 14));
            }
        } catch (PlantException e) {
            System.err.println("Chyba vložení tulipánů: " + e.getMessage());
            return;
        } catch (NullPointerException e) {
            System.err.println("Chyba vložení tulipánů ( null ): " + e.getMessage());
            return;
        }

        System.out.println("\nKvětiny v seznamu. Soubor "+Settings.getFileName());
        //for (int i = 0; i <  plants.getPlansSize(); i++) {
        //    System.out.println(plants.getPlantInd(i));}
        // tisk pres for nahradim metodou, zda se mi to lepsi
        plants.printPlants();

        // 5. Smazani 3. kvetiny - prodej
        plants.removePlantInd(2);

        // 6. Ulozeni seznamu do noveho souboru settings.getFileNameNew()
        String fileNameNew = Settings.getFileNameNew(Settings.getFileName());
        try {
            plants.unloadPlantsToFile(fileNameNew, Settings.getDelimiter());
        } catch (PlantException e) {
            System.err.println("Chyba vytvoření souboru: " + e.getMessage());
            return;
        }

        // 7. Nacteni noveho souboru settings.getFileNameNew()
        Plants plantsNew = new Plants();
        try {
            plantsNew.loadPlantsFromFile(fileNameNew, Settings.getDelimiter());
        } catch (PlantException e) {
            System.err.println("Chyba načítání souboru: " + e.getMessage());
            return;
        }

        // Kontrola nově vytvořeného seznamu.
        plantsNew.printPlants();


        //8. Serazeni puvodniho sezmanu podle ruznych kriterii.
        plants.sortPlantsNameWatering();
        System.out.println("\nSeřazení podle názvu a data zálivky");
        plants.printPlants();

        plants.sortPlantsFrequencyWatering();
        System.out.println("\nSeřazení podle frekvence reverse a data zálivky.");
        plants.printPlants();

    }


    public static void test() {
        // vlastni testovani funkcnosti
        //testuji vytvoreni objektu kvetiny a chyb. hlasky
        LocalDate dayNull = null;

        try {
            Plant kytka = new Plant("Orchidej", "Je bílá", dayNull,  //LocalDate.of(2025, 1, 1),
                    LocalDate.of(2025, 1, 1), 5);

            System.out.println("Nově vytvořená kytka");
            System.out.println(kytka.getName());
        } catch (NullPointerException e) {
            System.err.println("Volání metody na null objektu: " + e.getLocalizedMessage());
            return;
        } catch (PlantException e) {
            System.err.println("Chybná hodnota: " + e.getMessage());
            return;
        }

        //nacteni souboru, parsovani a ulozeni do seznamu
        String filename = "out/kvetiny-spatne-datum.txt"; // "out/kvetiny-spatne-frekvence.txt"

        Plants plants = new Plants();
        try {
            plants.loadPlantsFromFile(filename, Settings.getDelimiter());
        } catch (PlantException e) {
            System.err.println("Chyba souboru: " + e.getMessage());
            return;
        }
        //prohlizeni, co se naimportovalo ze souboru
        System.out.println("Data načtená ze souboru" + filename);
        for (int i = 0; i <  plants.getPlansSize(); i++) {
            System.out.println(plants.getPlantInd(i));
        }

        // vyliti seznamu do souboru settings.getFileNameNew
        String fileNameNew = Settings.getFileNameNew(filename);

        try {
            plants.unloadPlantsToFile(fileNameNew, Settings.getDelimiter());
        } catch (PlantException e) {
            System.err.println("Chyba vytvoření souboru: " + e.getMessage());
            return;
        }

        // prohlidnu seznam kvetin
        System.out.println(plants);
    }
}