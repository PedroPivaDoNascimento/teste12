/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 *
 * @author izabe
 */
public class Automato {
    private final List<Transicao> listaTransicoes;
    private final List<String> listaEstadosFinais;
    private String estadoInicial = "";
    private final char simboloInicialPilha; 
    
    public Automato(List<Transicao> listaTransicoes, List<String> listaEstadosFinais, String estadoInicial, char simboloInicialPilha) {
        this.estadoInicial = estadoInicial;
        this.listaEstadosFinais = new ArrayList<>(listaEstadosFinais);
        this.listaTransicoes = new ArrayList<>(listaTransicoes);
        this.simboloInicialPilha = simboloInicialPilha;
    }
        
    public void setEstadoInicial(String e) {
        this.estadoInicial = e;
    }
    
    public void adicionarEstadoFinal(String e) {
        this.listaEstadosFinais.add(e); 
    }
    
    public void adicionarTransicao(String origem, char letra, String destino, char desempilha, String empilha) {
        listaTransicoes.add(new Transicao(origem, letra, destino, desempilha, empilha));
    }

    public boolean processar(String palavra) {
        Stack<Character> pilha = new Stack<>();
        // Inicializa a pilha com 'Z'
        pilha.push(simboloInicialPilha); 
        
        String estadoAtual = estadoInicial;
        
        //Loop para processar cada letra real da palavra
        for (char letra : palavra.toCharArray()) {
            Transicao regraValida = null;
            char topo = pilha.isEmpty() ? 'E' : pilha.peek();

            for (Transicao regra : listaTransicoes) {
                if (regra.getOrigem().equals(estadoAtual) && 
                    regra.getLetra() == letra && 
                    regra.getDesempilha() == topo) {
                    regraValida = regra;
                    break;
                }
            }

            // Se não achou regra para a letra lida, a palavra é inválida
            if (regraValida == null) { 
                return false; 
            }

            estadoAtual = regraValida.getDestino();
            
            // Se a regra manda desempilhar algo diferente de 'E', remove o topo
            if (regraValida.getDesempilha() != 'E' && !pilha.isEmpty()) {
                pilha.pop();
            }
            
            // Insere os novos elementos na pilha de trás para frente
            String paraEmpilhar = regraValida.getEmpilha();
            if (!paraEmpilhar.equals("E") && !paraEmpilhar.isEmpty()) {
                for (int i = paraEmpilhar.length() - 1; i >= 0; i--) {
                    pilha.push(paraEmpilhar.charAt(i));
                }
            }
        }
        
        
        if (pilha.isEmpty()) {
            return false;
        }

        
        // transição por Épsilon ('E')
        // para ir ao estado final quando a pilha encontrar o 'Z'.
        char topoFinal = pilha.isEmpty() ? 'E' : pilha.peek();
        for (Transicao regra : listaTransicoes) {
            if (regra.getOrigem().equals(estadoAtual) && 
                regra.getLetra() == 'E' && 
                regra.getDesempilha() == topoFinal) {
                estadoAtual = regra.getDestino();
                
                if (regra.getDesempilha() != 'E' && !pilha.isEmpty()) {
                    pilha.pop();
                }
                String paraEmpilhar = regra.getEmpilha();
                if (!paraEmpilhar.equals("E") && !paraEmpilhar.isEmpty()) {
                    for (int i = paraEmpilhar.length() - 1; i >= 0; i--) {
                        pilha.push(paraEmpilhar.charAt(i));
                    }
                }
                break; 
            }
        }
        
        
        return listaEstadosFinais.contains(estadoAtual);
    }
}