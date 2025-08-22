import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

/**
 * Leia a quantidade de números que o usuário quiser
 * e coloque em uma lista, sem serem repetidos.
 * Depois crie mais duas listas na qual
 * uma só terá números ímpares
 * e a outra apenas os pares.
 * No final mostre as três listas.
 */
public class Ex5 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        out.println("Iniciando Programa");

        boolean executing = true;
        while (executing) {
            try {
                List<Integer> numbers = new ArrayList<>();

                List<Integer> oddNumbers = new ArrayList<>();
                List<Integer> evenNumbers = new ArrayList<>();

                boolean receivingNumbers = true;
                while (receivingNumbers) {
                    out.print("Digite um número: ");
                    int nextNumber = scanner.nextInt();

                    boolean numberRepeated = false;
                    for (int i = 0; i < numbers.size(); i++) {
                        numberRepeated = numbers.get(i).equals(nextNumber);
                        if (numberRepeated) {
                            break;
                        }
                    }

                    if (!numberRepeated) {
                        numbers.add(nextNumber);
                    } else {
                        out.println("Numero Repetido");
                    }

                    out.println("Continuar adicionando números? S/n");
                    if (scanner.next().equalsIgnoreCase("n")) {
                        receivingNumbers = false;
                    }
                }

                for (int i = 0; i < numbers.size(); i++) {
                    boolean isEven = numbers.get(i) % 2 == 0;
                    if (isEven) {
                        evenNumbers.add(numbers.get(i));
                    } else {
                        oddNumbers.add(numbers.get(i));
                    }
                }

                out.println("Números não Repetidos");
                for (int i = 0; i < numbers.size(); i++) {
                    out.print(numbers.get(i) + ", ");
                }
                out.println();

                out.println("Números Pares");
                for (int i = 0; i < evenNumbers.size(); i++) {
                    out.print(evenNumbers.get(i) + ", ");
                }
                out.println();

                out.println("Números Impares");
                for (int i = 0; i < oddNumbers.size(); i++) {
                    out.print(oddNumbers.get(i) + ", ");
                }
                out.println();

                executing = false;
            }
            catch (InputMismatchException e) {
                err.println("Digite um número inteiro");
                scanner.nextLine();
            }
            catch (Exception e) {
                err.println("Exceção Inesperada: " + e.getMessage());
            }

        }

        out.println("Encerrando Programa");
        scanner.close();
    }
}
