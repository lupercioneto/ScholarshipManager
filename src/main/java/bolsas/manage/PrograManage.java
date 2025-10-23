
package bolsas.manage;

import bolsas.models.Bolsa;
import bolsas.models.Programa;
import bolsas.types.BlsIntegral;
import bolsas.types.BlsParcial;
import java.util.List;
import java.util.ArrayList;

public class PrograManage { // Gerencia os programas existentes
    static List<Programa> programasDisponiveis = new ArrayList<>();
    
    public static void createProgram(String name, int qttBls) { // Criar um programa
        programasDisponiveis.add(new Programa(name, qttBls));
    }
    
    
    public static void viewPrograms() { // Visualiza os programas existentes
        if (programasDisponiveis.isEmpty()) {
            System.out.println("Não há programas disponiveis no momento.");
        } else {
            for (Programa prog : programasDisponiveis) {
            prog.toString();
            }
        }
    }
    
    public static Programa getProgramByName(String nome) { // Captura um programa pelo seu nome
        for (Programa programa : programasDisponiveis) {
            if (programa.getNome().equalsIgnoreCase(nome)) {
                return programa;
            }
        }
            return null;
    }
  
    public static void criarBolsa(String nomePrograma, String tipoBolsa, double valorBolsa, int cargaHoraria) {
        Programa programa = getProgramByName(nomePrograma);

        if (programa != null) {
            Bolsa bolsa;

            switch (tipoBolsa) {
                case "Integral" -> bolsa = new BlsIntegral(tipoBolsa ,valorBolsa, cargaHoraria);
                case "Parcial" -> bolsa = new BlsParcial(tipoBolsa, valorBolsa, cargaHoraria);
                default -> throw new IllegalArgumentException("Tipo de bolsa inválido.");
            }

            programa.addBolsa(bolsa);  
        } else {
            throw new IllegalArgumentException("Programa não encontrado.");
        }
    }
    
    public static boolean addBolsaToProgram(Programa programa, Bolsa bolsa) {
    if (programa != null) {
        programa.adicionarBolsa(bolsa);
        return true;
    }
    return false;
    }
    
    public static void removeBolsaFromProgram(String nomePrograma, Bolsa bolsa) {
        for (Programa prog : programasDisponiveis) {
            if (prog.getNome().equals(nomePrograma)) {
                prog.removeBolsa(bolsa); 
                break;
            }
        }
    }

    public static List<Programa> getProgramasDisponiveis() {
        return programasDisponiveis;
    
    }
}
