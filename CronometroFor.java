import java.util.Scanner;

public class CronometroFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("O codigo ira simular um cronometro de 1 a 80");
        System.out.println("Escolha qual sera o numero final do cronometro");
        int numeroEscolhido = input.nextInt();
    
            if (numeroEscolhido < 0) {
            System.out.println("Numero invalido");
            }else {
                for(int i = 1; i <=numeroEscolhido; i++) {
            System.out.println(i + "segundos");
            }
            
            System.out.println("Cronometro finalizado! Obrigado pela sua atencao e volte sempre que quiser");
        input.close();
    }
    }
}
