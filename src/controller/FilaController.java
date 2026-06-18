package controller;

import model.Cliente;
import br.com.luisg.filagenerica.Fila;

public class FilaController {
    
    // Contador interno para controlar a regra dos 3 prioritários para 1 normal
    private int contadorPrioridade = 0;

    // Método para inserir um novo elemento na fila
    public void inserirSenha(Fila fila, Cliente cliente) {
        fila.insert(cliente);
        System.out.println("✓ " + cliente.nome + " adicionado(a) à fila com a senha " + cliente.numero);
    }

    // Método para remover (chamar) o próximo de uma fila específica
    public void chamarProximodaFila(Fila fila) throws Exception {
        if (fila.isEmpty()) {
            throw new Exception("Não há ninguém nesta fila.");
        }
        Cliente atendido = (Cliente) fila.remove();
        System.out.println("▶ Atendendo agora: " + atendido);
    }

    // Método de chamado geral que segue as regras de prioridade
    public void realizarChamado(Fila filaNormal, Fila filaPrioritaria) throws Exception {
        // Regra 2: Se não houver prioritários, chama da fila normal
        if (filaPrioritaria.isEmpty()) {
            if (filaNormal.isEmpty()) {
                System.out.println("⚠ Ambas as filas estão vazias!");
                return;
            }
            System.out.print("[Fila Normal] ");
            chamarProximodaFila(filaNormal);
            contadorPrioridade = 0; // Reseta o contador já que chamou um normal
            return;
        }

        // Regra 1: Fazer 3 chamadas prioritárias para 1 da fila normal
        if (contadorPrioridade < 3) {
            System.out.print("[Fila PRIORITÁRIA] ");
            chamarProximodaFila(filaPrioritaria);
            contadorPrioridade++;
        } else {
            // Se já chamou 3 prioritários seguidos, tenta chamar 1 normal
            if (!filaNormal.isEmpty()) {
                System.out.print("[Fila Normal] ");
                chamarProximodaFila(filaNormal);
                contadorPrioridade = 0; // Reseta após atender o normal obrigado pela regra
            } else {
                // Se a normal estiver vazia, continua chamando prioritário sem travar o sistema
                System.out.print("[Fila PRIORITÁRIA - Normal Vazia] ");
                chamarProximodaFila(filaPrioritaria);
            }
        }
    }
}