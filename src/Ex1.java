import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

/**
 * Leia dois valores e mostre um menu com as opções de soma, multiplicação,
 * escrever dois valores novos e sair.
 * O código só deve parar caso o usuário escolha sair.
 */
public class Ex1 {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        out.println("Iniciando Programa");

        boolean isRunning = true;
        while (isRunning) {
            try {
                makeOperations(scanner);
            }
            catch (InputMismatchException e) {
                err.println("Digite um numero valido");
                scanner.nextLine();
            }
            catch (IllegalArgumentException e) {
                err.println(e.getMessage());
            }
            catch (Exception e) {
                err.println("Exceção Inesperada: " + e.getMessage());
            }
            finally {
                out.println("Continuar Programa? S/n");
                if (scanner.next().equalsIgnoreCase("n")) {
                    isRunning = false;
                }
            }
        }

        out.println("Encerrando Programa");
        scanner.close();
    }

    public static void makeOperations(Scanner scanner) {
        Options[] posibleOptions = Options.values();

        out.print("Digite um Valor: ");
        double value1 = scanner.nextFloat();

        out.print("Digite outro Valor: ");
        double value2 = scanner.nextFloat();

        out.println("Selecione a Operação");
        for (int i = 0; i < posibleOptions.length; i++) {
            int ordinal = posibleOptions[i].ordinal() + 1;
            out.printf("%d - %s%n", ordinal, posibleOptions[i].localName);
        }
        int rawSelectedOption = scanner.nextInt();

        Options option = null;
        for (int i = 0; i < posibleOptions.length; i++) {
            if (rawSelectedOption == (posibleOptions[i].ordinal() + 1)) {
                option = posibleOptions[i];
                out.println("Operação Selecionada: " + option.localName);
                break;
            }
        }

        double result = switch (option) {
            case ADDITION -> value1 + value2;
            case SUBTRACTION -> value1 - value2;
            case MULTIPLICATION -> value1 * value2;
            case DIVISION -> {
                boolean indeterminate = (value1 == 0) && (value2 == 0);
                boolean undefined = value2 == 0;
                if (indeterminate || undefined) {
                    throw new IllegalArgumentException("Indefinido: Não se divide por 0");
                }
                yield value1 / value2;
            }
            case EXPONENTIATION -> {
                if (value2 % 1 != 0) {
                    throw new IllegalArgumentException("Expoente deve ser inteiro");
                }
                if (value2 < 0) {
                    throw new IllegalArgumentException("Apenas números positivo ou 0");
                }

                if (value2 == 0) {
                    yield 1;
                }

                double temp = value1;
                for (int i = 1; i < value2; i++) {
                    temp *= value1;
                }
                yield temp;
            }
            case null -> throw new IllegalArgumentException("Não foi implementado Ainda");
        };

        out.printf(
            "Resultado: %.2f %s %.2f = %.2f%n",
            value1, option.symbol, value2, result
        );
    }

    private enum Options {
        ADDITION("Adição", "+"),
        SUBTRACTION("Subtração", "-"),
        MULTIPLICATION("Multiplicação", "*"),
        DIVISION("Divisão", "/"),
        EXPONENTIATION("Exponenciação", "^");

        public final String localName;
        public final String symbol;

        Options(String localName, String symbol) {
            this.localName = localName;
            this.symbol = symbol;
        }
    }
}
