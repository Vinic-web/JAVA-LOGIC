import java.util.Scanner;
public class ConversãoTemperatura {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("-----CONVERSAO - CELSIUS TO FAHRENHEIT-----");
        double celsius = in.nextDouble();
        System.out.printf("Fahrenheit: %.2f", ((celsius * 9/5) + 32));
        in.close();
    }
}