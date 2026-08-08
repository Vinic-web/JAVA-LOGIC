import java.util.Scanner;

public class DivisaoeResto {
    public static void main(String[] args){
        System.out.println("-----DIVISAO E RESTO-----");
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int n2 = in.nextInt();

        System.out.printf("Quociente: %d%nResto: %d", n1/n2, n1%n2);
        in.close();
    }
}
