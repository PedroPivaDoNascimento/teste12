/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lfa_trabalho_01_afd;

import java.util.List;
import java.util.Scanner;
import model.Automato;
import model.LeitorAutomato;
import model.Palavra;
import model.Transicao;
import model.file.FilePersistence;

/**
 *
 * @author izabe
 */
public class Main {

    public static String getAutomato() {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== MENU DO AUTOMATO COM PILHA ===");
        System.out.println("1 - L = {a^n b^n | n >= 0} (Quantidade igual)");
        System.out.println("2 - L = {a^n b^2n | n >= 1} (Dobro de b's)");
        System.out.print("Escolha a sua opcao: ");
        
        String opcao = sc.nextLine();
        
        switch (opcao) {
            case "1" -> {
                return "an_bn.txt";
            }
            case "2" -> {
                return "dobro_bs.txt";
            }
        }
     
        return "-1";
    }
    
    public static void processarAutomato(List<Palavra> listPalavras, Automato automato) {
        for (Palavra p : listPalavras) {
            // Remove espaços em branco antes de processar
            String textoPalavra = p.getPalavra().trim();
            boolean valida = automato.processar(textoPalavra);
            p.setStatus(valida);
        }
    }
    
    public static void mostrarResultados(List<Palavra> listPalavras) {
        System.out.println("\n=== RESULTADO DOS TESTES ===");
        for (Palavra p : listPalavras) {
            String status = p.getStatus() ? "VALIDA" : "INVALIDA";
            System.out.println("A palavra \"" + p.getPalavra() + "\" e " + status);
        }
        System.out.println("============================");
    }
    
    public static void main(String[] args) {
        
        String filePathRegra = getAutomato();
        
        if (filePathRegra.equals("-1")) {
            System.out.println("Opção inválida! Programa encerrado.");
            return;
        }
        
        //Carrega as regras do arquivo correspondente
        FilePersistence fPersistence = new FilePersistence();
        String regras = fPersistence.loadFromFile(filePathRegra);
        
        if (regras == null || regras.isEmpty()) {
            System.out.println("Erro: O arquivo " + filePathRegra + " nao foi encontrado ou esta vazio!");
            return;
        }
        
        String[] linhasProntasRegras = LeitorAutomato.prepararDados(regras);
        
        // Monta a estrutura do autômato através do Leitor
        List<Transicao> listTransicao = LeitorAutomato.getListTransicao(linhasProntasRegras);
        List<String> estadosFinais = LeitorAutomato.getListEstadosFinais(linhasProntasRegras);
        String estadoInicial = LeitorAutomato.getEstadoInicial(linhasProntasRegras);
        
        // Carrega o arquivo de palavras para testar
        String filePathPalavra = "palavras.txt";
        String palavras = fPersistence.loadFromFile(filePathPalavra);
        
        if (palavras == null || palavras.isEmpty()) {
            System.out.println("Erro: O arquivo palavras.txt nao foi encontrado ou esta vazio!");
            return;
        }
        
        String[] linhasProntasPalavras = LeitorAutomato.prepararDados(palavras);
        List<Palavra> listPalavras = LeitorAutomato.getPalavras(linhasProntasPalavras);
        
        // Define a base da pilha como 'Z' e inicializa o motor do Automato
        char simboloInicialPilha = 'Z'; 
        Automato automato = new Automato(listTransicao, estadosFinais, estadoInicial, simboloInicialPilha);
        
        
        processarAutomato(listPalavras, automato);
        mostrarResultados(listPalavras);
    }
}