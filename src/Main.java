public class Main {
    public static void main(String[] args) {
        Graf g = new Graf();

        Vrchol podmokly = g.pridejVrchol("Podmokly");
        Vrchol plzen = g.pridejVrchol("Plzeň");
        Vrchol hradek = g.pridejVrchol("Hrádek");
        Vrchol brasy = g.pridejVrchol("Břasy");
        Vrchol rokycany = g.pridejVrchol("Rokycany");
        Vrchol myto = g.pridejVrchol("Mýto");

        g.pridejHranu(podmokly, plzen);
        g.pridejHranu(plzen, hradek);
        g.pridejHranu(hradek, brasy);
        g.pridejHranu(podmokly, brasy);
        g.pridejHranu(rokycany, myto);

        g.vypisVrcholy();
        g.vypisHrany();

        System.out.println("\n1. Je dopravni sit souvisla? " + (g.jeSouvisla() ? "ano" : "ne"));

        System.out.println("\n2. Stupne vrcholu:");
        g.vypisStupne();
        Vrchol nej = g.vrcholSNejviceSilnicemi();
        System.out.println("Nejvice silnic ma: " + nej + " (" + g.stupen(nej) + ")");

        System.out.println("\n3. Oprava dopravni site:");
        g.opravSit();
        System.out.println("Je sit ted souvisla? " + (g.jeSouvisla() ? "ano" : "ne"));

        System.out.println("\n4. Pridana cesta Plzeň - Břasy");
        g.pridejHranu(plzen, brasy);
        g.vypisHrany();

        System.out.println("\n5. Pridana obec Osek");
        g.pridejVrchol("Osek");
        g.vypisVrcholy();

        System.out.println("\n6. Vrcholy se stupnem vyssim nez 2: " + g.vrcholySeStupnemVyssimNez(2));

        System.out.println("\n7. Nahodne odebrani dvou cest:");
        g.odeberNahodneHrany(2);
        g.vypisHrany();

        System.out.println("\n8. Izolovane obce a mesta: " + g.izolovaneVrcholy());

        System.out.println("\n9. Serazeno podle stupne:");
        for (Vrchol v : g.seradPodleStupne()) {
            System.out.println("  " + v + ": " + g.stupen(v));
        }

        System.out.printf("%n10. Prumerny stupen: %.2f%n", g.prumernyStupen());
    }
}
