package Inheritance;

public class Rectangle extends Height {
    int length;
    int width;
    Rectangle(int l,int w,int h){
        super(h);
        this.length=l;
        this.width=w;
    }

    @Override
    void greeting() {
        System.out.println("i am in rect class");
    }
}
