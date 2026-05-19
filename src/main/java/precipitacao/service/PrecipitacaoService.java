package precipitacao.service;

import precipitacao.model.Precipitacao;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

public class PrecipitacaoService {

    private final List<Precipitacao> dados;

    public PrecipitacaoService(List<Precipitacao> dados) {
        this.dados = dados;
    }

    // Filtra por ano
    private List<Precipitacao> porAno(int ano) {
        List<Precipitacao> resultado = new ArrayList<>();
        for (Precipitacao p : dados) {
            if (p.getData().getYear() == ano) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // Filtra por ano e mês
    private List<Precipitacao> porAnoMes(int ano, int mes) {
        List<Precipitacao> resultado = new ArrayList<>();
        for (Precipitacao p : dados) {
            if (p.getData().getYear() == ano && p.getData().getMonthValue() == mes) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // ─── 1. Total de precipitação por mês do ano ───────────────────────────────
    public Map<String, Double> totalPorMes(int ano) {
        Map<String, Double> totais = new LinkedHashMap<>();
        for (int mes = 1; mes <= 12; mes++) {
            List<Precipitacao> registros = porAnoMes(ano, mes);
            double soma = 0.0;
            for (Precipitacao p : registros) soma += p.getValor();
            String nomeMes = Month.of(mes).getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
            totais.put(nomeMes, soma);
        }
        return totais;
    }

    // ─── 2. Dia de maior precipitação no ano ──────────────────────────────────
    public Precipitacao diaMaiorPrecipitacao(int ano) {
        List<Precipitacao> registros = porAno(ano);
        Precipitacao maior = null;
        for (Precipitacao p : registros) {
            if (maior == null || p.getValor() > maior.getValor()) {
                maior = p;
            }
        }
        return maior;
    }

    // ─── 3. Dia de menor precipitação no ano (desconsiderando zeros) ──────────
    public Precipitacao diaMenorPrecipitacao(int ano) {
        List<Precipitacao> registros = porAno(ano);
        Precipitacao menor = null;
        for (Precipitacao p : registros) {
            if (p.getValor() > 0) {
                if (menor == null || p.getValor() < menor.getValor()) {
                    menor = p;
                }
            }
        }
        return menor;
    }

    // ─── 4. Mês de maior precipitação no ano ──────────────────────────────────
    public String mesMaiorPrecipitacao(int ano) {
        Map<String, Double> totais = totalPorMes(ano);
        return totais.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Nenhum");
    }

    // ─── 5. Mês de menor precipitação no ano ──────────────────────────────────
    public String mesMenorPrecipitacao(int ano) {
        Map<String, Double> totais = totalPorMes(ano);
        return totais.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Nenhum");
    }

    // ─── 6. Média anual de precipitação ───────────────────────────────────────
    public double mediaAnual(int ano) {
        List<Precipitacao> registros = porAno(ano);
        if (registros.isEmpty()) return 0.0;
        double soma = 0.0;
        for (Precipitacao p : registros) soma += p.getValor();
        return soma / registros.size();
    }

    // ─── 7. Média de precipitação por mês ─────────────────────────────────────
    public Map<String, Double> mediaPorMes(int ano) {
        Map<String, Double> medias = new LinkedHashMap<>();
        for (int mes = 1; mes <= 12; mes++) {
            List<Precipitacao> registros = porAnoMes(ano, mes);
            double media = 0.0;
            if (!registros.isEmpty()) {
                double soma = 0.0;
                for (Precipitacao p : registros) soma += p.getValor();
                media = soma / registros.size();
            }
            String nomeMes = Month.of(mes).getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
            medias.put(nomeMes, media);
        }
        return medias;
    }

    // ─── 8. Top 10 dias de maior precipitação no ano ─────────────────────────
    public List<Precipitacao> top10DiasMaiorPrecipitacao(int ano) {
        List<Precipitacao> registros = new ArrayList<>(porAno(ano));
        registros.sort((a, b) -> Double.compare(b.getValor(), a.getValor()));
        return registros.subList(0, Math.min(10, registros.size()));
    }
}
