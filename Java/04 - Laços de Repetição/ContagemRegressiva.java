import java.util.Scanner;

public class ContagemRegressiva {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("----CONTAGEM REGRESSIVA----");

        int nm = in.nextInt();

        while(nm >= 0){
            if(nm > 0)
                System.out.println(nm);
            else
                System.out.println("FIM!");

            nm--;
        }

        in.close();
    }
}
