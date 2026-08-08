import java.util.Scanner;

public class MaiorDeDois {
    public static void main(String[] args){
        System.out.println("-----MAIOR DE DOIS-----");
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int n2 = in.nextInt();

        System.out.println(n1 > n2 ? "Maior: " + n1 : "Maior: " + n2);
        
        in.close();
    }
}