import java.util.Scanner;

public class SistemaBilheteriaParque {
    public static void main(String[] args) {
        final double VALOR_INGRESSO_BASE = 100.00;
        Scanner ler = new Scanner(System.in);

        System.out.print("Insira o nome do visitante: ");
        String nome = ler.nextLine();

        System.out.print("Insira a idade: ");
        int idade = ler.nextInt();

        System.out.print("Insira a altura (ex: 1,65): ");
        double altura = ler.nextDouble();

        System.out.print("O visitante é estudante? (1-SIM | 2-NÃO): ");
        int estudante = ler.nextInt();

        System.out.print("O visitante possui alguma deficiência? (1-SIM | 2-NÃO): ");
        int deficiencia = ler.nextInt();

        System.out.print("Dia da visita (1-SEMANA | 2-FINAL DE SEMANA): ");
        int semanaOuFinal = ler.nextInt();

        System.out.print("Período da visita (1-MANHÃ | 2-TARDE): ");
        int periodo = ler.nextInt();

        // 1. Cálculo do maior desconto elegível (não cumulativo)
        double maiorDesconto = 0;
        String categoriaDesconto = "Sem Desconto";

        if (deficiencia == 1 && 0.50 > maiorDesconto) {
            maiorDesconto = 0.50;
            categoriaDesconto = "Pessoa com deficiência (PcD)";
        }
        if (estudante == 1 && 0.35 > maiorDesconto) {
            maiorDesconto = 0.35;
            categoriaDesconto = "Estudante";
        }
        if (idade <= 10 && 0.40 > maiorDesconto) {
            maiorDesconto = 0.40;
            categoriaDesconto = "Criança (10 anos ou menos)";
        }
        if (idade >= 60 && 0.35 > maiorDesconto) {
            maiorDesconto = 0.35;
            categoriaDesconto = "Idoso (60 anos ou mais)";
        }

        double valorDesconto = VALOR_INGRESSO_BASE * maiorDesconto;
        double valorComDesconto = VALOR_INGRESSO_BASE - valorDesconto;

        // 2. Cálculo dos acréscimos por demanda (cumulativos)
        double valorAcrescimo = 0;
        if (semanaOuFinal == 2) {
            valorAcrescimo += valorComDesconto * 0.25;
        }
        if (periodo == 1) {
            valorAcrescimo += valorComDesconto * 0.15;
        }
        double valorComAcrescimo = valorComDesconto + valorAcrescimo;

        // 3. Promoção especial (estudante 14-17 anos, dia de semana à tarde)
        double valorPromoEspecial = 0;
        if (estudante == 1 && (idade >= 14 && idade <= 17) && (periodo == 2 && semanaOuFinal == 1)) {
            valorPromoEspecial = valorComAcrescimo * 0.07;
        }

        double valorFinal = valorComAcrescimo - valorPromoEspecial;

        // 4. Validação de segurança para brinquedos radicais
        String statusRadical = (idade > 12 && altura >= 1.50)
                ? "Permitida a entrada nos brinquedos radicais!"
                : "Não permitida a entrada nos brinquedos radicais.";

        // Saída formatada
        System.out.println("\n======= EXTRATO DA VENDA =======");
        System.out.println("Visitante: " + nome);
        System.out.println("Categoria do Desconto: " + categoriaDesconto);
        System.out.printf("Valor do Desconto: R$ %.2f%n", valorDesconto);
        System.out.printf("Valor dos Acréscimos: R$ %.2f%n", valorAcrescimo);
        System.out.printf("Valor da Promoção Especial: R$ %.2f%n", valorPromoEspecial);
        System.out.printf("Valor Final do Ingresso: R$ %.2f%n", valorFinal);
        System.out.println("Brinquedo Radical: " + statusRadical);
        System.out.println("=================================");

        ler.close();
    }
}
