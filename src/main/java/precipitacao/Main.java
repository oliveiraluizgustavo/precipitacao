package precipitacao;

import precipitacao.model.Precipitacao;
import precipitacao.repository.PrecipitacaoRepository;
import precipitacao.service.PrecipitacaoService;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Caminho do CSV — ajuste conforme seu ambiente
        String caminho = "src/main/resources/precipitacao.csv";
        int ano = 2025;

        // ── Carregamento ──────────────────────────────────────────────────────
        PrecipitacaoRepository repository = new PrecipitacaoRepository(caminho);
        List<Precipitacao> dados = repository.carregarTodos();
        PrecipitacaoService service = new PrecipitacaoService(dados);

        System.out.println("========================================================");
        System.out.println("   ESTATÍSTICAS DE PRECIPITAÇÃO - ACARAÚ/CE - " + ano);
        System.out.println("========================================================\n");

        // ── 1. Total por mês ─────────────────────────────────────────────────
        System.out.println("── 1. TOTAL DE PRECIPITAÇÃO POR MÊS ──────────────────");
        Map<String, Double> totaisMes = service.totalPorMes(ano);
        for (Map.Entry<String, Double> entry : totaisMes.entrySet()) {
            System.out.printf("   %-15s: %.1f mm%n", entry.getKey(), entry.getValue());
        }

        // ── 2 e 3. Dia de maior e menor precipitação ─────────────────────────
        System.out.println("\n── 2. DIA DE MAIOR PRECIPITAÇÃO NO ANO ───────────────");
        Precipitacao maior = service.diaMaiorPrecipitacao(ano);
        if (maior != null) {
            System.out.printf("   Data: %s | Valor: %.1f mm%n", maior.getData(), maior.getValor());
        }

        System.out.println("\n── 3. DIA DE MENOR PRECIPITAÇÃO NO ANO (> 0mm) ───────");
        Precipitacao menor = service.diaMenorPrecipitacao(ano);
        if (menor != null) {
            System.out.printf("   Data: %s | Valor: %.1f mm%n", menor.getData(), menor.getValor());
        }

        // ── 4 e 5. Mês de maior e menor precipitação ─────────────────────────
        System.out.println("\n── 4. MÊS DE MAIOR PRECIPITAÇÃO NO ANO ───────────────");
        System.out.printf("   %s%n", service.mesMaiorPrecipitacao(ano));

        System.out.println("\n── 5. MÊS DE MENOR PRECIPITAÇÃO NO ANO ───────────────");
        System.out.printf("   %s%n", service.mesMenorPrecipitacao(ano));

        // ── 6. Média anual ───────────────────────────────────────────────────
        System.out.println("\n── 6. MÉDIA ANUAL DE PRECIPITAÇÃO ────────────────────");
        System.out.printf("   %.2f mm/dia%n", service.mediaAnual(ano));

        // ── 7. Média por mês ─────────────────────────────────────────────────
        System.out.println("\n── 7. MÉDIA DE PRECIPITAÇÃO POR MÊS ──────────────────");
        Map<String, Double> mediaMes = service.mediaPorMes(ano);
        for (Map.Entry<String, Double> entry : mediaMes.entrySet()) {
            System.out.printf("   %-15s: %.2f mm/dia%n", entry.getKey(), entry.getValue());
        }

        // ── 8. Top 10 dias ───────────────────────────────────────────────────
        System.out.println("\n── 8. TOP 10 DIAS DE MAIOR PRECIPITAÇÃO NO ANO ───────");
        List<Precipitacao> top10 = service.top10DiasMaiorPrecipitacao(ano);
        int posicao = 1;
        for (Precipitacao p : top10) {
            System.out.printf("   %2dº  %s  →  %.1f mm%n", posicao++, p.getData(), p.getValor());
        }

        System.out.println("\n========================================================");
    }
}
