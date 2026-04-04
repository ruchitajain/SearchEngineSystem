package searchengine;

import java.util.HashSet;
import java.util.Set;

public class TextProcessor {
    public Set<String> tokenize(String content){
        if (content.isBlank()) return new HashSet<>();
        Set<String> result = new HashSet<>();
        String[] parts = content.trim().split("\\s+");
        for (String part : parts){
            if (!part.isBlank()){
                result.add(part.toLowerCase());
            }
        }
        return result;
    }


}
