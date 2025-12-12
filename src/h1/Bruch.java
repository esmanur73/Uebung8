package h1;

public class Bruch {
    public int zaehler;
    public int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }
    private int ggT (int x, int y) {
        int r; int a; int b;
        if (x > y) {
            a = x;
            b = y;
        } else {
            a = y;
            b = x;
        }
        r = a % b;
        while (r != 0) {
            a = b;
            b = r;
            r = a % b;
        }
        return b;

    }
    public void shorten () {
        int x = zaehler;
        int y = nenner;
        int teiler;

        int vorzeichen = 1;
        if (x < 0) {
            vorzeichen *= -1;
            x *= -1;
        }
        if (y < 0) {
            vorzeichen *= -1;
            y *= -1;
        }
        teiler = ggT(x, y);
        zaehler = vorzeichen * x / teiler;
        nenner = y / teiler;

    }
    public boolean hasSameValueAs(Bruch b) {
        this.shorten();
        b.shorten();
        return (this.nenner == b.nenner) && (this.zaehler == b.zaehler);
    }
}

