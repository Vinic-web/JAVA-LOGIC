import java.util.Scanner;

public class TernarioEncadeado {
    public static void main(String[] args){
        System.out.println("----TERNARIO ENCADEADO----");
        Scanner in = new Scanner(System.in);

        int n1 = in.nextInt();
        System.out.println(n1 > 0 ? "Positivo" : n1 < 0 ? "Zero" :"Negativo");
        in.close();
    }
}