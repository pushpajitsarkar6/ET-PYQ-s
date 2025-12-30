// Consider the following Java code.

class Loan{
    // p = Principal Amount, r = Rate per Annum, t = Time (years)
    private double p, t, r;
    public Loan(double p1, double t1, double r1) {
        p = p1;
        t = t1;
        r = r1;
    }
    public double calculate() {
        assert p * t * r > 0;   // assert-1
        assert p > 0;           // assert-2
        assert t > 0;           // assert-3
        assert r > 0;           // assert-4
        return (p * t * r / 100);
    }
}

public class qn4 {
    public static void main(String[] args) {
        Loan obj = new Loan(5000.00, -1.00, -16.56);
        System.out.println(obj.calculate());
    }
}

// Identify the first assert statement that throws the AssertionError  =>   assert-3
// when the class is executed as:
   // java -ea qn4
