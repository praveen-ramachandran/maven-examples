import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUDeQueue {
    public static void main(String args[]){
        LRUDeQueue lrucache = new LRUDeQueue();
        // pass the size
        lrucache.size = 3;

    }

    public Map<String,Content> cache = new HashMap<>();
    public Deque<Content> deque = new LinkedList<Content>();
    public int size = 0;

    public class Content{
        public String key;
        public String value;

        public Content(String key,String value){
            this.key=key;
            this.value=value;
        }
    }

    public void processCache(){

    }

    public Content add(String key,String value){
        Content content = new Content(key,value);
        if(deque.size() < size){
            deque.addFirst(content);
        }else{
            Content contentRemove = deque.removeLast();
            cache.remove(contentRemove.key);
            deque.addFirst(content);
        }
        cache.put(key,content);
        return content;
    }

    public Content get(String key){
        Content content = cache.get(key);
        deque.remove(content);
        deque.addFirst(content);
        return content;
    }
}
