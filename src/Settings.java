
public class Settings {
    private static final String FILE_NAME =  "out/kvetiny.txt";
    private static final String DELIMITER = "\t";
    private static final int FREQUENCY = 14;


    public static String getFileName(){
        return FILE_NAME;
    }

    public static String getDelimiter(){
        return DELIMITER;
    }

    public static int getFrequency (){
        return FREQUENCY;
    }

    public static String getFileNameNew(String fileName) {
        String fileNameNew;
        if (fileName == null) {
            fileNameNew = "out/pokus.txt";
        } else {
            int index = FILE_NAME.indexOf(".txt");
            fileNameNew = FILE_NAME.substring(0, index) + "_new.txt";
        }
        return fileNameNew;
    }

}