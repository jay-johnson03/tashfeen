import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Frequency {
    public static void main(String[] args) {
        String contents = read("FairyTales.txt").toLowerCase().replace("\n", " ");
        StringBuilder filteredContents = new StringBuilder();
        for (int i = 0; i < contents.length() - 1; i++) {
            char c = contents.charAt(i);
            if ('a' <= c && c <= 'z' || c == ' ') {
                filteredContents.append(c);
            }
        }
            String[] words = filteredContents.toString().split(" ");
            HashMap<String, Integer> counts = new HashMap<>();

            for (String word: words) {
                if (word.length() < 6)
                    continue;
                if (counts.containsKey(word)) {
                    counts.put(word, counts.get(word) + 1);
                } else {
                    counts.put(word, 1);
                }
            }

            List<Entry<String, Integer>> list = new ArrayList<>(counts.entrySet());
            list.sort(Entry.comparingByValue(Comparator.reverseOrder()));
            int i = 0;
            for (Entry<String, Integer> entry : list) {
                System.out.printf("%15s:%4d%n", entry.getKey(), entry.getValue());
                if (++i >= 10)
                    break;
            }   
        }

    public static String read(String path) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }
}