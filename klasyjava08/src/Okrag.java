public class Okrag {
    double promien;
    Punkt srodek;

    Okrag(){
        this.promien = 0;
        this.srodek = new Punkt(0, 0);
    }
    Okrag(double promien, double x, double y){
        this.promien = promien;
        this.srodek = new Punkt(x,y);
    }
    double pole() {
        return Math.PI * promien * promien;
    }
    double obwod() {
        return 2 * Math.PI * promien;
    }
    void przesun(double dx, double dy) {
        srodek.przesun(dx, dy);
    }

    //zad7
    boolean zawiera(Punkt obj) {
        double dx = obj.x - srodek.x;
        double dy = obj.y - srodek.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        return odleglosc <= promien;
    }
    //zad8
    boolean przecina(Okrag obj) {
        double dx = obj.srodek.x - srodek.x;
        double dy = obj.srodek.y - srodek.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        return odleglosc <= promien + obj.promien;
    }
}
