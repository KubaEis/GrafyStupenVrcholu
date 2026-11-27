import java.util.ArrayList;
import java.util.List;

public class Graf {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();

    public Vrchol pridejVrchol(String nazev) {
        Vrchol v = new Vrchol(nazev);
        vrcholy.add(v);
        return v;
    }
    public void pridejHranu(Vrchol a, Vrchol b) {
        hrany.add(new Hrana(a, b));
    }

    public void vypisVrcholy(){
        System.out.println("Vrcholy: " + vrcholy);
    }

    public void vypisHrany(){
        System.out.println("Hrany: " + hrany);
    }

    public void vypisSousedy(Vrchol v) {
        List<Vrchol> sousede = new ArrayList<>();

        for (Hrana i : hrany) {
            if(i.getU() == v ){
                sousede.add(i.getV());
            }else if(i.getV() == v){
                sousede.add(i.getU());
            }
        }
        System.out.println("Sousede: " + sousede);
    }
}
