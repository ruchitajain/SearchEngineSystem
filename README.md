# SearchEngineSystem
-Functional Requiment
--addDocument(docId,content,tags)
--removeDoc(docId)
--search(queryWords,requiredTags)
---return doc with all the query words
---also return doc with the tags

-Core Idea:
Use inverted index
-- for each wordstore set of doc id containing that word
-- for each tag store set of doc id containing that tag
