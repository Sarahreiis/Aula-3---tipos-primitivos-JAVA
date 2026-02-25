package logica;

import java.util.Scanner;

public class saida {


    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Digite o primeiro número");
        int numero1 = sc.nextInt();

        IO.println("Digite o segundo número");
        int numero2 = sc.nextInt();

        IO.println("Digite o terceiro número");
        int numero3 = sc.nextInt();

        IO.println("Digite o quarto número");
        int numero4 = sc.nextInt();

        IO.println(numero1+numero2+numero3+numero4);




    }
}
