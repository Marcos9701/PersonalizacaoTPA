import java.util.Scanner;

public class ContagemPersonalizada {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o número do salto:");
        int salto = input.nextInt();
        
       if (salto <= 0) {
                    System.out.println("Valor invalido");
                }else{
                for(int i = 1; i <=100; i += salto) {
                    System.out.println(i);
            }
            }
            System.out.println("Contagem Finalizada! Obrigado pela atencao ");
            input.close();
        }
    }
