class Punkt {
    double x;
    double y;

    Punkt(double x, double y){
        this.x = x;
        this.y = y;
    }
    void przesun(double dx, double dy){
        x = x + dx;
        y = y + dy;
    }
}
