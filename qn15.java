class Executive {
    String name;
    public Executive(String n) {
        this.name = n;
    }
    public String toString() {
        return "name = " + name;
    }
}

class Director extends Executive {
    int project_count;
    public Director(String n, int p) {
        super(n);
        project_count = p;
    }
    public Director(Director d) {
        super(d.name);
        project_count = d.project_count;
    }
    public String toString() {
        return super.toString() + ", project_count = " + project_count;
    }
}

public class qn15 {
    public static void main(String args[]) {
        Executive d1 = new Director("Anjali", 5);
        Executive d2 = new Director((Director) d1);
        d2.name = "Rajesh";
        System.out.println(d1 + "\n" + d2);
    }
}
