package static_stuff.human;

public class Human {
    public String name;
    public int age;
    public static long population;

      public Human(String naam,int umar){
          this.name=naam;
          this.age=umar;
         Human.population=population+1;
      }


}
