package pack1;
public class Vehicle {
    public int speed(int v) {
        return v;
    }
    protected int fuel(int f) {
        return f;
    }
    @SuppressWarnings("unused")
    private int capacity(int c) {    // The method capacity(int) from the type Vehicle is never used locally
        return c;
    }
}
