import org.junit.Test;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUDeQueueTest {

    @Test
    public void test_add() {
        LRUDeQueue lrucache = new LRUDeQueue();
        // pass the size
        lrucache.size = 3;
        // add a a
        LRUDeQueue.Content a = lrucache.add("a","a");
        System.out.println("------"+a.key+"------"+a.value);
        // add b b
        LRUDeQueue.Content b = lrucache.add("b","b");
        System.out.println("------"+b.key+"------"+b.value);
        // add  c c
        LRUDeQueue.Content c = lrucache.add("c","c");
        System.out.println("------"+c.key+"------"+c.value);
        // get a  a
        LRUDeQueue.Content a1 = lrucache.get("a");
        System.out.println("------"+a1.key+"------"+a1.value);
        // add d d
        LRUDeQueue.Content d = lrucache.add("d","d");
        System.out.println("------"+d.key+"------"+d.value);
        // get a a
        LRUDeQueue.Content a2 = lrucache.get("a");
        System.out.println("------"+a2.key+"------"+a2.value);
        // get a a
        LRUDeQueue.Content b2 = lrucache.get("b");
        if(b2 != null){
            System.out.println("------"+a2.key+"------"+a2.value);
        }else{
            System.out.println("---b--- not there");
        }

        // get e eF
        LRUDeQueue.Content e1 = lrucache.get("e");
        if(e1 != null){
            System.out.println("------"+e1.key+"------"+e1.value);
        }else{
            System.out.println("---e--- not there");
        }
        // add e e
        LRUDeQueue.Content e = lrucache.add("e","e");
        System.out.println("------"+e.key+"------"+e.value);
        lrucache.processCache();

        // get e e
        LRUDeQueue.Content e2 = lrucache.get("e");
        if(e2 != null){
            System.out.println("------"+e2.key+"------"+e2.value);
        }else{
            System.out.println("---e2--- not there");
        }
    }

}
