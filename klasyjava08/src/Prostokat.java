class Prostokat
{
    double dlugosc;
    double szerokosc;
    Punkt srodek;

    Prostokat()
    {
        this.dlugosc = 0.0;
        this.szerokosc = 0.0;
    }

    Prostokat(double dlugosc,double szerokosc)
    {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
    }

    Prostokat(double dlugosc, double szerokosc, double x, double y) {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
        this.srodek = new Punkt(x, y);
    }

    double pole()
    {
        return dlugosc*szerokosc;
    }

    //zad2
    double obwod() {
        return 2 * dlugosc + 2 * szerokosc;
    }
    //zad5
    void przesun(double u, double v) {
        srodek.przesun(u, v);
    }
    //zad7
    boolean zawiera(Punkt obj) {
        return Math.abs(obj.x - srodek.x) <= dlugosc / 2
                && Math.abs(obj.y - srodek.y) <= szerokosc / 2;
    }
    // zad9
    boolean przecina(Okrag obj) {
        double dx = Math.abs(obj.srodek.x - srodek.x) - dlugosc / 2;
        double dy = Math.abs(obj.srodek.y - srodek.y) - szerokosc / 2;
        if (dx < 0) {
            dx = 0;
        }
        if (dy < 0) {
            dy = 0;
        }
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        return odleglosc <= obj.promien;
    }
}