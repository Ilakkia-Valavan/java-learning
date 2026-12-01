import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Scanner;

public class WordFrequency 
{
    HashMap<String, Integer> wordFrequency = new HashMap<>();

    void SplitWords(String line) 
    {
        String[] words = line.split(" "); // space is the delimiter

        for (String word : words) 
            {

                if (wordFrequency.containsKey(word))
                {
                    wordFrequency.put(word, wordFrequency.get(word)+1);

                }
                else
                {
                    wordFrequency.put(word,1);

                }
                
                
            }
            
        }

    public static void main(String[] args) {
        //Build a word frequency counter using a HashMap

        //step 1:read line from file
        //step 2: split line into word
        //step 3: each unique word as a key and each repeated word will be value + 1

        WordFrequency wf = new WordFrequency();
        
        //Scanner to get input file to read
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter path of file you want to read: ");
        String filePath = scanner.nextLine();


        //buffered reader to read line by line
        try (BufferedReader br = Files.newBufferedReader(Path.of(filePath))) 
        {
            String line;
            while ((line = br.readLine()) != null) {
                //System.out.println(line);
                wf.SplitWords(line);
                //split line into words

            }
        } catch (IOException e) 
        {
            System.out.println("Error reading file.");
        }
        for (String word : wf.wordFrequency.keySet())
                {
                    System.out.println(word + " : " +
                                    wf.wordFrequency.get(word));
                }

    }

    

    
}



