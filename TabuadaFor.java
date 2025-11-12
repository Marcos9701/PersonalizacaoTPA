import java.util.Scanner;

    public class TabuadaFor {
        public static void main(String [] args) {
            Scanner input = new Scanner(System.in);

            System.out.println("Escolha e digite seu numero de 1 a 15 para voce ver sua tabuada");
            int numero = input.nextInt();
            
            System.out.println("Tabuada do " + numero);
            for (int i = 1; i <=15; i++) {
                int resultado = numero * i;
                
                if (resultado %2 == 0) {
                    System.out.println(numero + " x " + i + " = " + resultado + "Seu numero é par");
                }else{
                System.out.println(numero + " x " + i + " = " + resultado + "Seu numero é impar");
            }
            }

            input.close();

        }
    }