package shapes;

public class Circle extends Shapes{

    double radius;

    Circle(double rad){
        super(3.14*rad*rad);
        this.radius=rad;
    }
}
