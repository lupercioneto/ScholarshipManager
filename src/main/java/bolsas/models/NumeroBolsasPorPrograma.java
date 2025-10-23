package bolsas.models;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NumeroBolsasPorPrograma {

    private static final Map<String, Integer> bolsasCadastradas = new HashMap<>();
    private static final Map<String, Integer> bolsasDisponiveis = new HashMap<>();

    // Inicializa o programa com o nome e o total de bolsas disponíveis
    public static void inicializarPrograma(String nome, int totalBolsas) {
        bolsasCadastradas.put(nome, 0); 
        bolsasDisponiveis.put(nome, totalBolsas); 
    }

    public static void adicionarBolsista(String nomePrograma) {
        if (bolsasDisponiveis.containsKey(nomePrograma)) {
            int cadastradas = bolsasCadastradas.get(nomePrograma);
            int disponiveis = bolsasDisponiveis.get(nomePrograma);
            
            if (cadastradas < disponiveis) {
                bolsasCadastradas.put(nomePrograma, cadastradas + 1);
            } else {
                System.out.println("Não há bolsas disponíveis para " + nomePrograma);
            }
        }
    }
    
    public static int getBolsasCadastradas(String nomePrograma) {
        return bolsasCadastradas.getOrDefault(nomePrograma, 0);
    }

    public static int getBolsasDisponiveis(String nomePrograma) {
        return bolsasDisponiveis.getOrDefault(nomePrograma, 0) - getBolsasCadastradas(nomePrograma);
    }

    public static void carregarDadosIniciais(List<Programa> programasLista) {
        for (Programa programa : programasLista) {
            inicializarPrograma(programa.getNome(), programa.getMaxBolsas());
        }
    }

    public static String exibirDadosProgramas() {
        StringBuilder sb = new StringBuilder();
        
        for (String programa : bolsasCadastradas.keySet()) {
            int cadastradas = bolsasCadastradas.get(programa);
            int disponiveis = getBolsasDisponiveis(programa);
            sb.append(programa)
              .append(" - Bolsas Cadastradas: ")
              .append(cadastradas)
              .append(" - Bolsas Disponíveis: ")
              .append(disponiveis)
              .append("\n");
        }
        
        return sb.toString();
    }
}
