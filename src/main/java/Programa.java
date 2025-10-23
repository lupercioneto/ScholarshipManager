 package bolsas.models.java;

public class Programa {
    
    
    private final String nome;
    private int bolsasCadastradas;
    private int bolsasDisponiveis;

    public Programa(String nome, int bolsasDisponiveis) {
        this.nome = nome;
        this.bolsasCadastradas = 0;
        this.bolsasDisponiveis = bolsasDisponiveis;
    }

    public String getNome() {
        return nome;
    }

    public int getBolsasCadastradas() {
        return bolsasCadastradas;
    }

    public void cadastrarAluno() {
        if (bolsasDisponiveis > 0) {
            bolsasCadastradas++;
            bolsasDisponiveis--;
        }
    }

    public int getBolsasDisponiveis() {
        return bolsasDisponiveis;
    }
}
