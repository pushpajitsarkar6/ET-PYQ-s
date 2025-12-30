import java.util.*;

public class qn21 {
    public static void main(String[] args) {
        List<String> ll = new LinkedList<String>();
        List<String> al = new ArrayList<String>();
        al.add("one");
        al.add("two");
        ll = al;                  // LINE-1
        al.remove(1);
        System.out.println(ll);
    }
}
