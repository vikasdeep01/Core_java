package shapes;

public class Shapes {
    double area;

    Shapes(double ar){

        this.area=ar;
    }

    void message(){
        System.out.println("I am in Parent class");
        System.out.println("I am second State");
    }

    void message_w_s_s(){
        System.out.println("I am single statement");
    }

}
