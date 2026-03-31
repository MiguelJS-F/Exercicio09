// Nome: Miguel José
// Ra: 1261944632

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        
        int opcao = 10;
        while (opcao != 0) {
            System.out.print("Digite um valor em Km , C° ou em Kg: ");
            int n1 = scanner.nextInt();           
            System.out.print("Escolha qual tipo de calculadora \n 1 para KM para milhas \n 2 para C° para Fahrenheit \n 3 para Kg para libras \n e 0 para sair: ");
            opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    double total = n1 * 0.621371;
                    System.out.print(n1 + "Km em milhas é " + total + " milhas\n");
                    break;
                case 2:
                    total = (n1 * 9/5) + 32;
                    System.out.print(n1 +"° em Fahrenheit é " + total + "F\n");
                    break;
                case 3:
                    total = n1 * 2.20462;
                    System.out.print(n1 +"Kg em libras é " + total + " libras\n");
                default:
                    break;
            }
            
        }
        System.out.print("Programa encerrado");
    }
}
