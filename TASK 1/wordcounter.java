import java.util.*;

public class wordcounter
{

    private static final int TOP_FREQUENT_WORDS=3;

    public static void main(String[] args) 
    {
        try (Scanner scanner = new Scanner(System.in)) 
        {
            System.out.println("Enter a paragraph:");
            String input=scanner.nextLine();

            if (input==null||input.trim().isEmpty()) 
            {
                System.out.println("No input provided.");
                return;
            }

            String paragraph=input.toLowerCase();
            String[] words=processParagraph(paragraph);
            Map<String, Integer>wordCount=countWords(words);

            displayAlphabetical(wordCount);
            displayTopFrequent(wordCount, TOP_FREQUENT_WORDS);

        } 
        catch (Exception e) 
        {
            System.err.println("An error occurred: "+e.getMessage());
        }
    }

     // Processes the paragraph by removing punctuation and splitting into words.
     
    private static String[] processParagraph(String paragraph) 
    {
        paragraph = paragraph.replaceAll("[^a-zA-Z ]", " ");
        return paragraph.split("\\s+");
    }

    private static Map<String, Integer> countWords(String[] words) //counting frequency of each word
    {
        Map<String, Integer> wordCount = new HashMap<>();
        for(String word : words) 
        {
            if (!word.isEmpty()) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }
        return wordCount;
    }


    private static void displayAlphabetical(Map<String, Integer> wordCount) 
    {
        TreeMap<String, Integer>sortedMap=new TreeMap<>(wordCount);

        System.out.println("\nWord Frequency (Alphabetical):");

        for(Map.Entry<String,Integer>entry:sortedMap.entrySet()) 
        {
            System.out.println(entry.getKey()+" : " + entry.getValue());
        }
    }


    private static void displayTopFrequent(Map<String, Integer> wordCount, int topN) 
    {
        List<Map.Entry<String, Integer>>list=new ArrayList<>(wordCount.entrySet());
        list.sort((a, b)->b.getValue().compareTo(a.getValue()));
        System.out.println("\nTop " + topN + " Most Frequent Words:");

        for(int i=0;i<Math.min(topN, list.size());i++) 
        {
            Map.Entry<String, Integer> entry = list.get(i);
            System.out.println((i + 1) + ". " +entry.getKey()+" : " +entry.getValue());
        }
    }
}
