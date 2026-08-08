import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args){
        System.out.println("-----MEDIA NOTAS-----");
        Scanner in = new Scanner(System.in);
        double n1 = in.nextDouble();
        double n2 = in.nextDouble();
        double n3 = in.nextDouble();

        System.out.printf("Media: %.2f", ((n1 + n2 + n3)/3));
        in.close();
    }
}