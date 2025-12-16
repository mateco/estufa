import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declaração das variáveis
        double temperaturaMinima = 18.0;
        double temperaturaMaxima = 30.0;
        double temperaturaAtual;

        double soma = 0;
        double menorTemperatura = 0;
        double maiorTemperatura = 0;

        int acimaDoLimite = 0;

        // Laço de repetição para 24 horas
        for (int hora = 1; hora <= 24; hora++) {

            System.out.print("Informe a temperatura da hora " + hora + ": ");
            temperaturaAtual = input.nextDouble();

            soma += temperaturaAtual;

            // Inicialização da menor e maior temperatura
            if (hora == 1) {
                menorTemperatura = temperaturaAtual;
                maiorTemperatura = temperaturaAtual;
            }

            // Verificação da menor temperatura
            if (temperaturaAtual < menorTemperatura) {
                menorTemperatura = temperaturaAtual;
            }

            // Verificação da maior temperatura
            if (temperaturaAtual > maiorTemperatura) {
                maiorTemperatura = temperaturaAtual;
            }

            // Verificação do limite máximo
            if (temperaturaAtual > temperaturaMaxima) {
                acimaDoLimite++;
                System.out.println("Alerta: temperatura fora do padrão!");
            }
        }

        // Cálculo da média
        double media = soma / 24;

        // Exibição dos resultados
        System.out.println("\n--- RELATÓRIO FINAL DA ESTUFA ---");
        System.out.println("Temperatura média: " + media);
        System.out.println("Menor temperatura registrada: " + menorTemperatura);
        System.out.println("Maior temperatura registrada: " + maiorTemperatura);
        System.out.println("Quantidade acima do limite máximo: " + acimaDoLimite);

        // Operadores lógicos
        if (media < temperaturaMinima || media > temperaturaMaxima) {
            System.out.println("Alerta geral: média de temperatura fora do padrão!");
        } else {
            System.out.println("Sistema operando dentro dos padrões normais.");
        }

        input.close();
    }
}
