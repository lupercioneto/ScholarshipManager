package bolsas.manage;

import bolsas.models.*;
import bolsas.types.*;
import java.util.*;

public class SistemaBolsas {
    private Scanner scanner = new Scanner(System.in);
    private List<Curso> cursos = new ArrayList<>();
    private List<Orientador> orientadores = new ArrayList<>();
    private List<Bolsista> bolsistas = new ArrayList<>();
    
    public void inicializarDados() {
        cursos.add(new Curso("Engenharia de Software", "ES001"));
        cursos.add(new Curso("Ciência da Computação", "CC002"));
        cursos.add(new Curso("Agropecuária", "AGR003"));
        
        orientadores.add(new Orientador("Lucas Mendes", "Desenvolvimento Web"));
        orientadores.add(new Orientador("Júlio Martins", "Programação Móvel"));
        
        PrograManage.createProgram("Iniciação Científica", 2);
        PrograManage.criarBolsa("Iniciação Científica", "Integral", 1200.00, 20);
        PrograManage.criarBolsa("Iniciação Científica", "Parcial", 800.00, 10);

    }
    
    public void menuPrincipal() {
        while (true) {
            try {
                System.out.println("\n=== Sistema de Bolsas ===");
                System.out.println("1 - Cadastrar Bolsista");
                System.out.println("2 - Visualizar Programas");
                System.out.println("3 - Visualizar Bolsistas por Programa");
                System.out.println("4 - Sair");
                System.out.print("Escolha uma opção: ");
                
                String opcao = scanner.nextLine();
                
                if (opcao.equals("4")) {
                    System.out.println("Saindo do sistema. Até mais!");
                    break;
                }
                
                switch (opcao) {
                    case "1" -> cadastrarBolsista();
                    case "2" -> visualizarProgramas();
                    case "3" -> viewBolsistas();
                    default -> System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        }
    }
    
    private void cadastrarBolsista() {
        try {
            System.out.print("Nome do bolsista: ");
            String nome = scanner.nextLine().trim();
            if (nome.isEmpty()) throw new IllegalArgumentException("Nome não pode estar vazio.");

            System.out.print("Matrícula do bolsista: ");
            String matricula = scanner.nextLine().trim();
            if (matricula.isEmpty()) throw new IllegalArgumentException("Matrícula não pode estar vazia.");
            for (Bolsista b : bolsistas) {
                if (b.getMatricula().equals(matricula)) {
                    throw new IllegalArgumentException("Já existe um bolsista cadastrado com essa matrícula.");
                }
            }

            Curso curso = (Curso) selecionarOpcao(cursos, "\nSelecione um curso", Curso::getNome);
            if (curso == null) throw new IllegalArgumentException("Curso inválido.");

            Programa programa = (Programa) selecionarOpcao(PrograManage.programasDisponiveis, "\nSelecione um programa", Programa::getNome);
            if (programa == null) throw new IllegalArgumentException("Programa inválido.");

            if (programa.getQuantityBolsas() >= programa.getMaxBolsas()) {
                throw new IllegalArgumentException("As bolsas para o programa " + programa.getNome() + " já foram esgotadas.");
            }

            Orientador orientador = (Orientador) selecionarOpcao(orientadores, "\nSelecione um orientador", Orientador::getNome);
            if (orientador == null) throw new IllegalArgumentException("Orientador inválido.");

            Bolsa bolsa = (Bolsa) selecionarOpcao(new ArrayList<>(programa.getBolsas()), "\nSelecione uma bolsa", Bolsa::toString);
            if (bolsa == null) throw new IllegalArgumentException("Bolsa inválida.");

            PrograManage.addBolsaToProgram(programa, bolsa);
            
            Bolsista bolsista = new Bolsista(nome, matricula, curso, programa, orientador, bolsa);
            bolsistas.add(bolsista);

            System.out.println("Bolsista cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado ao cadastrar bolsista: " + e.getMessage());
        }
    }

    
    private void visualizarProgramas() {
        try {
            System.out.println("=== Programas Disponíveis ===");
            if (PrograManage.programasDisponiveis.isEmpty()) {
                System.out.println("Nenhum programa disponível.");
            } else {
                for (Programa p : PrograManage.programasDisponiveis) {
                    System.out.println(p);
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao visualizar programas: " + e.getMessage());
        }
    }
    
    private void viewBolsistas() {
        System.out.println("\n=== Bolsistas por Programa ===");
        for (Programa programa : PrograManage.programasDisponiveis) {
            System.out.println("- Programa " + programa.getNome());
            System.out.println("   > Bolsistas Cadastrados:");
            int count = 1;
            for (Bolsista bolsista : bolsistas) {
                if (bolsista.getPrograma().equals(programa)) {
                    System.out.println("       " + count + ". " + bolsista.getNome() + " - " + bolsista.getBolsa().toString());
                    count++;
                }
            }
            if (count == 1) {
                System.out.println("       Nenhum bolsista cadastrado.");
            }
        }
    }
    
    private <T> Object selecionarOpcao(List<T> opcoes, String mensagem, java.util.function.Function<T, String> displayFunction) {
        if (opcoes.isEmpty()) {
            System.out.println("Nenhuma opção disponível para " + mensagem);
            return null;
        }
        
        System.out.println(mensagem);
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.println((i + 1) + ". " + displayFunction.apply(opcoes.get(i)));
        }
        
        int escolha = -1;
        boolean escolhaValida = false;
        while (!escolhaValida) {
            System.out.print("Escolha uma opção: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine());
                if (escolha < 1 || escolha > opcoes.size()) {
                    System.out.println("Opção inválida! Escolha um número entre 1 e " + opcoes.size());
                } else {
                    escolhaValida = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número válido.");
            }
        }
        return opcoes.get(escolha - 1);
    }
}




