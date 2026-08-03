package inner;

public class Singleton {
     int a;
    private Singleton(){
        this.a=10;
    }
    static Singleton obj;
    public static Singleton getinstance(){
        if(obj==null){
            obj=new Singleton();
        }

       return obj;
    }
}
