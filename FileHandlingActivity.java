import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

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
        
        for (String fileName : txtFiles) {
            File file = new File(directory, fileName);
            System.out.print(fileName + ": ");
            try (FileReader reader = new FileReader(file)) {
                int ch;
                while ((ch = reader.read()) != -1) { // read character by character
                    System.out.print((char) ch);
                }
            } catch (Exception e) {
                System.out.println("Error with reading: " + fileName);
            }
            System.out.println("");
        }

        // e. Create backup directory

        String subdirectoryName = "Backup";
        File subdirectory = new File(subdirectoryName);
        if (!subdirectory.exists()){
            subdirectory.mkdir();
        }
        
        // f. Copy contents to backup file
        
        // f.1 makes the backup file
        String subdirectoryBackUpFile = "backup";
        File backUpFile = new File(subdirectory, subdirectoryBackUpFile);
        try {
            if (!backUpFile.exists()){
               backUpFile.createNewFile();
            }
        } catch (Exception e) {
            System.out.println("Error creating: " + backUpFile);
        }
        
        // f.2 reads all the files into one string
        StringBuilder sbBackup = new StringBuilder();
        for (String fileName : txtFiles) {
            File file1 = new File(directory, fileName);
            System.out.print(fileName + ": ");
            try (FileReader reader = new FileReader(file1)) {
                int ch;
                while ((ch = reader.read()) != -1) { // read character by character
                    sbBackup.append((char) ch);
                }
            } catch (Exception e) {
                System.out.println("Error with reading: " + fileName);
            }
            sbBackup.append("\n");
        }
        
        //f.3 writes into the backup file with the string
        try (FileWriter writer = new FileWriter(backUpFile)) {
            writer.write(sbBackup.toString());
        } catch (Exception e){
            System.out.println("Error with writing to: " + subdirectoryBackUpFile);
        }

        // g. List all files in both directories
        

        try {
            File[] subdirFiles = subdirectory.listFiles();
            File[] dirFiles = directory.listFiles();

            System.out.println("\nThe JavaFileSystem files are named: ");
            for (int i = 0; i < dirFiles.length; i++) {
                System.out.println(dirFiles[i].getName());
            }

             System.out.println("The Backup files are named: ");
            for (int i = 0; i < subdirFiles.length; i++) {
                System.out.println(subdirFiles[i].getName());
            }

        } catch (Exception e){
            System.out.println("ammongus");
        }
        //File.list();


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

