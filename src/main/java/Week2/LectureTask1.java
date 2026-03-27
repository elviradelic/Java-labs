package Week2;

public class LectureTask1 {
    public static void main(String []args){
        greetTimes("Elvira", 3);
        System.out.println("and");
        greetTimes("Delic", 5);

    }

    public static void greet(String name){
        System.out.println("Hello " + name + " greetings from the world of methods!");


    }
    public static void greetTimes(String name, int times){
        int i=0;
        while (i<times){
            greet(name);
            i++;
        }
    }
}
