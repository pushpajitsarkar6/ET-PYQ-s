
// Consider the code given below.

import java.io.*;

class StockPurchase implements Serializable {
    private double stPrice;
    private transient String stSymbol;
    private transient int stPin;
    // Constructor to initialize instance variables

    public StockPurchase(double stPrice, String stSymbol, int stPin) {
        this.stPrice = stPrice;
        this.stSymbol = stSymbol;
        this.stPin = stPin;
    }
    

    public String toString() {
        return "stPrice=" + stPrice + ", stSymbol=" + stSymbol + ", stPin=" + stPin;
    }
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(stPin * 1000);
    }
    private void readObject(ObjectInputStream in) throws Exception {
        in.defaultReadObject();
        stPin = in.readInt() / 1000;
    }
}

public class qn6 {
    public static void main(String[] args) throws Exception {
        var fos = new FileOutputStream("StockPurchase.txt");
        var oos = new ObjectOutputStream(fos);
        StockPurchase purchase = new StockPurchase(500.75, "AAPL", 123456);
        oos.writeObject(purchase);

        var fis = new FileInputStream("StockPurchase.txt");
        var ois = new ObjectInputStream(fis);
        StockPurchase obj = (StockPurchase) ois.readObject();
        System.out.println(obj);
    }
}

