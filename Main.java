import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
    
        int codigo,somaGas = 0, somaDiesel = 0, somaAlcool = 0;

        System.out.print("Informe um código (1, 2, 3) ou 4 para parar: ");
        codigo = sc.nextInt();

        while (codigo != 4) {
            if (codigo == 1) {
                somaAlcool++;
            } else if (codigo == 2) {
                somaGas++;
            } else if (codigo == 3) {
                somaDiesel++;
            } else {
                System.out.println("Código inválido");
            }
            System.out.print("Informe um código (1, 2, 3) ou 4 para parar: ");
            codigo = sc.nextInt();
        }
        System.out.println("MUITO OBRIGADO");
        
        System.out.println("Alccol: " + somaAlcool);
        System.out.println("Gasolina: " + somaGas); 
        System.out.println("Diesel: " + somaDiesel);
        sc.close();
    }

}
    