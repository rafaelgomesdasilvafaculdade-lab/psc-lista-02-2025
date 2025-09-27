import java.util.Scanner;

public class Questao5 {
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);

 double totalViagem = 0;

 String[] destinos = {"Alemanha", "Portugal", "Itália"};

 for (String destino : destinos) {
 System.out.println("Destino: " + destino);

 System.out.print("Digite o preço da viagem para " + destino + ": ");
 double preco = scanner.nextDouble();

 System.out.print("Digite a quantidade de pessoas que irão para " + destino + ": ");
 int pessoas = scanner.nextInt();

 totalViagem += preco * pessoas;
 }

 System.out.println("O valor total da eurotrip é: R$ " + totalViagem);

 scanner.close();
 }
}