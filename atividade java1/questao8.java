import java.util.Scanner;

/**
 *
 * @author Aluno01
 */
public class atividade9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o comprimento do lado A do triÃ¢ngulo:");
        double ladoA = scanner.nextDouble();

        System.out.println("Digite o comprimento do lado B do triÃ¢ngulo:");
        double ladoB = scanner.nextDouble();

        System.out.println("Digite o comprimento do lado C do triÃ¢ngulo:");
        double ladoC = scanner.nextDouble();

        double perimetro = ladoA + ladoB + ladoC;

        System.out.println("O perÃ­metro do triÃ¢ngulo Ã©: " + perimetro);

        scanner.close();
    }
}


