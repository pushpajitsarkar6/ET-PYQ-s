interface Connectable {
    void connect();
}

abstract class Earbuds implements Connectable {   // Line 1
    public abstract void playMusic();
}

class AirPods extends Earbuds {
    public void connect() {
        System.out.println("AirPods connected");
    }
    public void playMusic() {
        System.out.println("AirPods playing music");
    }
}

class GalaxyBuds extends Earbuds {
    public void connect() {
        System.out.println("GBuds connected");
    }
    public void playMusic() {
        System.out.println("GBuds playing music");
    }
}

public class qn16 {
    public static void showDetails(Earbuds obj) {   // Line 2
        obj.connect();
        obj.playMusic();
    }

    public static void main(String[] args) {
        showDetails(new AirPods());
        showDetails(new GalaxyBuds());
    }
}

