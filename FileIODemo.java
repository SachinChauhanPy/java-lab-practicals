import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileIODemo {
    
    public static void main(String[] args) {
        String filename = "testfile.txt";
        String content = "Hello World! This is a test file for FileInputStream and FileOutputStream demonstration.";
        
        writeToFile(filename, content);
        
        readFromFile(filename);
        
        copyFile("testfile.txt", "testfile_copy.txt");
    }
    
    public static void writeToFile(String filename, String content) {
        System.out.println("--- Writing to File ---\n");
        
        try {
            FileOutputStream fos = new FileOutputStream(filename);
            
            byte[] bytes = content.getBytes();
            System.out.println("Content: " + content);
            System.out.println("Length: " + bytes.length + " bytes");
            
            fos.write(bytes);
            System.out.println("Written to file: " + filename);
            
            fos.close();
            System.out.println("FileOutputStream closed\n");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    
    public static void readFromFile(String filename) {
        System.out.println("--- Reading from File ---\n");
        
        try {
            FileInputStream fis = new FileInputStream(filename);
            
            System.out.println("Reading from file: " + filename);
            
            int data;
            StringBuilder content = new StringBuilder();
            int byteCount = 0;
            
            while ((data = fis.read()) != -1) {
                content.append((char) data);
                byteCount++;
            }
            
            System.out.println("Content: " + content.toString());
            System.out.println("Total bytes read: " + byteCount);
            
            fis.close();
            System.out.println("FileInputStream closed\n");
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
    
    public static void copyFile(String sourceFile, String destinationFile) {
        System.out.println("--- Copying File ---\n");
        
        try {
            FileInputStream fis = new FileInputStream(sourceFile);
            FileOutputStream fos = new FileOutputStream(destinationFile);
            
            System.out.println("Source file: " + sourceFile);
            System.out.println("Destination file: " + destinationFile);
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            int totalBytes = 0;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
            
            System.out.println("Total bytes copied: " + totalBytes);
            System.out.println("File copied successfully");
            
            fis.close();
            fos.close();
            System.out.println("Streams closed");
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }
}
