package Week2;

public class Task3 {
    public static void main(String []args){
printPatterns(4);

    }
    public static void printPatterns(int n){
        for(int i =0; i<n; i++){
            for(int j=0; j<n; j++){
                if ((i+j) % 2 == 0){
                    System.out.println("1");
                }else{
                    System.out.println("0");
                }
            }
            System.out.println();
        }
    }


