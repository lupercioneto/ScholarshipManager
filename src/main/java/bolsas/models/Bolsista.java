/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bolsas.models;

/**
 *
 * @author acer
 */


public class Bolsista {
    private String nome;
    private String matricula;
    private Curso curso;
    private Programa programa;
    private Orientador orientador;
    private Bolsa bolsa;  

    public Bolsista(String nome, String matricula, Curso curso, Programa programa, Orientador orientador, Bolsa bolsa) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.programa = programa;
        this.orientador = orientador;
        this.bolsa = bolsa; 
        this.orientador.adicionarBolsista(this);
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public Programa getPrograma() {
        return programa;
    }

    public Orientador getOrientador() {
        return orientador;
    }

    public Bolsa getBolsa() {
        return bolsa;
    }
}
