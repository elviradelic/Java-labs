package Week2;

public class Task5 {

    public static void diamond(int n){
        int middle = n/2;
        for(int i=0; i<=middle; i++){
            for(int j=0; j<middle-i; j++){
                System.out.println(" ");
            }
            for(int j=0; j< i*2 + 1; j++){
                System.out.println("*");
            }
            System.out.println();

        }
        for(int i = middle-1; i>=0; i--){
            for(int j=0; j<middle-i; j++){
                System.out.println(" ");
            }
            for(int j=0; j< i*2 +1 ; j++){
                System.out.println("*");
            }
            System.out.println();

        }
    }
    public static void main(String []args){
        diamond(5);

    }
}
