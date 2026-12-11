public class Main
{
    public static void main(String[] args)
    {
        Prostokat obj;
        obj=new Prostokat(3,4);
        double x=obj.pole();

        System.out.println("Pole prostokata: "+x);
        //zad2
        Prostokat obj2;
        obj2 = new Prostokat(5, 6);
        System.out.println("Pbwod wynosi: " + obj2.obwod());

        //zad3
        Prostokat p1 = new Prostokat(6, 4, 2, 3);
        System.out.println("Srodek X: " + p1.srodek.x);
        System.out.println("Srodek Y: " + p1.srodek.y);
        //zad4
        Punkt p = new Punkt(2, 3);
        p.przesun(4, 5);
        System.out.println("X: " + p.x);
        System.out.println("Y: " + p.y);

        //zad5
        Prostokat p2 = new Prostokat(5, 7, 2, 3);
        p2.przesun(3, 5);
        System.out.println("Nowy X: " + p2.srodek.x);
        System.out.println("Nowy Y: " + p2.srodek.y);

        //zad6
        Okrag okr = new Okrag(5, 2, 3);
        System.out.println("Pole okragu wynosi: " + okr.pole());
        System.out.println("Obwod okragu wynosi: " + okr.obwod());
        System.out.println();

        //zad7
        Punkt punkt3 = new Punkt(3, 3);
        Prostokat p3 = new Prostokat(7, 3, 4, 2);
        Okrag o2 = new Okrag(4, 2, 3);
        System.out.println("Czy prostokat zawiera punkt: " + p3.zawiera(punkt3));
        System.out.println("Czy okrag zawiera punkt: " + o2.zawiera(punkt3));

        // zad8
        Okrag o3 = new Okrag(5, 2, 3);
        Okrag o4 = new Okrag(3, 8, 3);
        System.out.println("Czy okregi sie przecinaja: " + o3.przecina(o4));

        //zad9
        Prostokat p4 = new Prostokat(3, 8, 6, 2);
        Okrag ok5 = new Okrag(3, 7, 3);
        System.out.println("Czy prostokat przecina okdeg :" + p4.przecina(ok5));
    }
}