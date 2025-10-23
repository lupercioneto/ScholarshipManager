/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bolsas.models;

/**
 *
 * @author acer
 */
import java.util.ArrayList;
import java.util.List;

public class Orientador {
    private String nome;
    private String areaPesquisa;
    private List<Bolsista> bolsistasSupervisionados;

    public Orientador(String nome, String areaPesquisa) {
        this.nome = nome;
        this.areaPesquisa = areaPesquisa;
        this.bolsistasSupervisionados = new ArrayList<>();
    }

    public void adicionarBolsista(Bolsista bolsista) {
        bolsistasSupervisionados.add(bolsista);
    }

    public String getNome() {
        return nome;
    }

    public String getAreaPesquisa() {
        return areaPesquisa;
    }

    public List<Bolsista> getBolsistasSupervisionados() {
        return new ArrayList<>(bolsistasSupervisionados);
    }
}
