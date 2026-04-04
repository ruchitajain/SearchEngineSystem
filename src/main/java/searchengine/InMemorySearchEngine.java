package searchengine;

import javax.print.Doc;
import java.util.*;

public class InMemorySearchEngine {
    private final Map<Integer,Document> docs =new HashMap<>();
    private final Map<String,Set<Integer>> wordToDoc = new HashMap<>();
    private final Map<String,Set<Integer>> tagToDoc = new HashMap<>();
    TextProcessor textProcessor = new TextProcessor();

    public void addDoc(int docId, String content, Set<String> tags){
        if (docs.containsKey(docId)){
            removeDoc(docId);
        }
        Set<String> tokens = textProcessor.tokenize(content);
        Set<String > normaliseTags = new HashSet<>();
        for (String tag : tags){
            normaliseTags.add(tag.toLowerCase());
        }
        Document document = new Document(docId,content,normaliseTags,tokens);
        docs.put(docId,document);
        for (String token : tokens){
            wordToDoc.computeIfAbsent(token,k->new HashSet<>()).add(docId);
        }
        for (String tag : normaliseTags){
            tagToDoc.computeIfAbsent(tag,k->new HashSet<>()).add(docId);
        }

    }

    public void removeDoc(int docId){
        if (!docs.containsKey(docId)){
            return;
        }
        Document document = docs.get(docId);
        for (String token: document.getToken()){
            Set<Integer> docSet = wordToDoc.get(token);
            docSet.remove(docId);
            if (docSet.isEmpty()){
                wordToDoc.remove(token);
            }
        }

        for (String token: document.getTags()){
            Set<Integer> docSet = tagToDoc.get(token);
            docSet.remove(docId);
            if (docSet.isEmpty()){
                tagToDoc.remove(token);
            }
        }
        docs.remove(docId);
    }

    public List<Integer> search(Set<String> queryWords, Set<String> reqTags){
        List<Set<Integer>> result = new ArrayList<>();

        for (String word: queryWords){
            Set<Integer> docIds = wordToDoc.get(word.toLowerCase());
            if (!docIds.isEmpty()){
                result.add(docIds);
            }
        }
        for (String tag: reqTags){
            Set<Integer> docIds = tagToDoc.get(tag.toLowerCase());
            if (!docIds.isEmpty()){
                result.add(docIds);
            }
        }

        result.sort(Comparator.comparingInt(Set::size));

        Set<Integer> res = new HashSet<>();
        for (Set<Integer> docSet : result){
            res.retainAll(docSet);
        }

        return new ArrayList<>(res);
    }
    public List<Document> searchDocuments(Set<String> queryWords, Set<String> requiredTags) {
        List<Integer> docIds = search(queryWords, requiredTags);
        List<Document> result = new ArrayList<>();
        for (Integer docId : docIds) {
            result.add(docs.get(docId));
        }
        return result;
    }
}
