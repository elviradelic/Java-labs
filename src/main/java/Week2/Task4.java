package Week2;

public class Task4 {
    public static void main(String[] args ){
        colatzzStep(7);

    }
    public static void colatzzStep(int n){
        while (n != 1){
            System.out.println(n + "->");
            if (n%2 == 0){
                n = n/2;
            }else {
                n = n*3 + 1;
            }

        }
        System.out.println(1);
    }
}
