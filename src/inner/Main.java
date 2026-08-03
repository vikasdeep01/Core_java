package inner;

public class Main {

    public static void main(String[] args) {


        Singleton obj1=Singleton.getinstance();
        Singleton obj2=Singleton.getinstance();

        System.out.println(obj2.a);
    }

}
