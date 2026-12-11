public class Hrana {
    private Vrchol u;
    private Vrchol v;

    public Hrana(Vrchol u, Vrchol v) {
        this.u = u;
        this.v = v;
    }

    public Vrchol getU() {
        return u;
    }

    public void setU(Vrchol u) {
        this.u = u;
    }

    public Vrchol getV() {
        return v;
    }

    public void setV(Vrchol v) {
        this.v = v;
    }


    @Override
    public String toString() {
        return u.toString() + "-" + v.toString();
    }
}
