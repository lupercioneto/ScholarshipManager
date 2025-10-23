/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bolsas.models;

/**
 *
 * @author acer
 */
public abstract class Bolsa {
    private final String nome;
    private final double valor;
    private final int cargaHoraria;

    public Bolsa(String nome, double valor, int cargaHoraria) {
        this.nome = nome;
        this.valor = valor;
        this.cargaHoraria = cargaHoraria;
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public double getValor() { 
        return valor; 
    }
    
    public int getCargaHoraria() { 
        return cargaHoraria; 
    }
    
    @Override
    public String toString() {
        return nome + " | Valor: R$" + String.format("%.2f", valor) + " | Carga Horaria: " + cargaHoraria + "hrs";
    }
}
