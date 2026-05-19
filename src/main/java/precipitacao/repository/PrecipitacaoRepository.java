package precipitacao.repository;

import precipitacao.model.Precipitacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrecipitacaoRepository {

    private final String caminhoArquivo;

    public PrecipitacaoRepository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public List<Precipitacao> carregarTodos() {
        List<Precipitacao> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false; // pula o cabeçalho
                    continue;
                }

                String[] campos = linha.split(";");
                if (campos.length < 4) continue;

                int id = Integer.parseInt(campos[0].trim());
                double valor = Double.parseDouble(campos[1].trim());
                LocalDate data = LocalDate.parse(campos[2].trim());
                int posto = Integer.parseInt(campos[3].trim());

                lista.add(new Precipitacao(id, valor, data, posto));
            }

        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo CSV: " + e.getMessage());
        }

        return lista;
    }
}
