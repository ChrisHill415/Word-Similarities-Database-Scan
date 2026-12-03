import java.io.*;
import java.util.*;

/**
 * @author PUT YOUR NAME HERE
 * @date Spring 2026, Compsci 201
 * 
 * Find related words via cosine similarity
 * of associated word vectors
 */

public class FindSimilarities {
    Map<String,double[]> map;

    public FindSimilarities(){
        map = new TreeMap<>();
    }

    /**
     * Find n words that are the closet/semantically similar to key
     * @param key is the word used for similarity search
     * @param n is number of words returned
     * @return top n WordDouble values (string and cosine similarity) ordered
     * by closeness (closest first in returned list)
     */
    public List<WordDouble> getSimilar(String key, int n) {
        if(!map.containsKey(key)) return new ArrayList<>();
        
        List<WordDouble> results = new ArrayList<>();
        double[] keyVector = map.get(key);
        
        for(String k : map.keySet())
        {
            if(k.equals(key)) continue;
            double x = VectorUtils.cosineSimilarity(keyVector,map.get(k));

            results.add(new WordDouble(k,x));
        }
        results.sort((a,b)-> Double.compare(b.measure, a.measure));
        return results.subList(0,n);
    }
    
    /**
     * Read the fileName which is in csv format, first value on a line
     * is a String, next N values are the vector for this word. Every line
     * in the file will be formatted with a String and then N values, all
     * comma separated.
     * 
     * Store values read in instance variables to make calling
     * getSimilar possible.
     * 
     * @param fileName contains properly formatted data
     * @throws IOException if file cannot be read
     */
    public void read(String fileName) throws IOException {
        
        map = new TreeMap<>();
        Scanner s = new Scanner(new File(fileName));
        while(s.hasNextLine())
        {
            String line = s.nextLine();
            String[] data = line.split(",");
            String word = data[0];
            double[] nums = new double[data.length-1];
            for(int i = 1; i <data.length; i++)
            {
                nums[i-1] = Double.parseDouble(data[i]);
            }
            map.put(word,nums);
        }
    }

    public static void main(String[] args) throws IOException {
        FindSimilarities rpp = new FindSimilarities();
        String fname = "data/w2vemo.csv";
        rpp.read(fname);
        List<WordDouble> list = rpp.getSimilar("worried", 3);
        System.out.println(list);
    }
}
