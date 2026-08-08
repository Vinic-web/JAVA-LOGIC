import java.util.Scanner;
public class PrecoTotal {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("----PRECO TOTAl----");
        double preco = in.nextDouble();
        int quantidade = in.nextInt();
        System.out.printf("Total: R$ %.2f", preco * quantidade);
        in.close();
    }
}