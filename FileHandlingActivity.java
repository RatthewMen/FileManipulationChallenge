import java.io.File;
import java.io.FileWriter;
import java.util.Random;

public class FileHandlingActivity {

    public static void main(String[] args) {
        // Your code here
        
        // a. Create main directory
        String directoryName = "JavaFileSystem";
        File directory = new File(directoryName);
        if (!directory.exists()){
            directory.mkdir();
        }
        
        // b. Create three text files

        String[] txtFiles = {"notes.txt", "data.txt", "log.txt"};
        for (String fileName : txtFiles) {
            File file = new File(directory, fileName);
            try {
                if (!file.exists()){
                    file.createNewFile();
                }
            } catch (Exception e) {
                System.out.println("Error creating: " + file);
            }
        }
        
        
        // c. Write messages to files

        for (String fileName : txtFiles) {

            int length = 1 + (int) (Math.random()*20);
            String str = generateRandomString(length);
            File file = new File(directory, fileName); 
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(str);
            } catch (Exception e){
                System.out.println("Error with writing to: " + fileName);
            }
        }
        
        // d. Read and display file contents
        
        // e. Create backup directory
        
        // f. Copy contents to backup file
        
        // g. List all files in both directories
    }

    private static String generateRandomString(int length) {
        String letters = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = (int) (Math.random() * letters.length());
            sb.append(letters.charAt(index));
        }
        return sb.toString();
    }
}

