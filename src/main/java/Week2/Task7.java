package Week2;

public class Task7 {
    public static void main(String []args){
     System.out.println(obrnutno("nECES"));

    }
    public static String obrnutno(String word){
        String obrni  ="";
        for (int i = word.length()-1; i>=0; i--){
            obrni = obrni + word.charAt(i);
        }
        return obrni;
    }
}
