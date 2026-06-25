/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author izabe
 */
public class Transicao {
    private final String origem;
    private final char letra;
    private final String destino;
    private final char desempilha;  
    private final String empilha;  

   
    public Transicao(String origem, char letra, String destino, char desempilha, String empilha) {
        this.origem = origem;
        this.letra = letra;
        this.destino = destino;
        this.desempilha = desempilha;
        this.empilha = empilha;
    }

    public String getOrigem() { 
        return origem; 
    }
    public char getLetra() { 
        return letra; 
    }
    public String getDestino() { 
        return destino; 
    }
    public char getDesempilha() {
        return desempilha;
    }
    public String getEmpilha() {
        return empilha;
    }
}