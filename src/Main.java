//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Graf g = new Graf();

        Vrchol a = g.pridejVrchol("A");
        Vrchol b = g.pridejVrchol("B");
        Vrchol c = g.pridejVrchol("C");
        Vrchol d = g.pridejVrchol("D");
        Vrchol e = g.pridejVrchol("E");

        g.pridejHranu(a,b);
        g.pridejHranu(a,c);
        g.pridejHranu(b,c);
        g.pridejHranu(b,d);
        g.pridejHranu(c,e);
        g.pridejHranu(c,d);
        g.pridejHranu(d,e);

        Vrchol f = g.pridejVrchol("F");

        g.pridejHranu(f,d);

        g.vypisVrcholy();
        g.vypisHrany();
        g.vypisSousedy(c);


    }
}