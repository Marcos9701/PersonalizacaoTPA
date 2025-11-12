import java.util.Scanner;

public class Ignora4{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Escolha o numero final");
        int numerof = input.nextInt();
        for (int i = 1; i <= 50; i++) {            
            if (i % 4 == 0) {
                continue;
            }else {
                System.out.println(i + "Numero valido");
            }
        }
        if (numerof > 50) {
            System.out.println("Escolha um numero menor, a contagem já acabou antes de chegar no seu numero");
        }else
        System.out.println("Fim da contagem! e obrigado pela atencao!");
    }
}