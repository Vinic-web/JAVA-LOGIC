import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("----FATORIAL ITERATIVO----");

        int nm = in.nextInt();
        
        if(nm < 0)
            System.out.println("Não tem fatorial para esses números");
        else{
            long fatorial = 1;

            while(nm > 1){
                fatorial = fatorial * nm;
                nm--;
            }
            System.out.println(fatorial);
        }
        in.close();
    }
}
