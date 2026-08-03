package shapes;

public class Rectangle extends Shapes {
    double length;
    double width;

    Rectangle(double l,double w ){
        super(l*w);
        this.length=l;
        this.width=w;
    }


    void message() {

//        super.message();

        System.out.println("I am in Child class");
    }
}
