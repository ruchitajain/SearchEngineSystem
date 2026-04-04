package searchengine;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
public class Document {
    int id;
    String content;
    Set<String> tags;
    Set<String> token;

}
