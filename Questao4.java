import java.util.Scanner;

public class Questao4 {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);

 System.out.print("Digite o preço do litro da gasolina: ");
 double precoLitro = scanner.nextDouble();

 System.out.print("Digite a quantidade de litros vendidos: ");
 double litros = scanner.nextDouble();

 double total = precoLitro * litros;
 System.out.println("O valor a ser pago é: R$ " + total);

 scanner.close();
 }
}
