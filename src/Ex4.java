import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

/**
 * Pegue o valor total da conta,
 * some com a gorjeta
 * e divida pela quantidade de pessoas na mesa.
 */
public class Ex4 {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        out.println("Iniciando Programa");

        boolean orderCompleted = false;
        while (!orderCompleted) {
            double totalValue;
            try {
                out.print("Valor total da conta: ");
                double bill = scanner.nextDouble();
                if (bill < 1) {
                    throw new IllegalArgumentException(
                        "O valor da conta tem que ser um numero positivo"
                    );
                }

                out.print("Valor da gorjeta: ");
                double tip = scanner.nextDouble();
                if (tip < 1) {
                    throw new IllegalArgumentException(
                        "O valor da gorjeta tem que ser um numero positivo"
                    );
                }

                out.print("quantidade de pessoas na mesa: ");
                int peopleInTheTable = scanner.nextInt();
                if (peopleInTheTable < 1) {
                    throw new IllegalArgumentException(
                        "Tem que ter pelo menos uma pessoa na mesa"
                    );
                }

                totalValue = (bill + tip) / peopleInTheTable;
                out.printf("Valor total para cada pessoa: %.2f%n", totalValue);
                orderCompleted = true;
            }
            catch (InputMismatchException e) {
                err.println("Digite um valor valido");
                scanner.nextLine();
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
}
