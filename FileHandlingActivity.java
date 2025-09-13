import java.io.File;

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
        
        // c. Write messages to files
        
        // d. Read and display file contents
        
        // e. Create backup directory
        
        // f. Copy contents to backup file
        
        // g. List all files in both directories
    }
}
