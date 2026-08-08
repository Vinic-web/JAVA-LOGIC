import java.util.Scanner;
public class SomaProduto {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("-----SOMA E PRODUTO------");
        int n1 = in.nextInt();
        int n2 = in.nextInt();
        
        System.out.println ("\nSoma: " + (n1+n2) + "\nProduto: " + (n1*n2));
        in.close();
    }
}