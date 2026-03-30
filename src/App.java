// Nome: Bernardo Candido de Queiroz
// Matrícula: 1261948200

import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);
        System.out.print("digite o número que deseja a tabuada: ");
        int numero = entrada.nextInt();
        int multiplicaçao = 1;
        int resultado = 0;

        while(multiplicaçao <= 10){
        resultado = numero * multiplicaçao;
        System.out.print(numero + "x" + multiplicaçao + "=" + resultado + System.lineSeparator());
        multiplicaçao++;
        }

        entrada.close();
    }
}
