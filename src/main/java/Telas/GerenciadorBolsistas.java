package Telas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GerenciadorBolsistas {
    
    private static final Map<String, List<String[]>> bolsistasPorPrograma = new HashMap<>();
    
    public static boolean adicionarBolsista(String programa, String matricula, String nome, String curso, String orientador, String valorBolsa) {
        bolsistasPorPrograma.putIfAbsent(programa, new ArrayList<>());
        
        // Verificar se a matrícula já existe no programa
        for (String[] bolsista : bolsistasPorPrograma.get(programa)) {
            if (bolsista[0].equals(matricula)) {
                return false; // Matrícula já cadastrada
            }
        }
        
        bolsistasPorPrograma.get(programa).add(new String[]{matricula, nome, curso, orientador, valorBolsa});
        return true;
    }
    public static List<String[]> getBolsistasPorPrograma(String programa) {
        return bolsistasPorPrograma.getOrDefault(programa, new ArrayList<>());
    }
    
    public static boolean removerBolsista(String programa, String matricula) {
    List<String[]> bolsistas = bolsistasPorPrograma.get(programa);

    if (bolsistas == null || bolsistas.isEmpty()) {
        return false;
    }

    // Tenta remover o bolsista pela matrícula
    boolean removido = bolsistas.removeIf(bolsista -> bolsista[0].trim().equals(matricula));

    // Se a lista ficar vazia, remove o programa do mapa
    if (bolsistas.isEmpty()) {
        bolsistasPorPrograma.remove(programa);
    }

    return removido;
    }
    
}
