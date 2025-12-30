import java.util.*;            // Imports all classes from java.util package (Map, Set, Iterator, etc.)
import java.util.concurrent.*; // Imports classes from java.util.concurrent (not actually used in this program)


// A custom thread class named Example that extends Thread
class Example extends Thread {

    private Map<String, Integer> siMap; // A Map reference that this thread will modify (raw Map type)

    // Constructor: accepts a Map and assigns it to siMap
    public Example(Map<String, Integer>  m) {
        this.siMap = m;
    }

    // This method runs when the thread starts
    public void run() {
        // Thread inserts a new entry into the shared Map
        siMap.put("Egg", 4);
    }
}


public class qn8 {

    public static void main(String[] args) throws InterruptedException {

        // Create a LinkedHashMap storing String keys and Integer values
        Map<String, Integer> siMap = new LinkedHashMap<String, Integer>();     //LinkedHashMap always prints entries in the same order they were inserted.

        // Arrays of initial keys and values
        String[] str = {"Apple", "Banana", "Carrot"};
        Integer[] arr = {1, 2, 3};

        // Loop to insert the three key-value pairs into the map
        for (int i = 0; i < str.length; i++) {
            siMap.put(str[i], arr[i]);
        }

        // Create a new thread 't' and pass the map to it
        Example t = new Example(siMap);

        // Start the thread — this calls the run() method in a separate path of execution
        t.start();

        // Wait for the thread to finish before continuing
        t.join();

        // Get all the entries (key-value pairs) of the map as a Set
        Set s = siMap.entrySet();

        // System.out.println(s);      //[Apple=1, Banana=2, Carrot=3, Egg=4]

        // Get an Iterator to loop through each entry in the Set
        Iterator itr = s.iterator();

        // Iterate through the map and print each key-value pair
        while (itr.hasNext()) {
            Map.Entry m = (Map.Entry) itr.next();
            System.out.println(m.getKey() + " => " + m.getValue());
        }
    }
}
