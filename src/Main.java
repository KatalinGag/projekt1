import com.engeto.Plant;
import com.engeto.PlantException;
import com.engeto.Plants;
import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {

        Plants plantsOld = new Plants();

        // 1. nacteni souboru kvetiny settings.getFileName()
        try {
            plantsOld.loadPlantsFromFile(Settings.getFileName(), Settings.getDelimiter());
        } catch (PlantException e) {
            System.err.println("Chyba načítání souboru: " + e.getMessage());
            return;
        }

        System.out.println("Květiny v načteném seznamu. Soubor "+Settings.getFileName());
        //for (int i = 0; i <  plantsCopy.getPlansSize(); i++) {
        //    System.out.println(plantsCopy.getPlantInd(i));}
        // tisk pres for nahradim metodou, zda se mi to lepsi
        plantsOld.printPlants();


        // 2. Zobrazeni informaci o zalivce
        System.out.println("\nInformace o zálivce");
        for (int i = 0; i < plantsOld.getPlansSize(); i++) {
            System.out.println(plantsOld.getPlantInd(i).getWateringInfo());
        }

        // Vytvoření kopie pro práci dál
        Plants plants = plantsOld.getCopyPlants();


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


        // 5. Smazani 3. kvetiny
        plants.removePlantInd(2);

        System.out.println("\nObsah pracovního seznamu květin po úpravách. Soubor "+Settings.getFileName());
        plants.printPlants();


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
        System.out.println("\nObsah znovu načteného přeuloženého seznamu. Soubor "+fileNameNew);
        plantsNew.printPlants();


        //8. Serazeni pracovniho sezmanu podle ruznych kriterii.
        plants.sortPlantsNameWatering();
        System.out.println("\nSeřazení podle názvu a data zálivky");
        plants.printPlants();

        plants.sortPlantsFrequencyWatering();
        System.out.println("\nSeřazení podle frekvence reverse a data zálivky.");
        plants.printPlants();

    }

    public static void test() {
        // slouzi jen pro vlastni testovani funkcnosti, testuji vytvoreni objektu kvetiny a chyb. hlasky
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