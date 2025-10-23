import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileAnalyzer {
    public static int countCharacters(String fileName) {
        int count = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line=br.readLine()) != null) {
                count=count+line.length()+1;
            }
        }catch (FileNotFoundException e){
            System.out.println("File Not Found"+e.getMessage());
        }catch (IOException e){
            System.out.println("IO Error"+e.getMessage());
        }
        return count;
    }
}
