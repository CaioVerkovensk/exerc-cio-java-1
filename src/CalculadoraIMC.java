import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite sua altura (em metros, ex: 1.75): ");
        double altura = scanner.nextDouble();

        System.out.print("Digite seu peso (em kg): ");
        double peso = scanner.nextDouble();

        // Cálculo do IMC
        double imc = peso / (altura * altura);

        // Exibe resultado do IMC
        System.out.printf("\nSeu IMC é: %.2f\n", imc);

        // Classificação
        String classificacao;
        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc <= 24.9) {
            classificacao = "Peso normal";
        } else if (imc <= 29.9) {
            classificacao = "Sobrepeso";
        } else if (imc <= 34.9) {
            classificacao = "Obesidade grau I";
        } else if (imc <= 39.9) {
            classificacao = "Obesidade grau II";
        } else {
            classificacao = "Obesidade grau III";
        }

        System.out.println("Classificação: " + classificacao);

        // Exibe tabela IMC de referência para comparacao
        System.out.println("\nTabela de Classificação do IMC:");
        System.out.println("---------------------------------");
        System.out.println("IMC (kg/m²)         Classificação");
        System.out.println("---------------------------------");
        System.out.println("Menor que 18,5      Abaixo do peso");
        System.out.println("18,5 a 24,9         Peso normal");
        System.out.println("25,0 a 29,9         Sobrepeso");
        System.out.println("30,0 a 34,9         Obesidade grau I");
        System.out.println("35,0 a 39,9         Obesidade grau II");
        System.out.println("40,0 ou mais        Obesidade grau III");

        scanner.close();
    }
}
