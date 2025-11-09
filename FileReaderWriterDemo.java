import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReaderWriterDemo {
    
    public static void main(String[] args) {
        String filename = "data.txt";
        String[] lines = {
            "Line 1: Java is a powerful programming language",
            "Line 2: FileReader and FileWriter work with characters",
            "Line 3: They are character-based streams",
            "Line 4: Useful for text file manipulation"
        };
        
        writeToFile(filename, lines);
        
        readFromFile(filename);
        
        appendToFile(filename, "Line 5: This line is appended to the file");
        
        readFromFile(filename);
    }
    
    public static void writeToFile(String filename, String[] lines) {
        System.out.println("--- Writing to File using FileWriter ---\n");
        
        try {
            FileWriter fw = new FileWriter(filename);
            
            System.out.println("Writing " + lines.length + " lines to file: " + filename);
            
            for (int i = 0; i < lines.length; i++) {
                fw.write(lines[i]);
                fw.write("\n");
                System.out.println("Written: " + lines[i]);
            }
            
            fw.close();
            System.out.println("FileWriter closed\n");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    
    public static void readFromFile(String filename) {
        System.out.println("--- Reading from File using FileReader ---\n");
        
        try {
            FileReader fr = new FileReader(filename);
            
            System.out.println("Reading from file: " + filename);
            
            int character;
            StringBuilder content = new StringBuilder();
            int charCount = 0;
            
            while ((character = fr.read()) != -1) {
                content.append((char) character);
                charCount++;
            }
            
            System.out.println("Content:");
            System.out.println(content.toString());
            System.out.println("Total characters read: " + charCount);
            
            fr.close();
            System.out.println("FileReader closed\n");
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
    
    public static void appendToFile(String filename, String newLine) {
        System.out.println("--- Appending to File using FileWriter ---\n");
        
        try {
            FileWriter fw = new FileWriter(filename, true);
            
            System.out.println("Appending line: " + newLine);
            fw.write(newLine);
            fw.write("\n");
            
            fw.close();
            System.out.println("Line appended successfully\n");
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
}
