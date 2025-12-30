// Consider the code given below.

class LocoPilot implements Cloneable {
    String name;
    int[] trips;
    public LocoPilot(String n, int[] t) {
        name = n;
        trips = t;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

public class qn5 {
    public static void main(String[] args) throws CloneNotSupportedException {
        int[] t = {20, 25, 30};
        LocoPilot lp1 = new LocoPilot("Arjun", t);
        LocoPilot lp2 = (LocoPilot) lp1.clone();
        LocoPilot lp3 = lp1;
        lp2.trips[1] = 40;
        lp3.name = "Wikram";
        System.out.println(lp1.name + " " + lp1.trips[1]);
        System.out.println(lp2.name + " " + lp2.trips[1]);
        System.out.println(lp3.name + " " + lp3.trips[1]);
    }
}

