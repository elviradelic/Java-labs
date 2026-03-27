package Week2;

public class Task1 {
    public static void main(String []args){
        fizzBuzz(5,20);

    }
    public static void fizzBuzz(int x, int y){
        for(int i = x; i<=y; i++){
            if(i%3 == 0 && i%5 == 0){
                System.out.println("fizzBuz");
            }else if (i%3 == 0){
                System.out.println("Fizz");
            }else if (i%5 == 0){
                System.out.println("Bizz");
            }else {
                System.out.println(i);
            }

        }


    }

}
public static void fizzBuzz(int x, int y){
    for(int i = x, i<=y; i++){
        if(i%3 ==0 || i%5 == 0){
            System.out.println("FizzBuzz");
        }else if{

        }else{

        }
    }

}
