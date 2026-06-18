package view;

import java.util.Scanner;

import br.com.luisg.filagenerica.Fila;
import controller.FilaController;
import model.Cliente;
import javax.swing.JOptionPane;

public class Principal {
	public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
		FilaController controller = new FilaController();

		// Criação das duas filas exigidas
		Fila fila = new Fila();
		Fila filaPrioritarios = new Fila();

		// Controladores de numeração das senhas (começam em 1)
		int senhaNormalAtual = 1;
		int senhaPrioritariaAtual = 1;

		int opcao = 0;

		do {
			opcao = Integer.parseInt(JOptionPane.showInputDialog("""

					ChamadoSim - SISTEMA DE ATENDIMENTO
					1 - Gerar Senha Normal
					2 - Gerar Senha Prioritária
					3 - Chamar Próximo Cliente (Atendimento)
					4 - Mostrar total de pessoas nas filas
					9 - Sair do programa"""));

			try {               

				switch (opcao) {
				case 1:
					String nomeNormal = JOptionPane.showInputDialog("Digite o nome do cliente: ");
					Cliente cNormal = new Cliente(senhaNormalAtual++, nomeNormal);
					controller.inserirSenha(fila, cNormal);
					break;

				case 2:
					
					String  nomePrioritario = JOptionPane.showInputDialog("Digite o nome do cliente prioritário: ");
					Cliente cPrioritario = new Cliente(senhaPrioritariaAtual++, nomePrioritario);
					controller.inserirSenha(filaPrioritarios, cPrioritario);
					break;

				case 3:
					controller.realizarChamado(fila, filaPrioritarios);
					break;

				case 4:
					System.out.println("Clientes Normais aguardando: " + fila.size());
					System.out.println("Clientes Prioritários aguardando: " + filaPrioritarios.size());
					break;

				case 9:
					JOptionPane.showMessageDialog(null,"Sistema finalizado.");
					break;

				default:
					JOptionPane.showMessageDialog(null,"Opção inválida! Tente novamente.");
				}
			} catch (Exception e) {
				System.out.println("Erro: " + e.getMessage());
				
			}
		} while (opcao != 9);

	
	}
}