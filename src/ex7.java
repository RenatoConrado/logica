import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

/**
 * Crie um código que possua uma função chamada área(),
 * que receba as dimensões de um terreno retangular (largura e comprimento)
 * e mostre a área do terreno.
 */
public class ex7 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        out.println("Iniciando Programa");

        boolean executing = true;
        while (executing) {
            try {
                rectangleArea(scanner);
                executing = false;
            }
            catch (InputMismatchException e) {
                err.println("Digite um número positivo valido");
            }
            catch (IllegalArgumentException e) {
                err.println(e.getMessage());
            }
            catch (Exception e) {
                err.println("Exceção Inesperada: " + e.getMessage());
            }
        }

        out.println("Encerrando Programa");
        scanner.close();
    }

    private static void rectangleArea(Scanner scanner) {
        out.print("Digite a largura: ");
        double width = scanner.nextDouble();
        if (width < 0.1) {
            throw new IllegalArgumentException("Digite um numero maior ou igual a 0,1");
        }

        out.print("Digite o comprimento: ");
        double length = scanner.nextDouble();
        if (length < 0.1) {
            throw new IllegalArgumentException("Digite um numero maior ou igual a 0,1");
        }

        out.printf("Área do Terreno: %.2f%n", (width * length));
    }
}
