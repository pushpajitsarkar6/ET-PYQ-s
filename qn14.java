class Display {
    public <T> void display(T value) {                          //In this case Output : Displaying T : Hello \n Displaying T : 10
        System.out.println("Displaying T : " + value);
    }

    // public <U> void display(U value) {   // LINE 1           In this case Output : LINE 1 generates compilation error because method display () is already defined.
    //     System.out.println("Displaying U : " + value);
    // }
}

public class qn14 {
    public static void main(String[] args) {
        Display obj = new Display();
        obj.display("Hello");
        obj.display(10);
    }
}
