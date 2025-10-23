package bolsas.models;

import java.util.List;
import java.util.ArrayList;

public class Programa {

    private final String nome;
    private int quantityBolsas;  // Quantidade de bolsas já alocadas (não deve ser final)
    private final int maxBolsas; // Limite de bolsas que o programa pode ter
    private final List<Bolsa> bolsas;

    public Programa(String nome, int maxBolsas) {
        this.nome = nome;
        this.maxBolsas = maxBolsas;
        this.quantityBolsas = 0;  // Inicialmente não há bolsas
        this.bolsas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public int getQuantityBolsas() {
        return quantityBolsas;
    }

    public int getMaxBolsas() {
        return maxBolsas;
    }

    public List<Bolsa> getBolsas() {
        return bolsas;
    }

    // Método para adicionar uma bolsa
    public void adicionarBolsa(Bolsa bolsa) {
        if (quantityBolsas < maxBolsas) { // Verifica se
         }
       }
    
    public void adicionarBolsista() {
        if (quantityBolsas < maxBolsas) {
            quantityBolsas++;
        }
    }

    // Método para calcular as bolsas disponíveis
    public int getBolsasDisponiveis() {
        return maxBolsas - quantityBolsas;
    }

    public void addBolsa(Bolsa bolsa) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void removeBolsa(Bolsa bolsa) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}