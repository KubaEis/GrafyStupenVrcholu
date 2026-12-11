import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Graf {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();
    private Random random = new Random();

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

    public List<Vrchol> getSousedy(Vrchol v) {
        List<Vrchol> sousede = new ArrayList<>();
        for (Hrana i : hrany) {
            if (i.getU() == v) {
                sousede.add(i.getV());
            } else if (i.getV() == v) {
                sousede.add(i.getU());
            }
        }
        return sousede;
    }

    public void vypisSousedy(Vrchol v) {
        System.out.println("Sousede: " + getSousedy(v));
    }

    // vsechny vrcholy, kam se da dojet z vrcholu start (prohledavani do sirky)
    private List<Vrchol> dosazitelne(Vrchol start) {
        List<Vrchol> navstivene = new ArrayList<>();
        List<Vrchol> fronta = new ArrayList<>();
        navstivene.add(start);
        fronta.add(start);
        while (!fronta.isEmpty()) {
            Vrchol aktualni = fronta.remove(0);
            for (Vrchol soused : getSousedy(aktualni)) {
                if (!navstivene.contains(soused)) {
                    navstivene.add(soused);
                    fronta.add(soused);
                }
            }
        }
        return navstivene;
    }

    // rozdeli graf na komponenty (casti, mezi kterymi neexistuje cesta)
    public List<List<Vrchol>> komponenty() {
        List<List<Vrchol>> komponenty = new ArrayList<>();
        List<Vrchol> zpracovane = new ArrayList<>();
        for (Vrchol v : vrcholy) {
            if (!zpracovane.contains(v)) {
                List<Vrchol> komponenta = dosazitelne(v);
                zpracovane.addAll(komponenta);
                komponenty.add(komponenta);
            }
        }
        return komponenty;
    }

    // 1. Souvislost
    public boolean jeSouvisla() {
        if (vrcholy.isEmpty()) {
            return true;
        }
        return dosazitelne(vrcholy.get(0)).size() == vrcholy.size();
    }

    // 2. Stupne vrcholu
    public int stupen(Vrchol v) {
        int stupen = 0;
        for (Hrana h : hrany) {
            if (h.getU() == v) {
                stupen++;
            }
            if (h.getV() == v) {
                stupen++;
            }
        }
        return stupen;
    }

    public void vypisStupne() {
        for (Vrchol v : vrcholy) {
            System.out.println("  " + v + ": " + stupen(v));
        }
    }

    public Vrchol vrcholSNejviceSilnicemi() {
        Vrchol nej = null;
        for (Vrchol v : vrcholy) {
            if (nej == null || stupen(v) > stupen(nej)) {
                nej = v;
            }
        }
        return nej;
    }

    // 3. Oprava site - kazdou oddelenou cast propoji s prvni casti
    public void opravSit() {
        List<List<Vrchol>> komponenty = komponenty();
        if (komponenty.size() <= 1) {
            System.out.println("Sit je souvisla, neni co opravovat.");
            return;
        }
        Vrchol hlavni = komponenty.get(0).get(0);
        for (int i = 1; i < komponenty.size(); i++) {
            Vrchol odpojeny = komponenty.get(i).get(0);
            pridejHranu(hlavni, odpojeny);
            System.out.println("Oprava: postavena silnice " + hlavni + " - " + odpojeny);
        }
    }

    // 6. Vrcholy se stupnem vyssim nez zadana hodnota
    public List<Vrchol> vrcholySeStupnemVyssimNez(int hodnota) {
        List<Vrchol> vysledek = new ArrayList<>();
        for (Vrchol v : vrcholy) {
            if (stupen(v) > hodnota) {
                vysledek.add(v);
            }
        }
        return vysledek;
    }

    // 7. Nahodne odebere zadany pocet hran
    public void odeberNahodneHrany(int pocet) {
        for (int i = 0; i < pocet && !hrany.isEmpty(); i++) {
            Hrana odebrana = hrany.remove(random.nextInt(hrany.size()));
            System.out.println("Odebrana silnice: " + odebrana);
        }
    }

    // 8. Izolovane vrcholy (nevede z nich zadna silnice)
    public List<Vrchol> izolovaneVrcholy() {
        List<Vrchol> vysledek = new ArrayList<>();
        for (Vrchol v : vrcholy) {
            if (stupen(v) == 0) {
                vysledek.add(v);
            }
        }
        return vysledek;
    }

    // 9. Serazeni podle stupne od nejvyssiho
    public List<Vrchol> seradPodleStupne() {
        List<Vrchol> serazene = new ArrayList<>(vrcholy);
        serazene.sort((a, b) -> stupen(b) - stupen(a));
        return serazene;
    }

    // 10. Prumerny stupen
    public double prumernyStupen() {
        if (vrcholy.isEmpty()) {
            return 0;
        }
        int soucet = 0;
        for (Vrchol v : vrcholy) {
            soucet += stupen(v);
        }
        return (double) soucet / vrcholy.size();
    }
}
