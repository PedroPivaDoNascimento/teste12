/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author izabe
 */
public class LeitorAutomato {
    
    public static String[] prepararDados(String conteudo) {
        String[] linhas = conteudo.split("\\n");
        return linhas;
    }
    
    public static List<Transicao> getListTransicao(String[] linhas) {
        List<Transicao> listTransicao = new ArrayList<>();

        for (int i = 2; i < linhas.length; i++) {
            String linha = linhas[i].trim();
            
            if (linha.isEmpty()) continue;
            
            String[] letras = linha.split(";");

            // Garante que a linha tem os 5 componentes necessários
            if (letras.length >= 5) {
                String estadoOrigem  = letras[0].trim();
                String simbolo       = letras[1].trim();
                String estadoDestino = letras[2].trim();
                String desempilha    = letras[3].trim();
                String empilha       = letras[4].trim();

                // Cria o objeto Transicao convertendo as Strings de tamanho 1 para char
                Transicao regra = new Transicao(
                    estadoOrigem, 
                    simbolo.toCharArray()[0], 
                    estadoDestino, 
                    desempilha.toCharArray()[0], 
                    empilha
                );
                listTransicao.add(regra);
            }
        }

        return listTransicao;
    }
    
    public static List<String> getListEstadosFinais(String[] linhas) {
        List<String> estadosFinais = new ArrayList<>();
        String estadosFinaisString = linhas[1].trim();
        String[] estados = estadosFinaisString.split(";");
        
        estadosFinais.addAll(Arrays.asList(estados));
        
        return estadosFinais;
    }
    
    public static String getEstadoInicial(String[] linhas) {
        return linhas[0].trim();
    }
    
    public static List<Palavra> getPalavras(String[] linhas) {
        
        List<Palavra> listPalavra = new ArrayList<>();
        
        for (String palavra : linhas) {
            if (!palavra.trim().isEmpty()) {
                Palavra p = new Palavra(palavra.trim());
                listPalavra.add(p);
            }
        }
        return listPalavra;
        
    }
}