
package DreamshapperA3;

import java.util.ArrayList;
import java.util.Scanner;

public class CalculadoraSalario {

	// funcionario padrao = recebe apenas o salário base

	// funcionário comissionado = salário base + comissão
	// comissão = (vendas * percentual / 100)
	// Devem ser informados o valor total de vendas no mês e o percentual da
	// comissão.

	// funcionário de produção = salário base + bônus por produtividade
	// bônus = (valorPorPeça * quantidadeProduzida)
	// devem ser informados o valor por peça e a quantidade de peças produzidas no
	// período

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		// Início bloco de ArrayList===========================

		// case 1 - funcionário padrao
		ArrayList<String> listaFuncionarioPadrao = new ArrayList<>();

		// case 2 - funcionario comissionado
		ArrayList<String> ListaFuncionarioComissionado = new ArrayList();

		// case 3 - funcionario produção

		ArrayList<String> ListaFuncionarioProducao = new ArrayList();
		// ====================================================

		double salarioBase = 2000;

		int escolhaMenu;

		boolean continuar = true;

		while (continuar) {

			System.out.println("===================================");
			System.out.println("Escolha uma função");
			System.out.println("1. Função Cadastrar Funcionário Padrão");
			System.out.println("2. Função Cadastrar Funcionário Comissionado");
			System.out.println("3. Função Cadastrar Funcionário Produção");
			System.out.println("4. Gerar folha de pagamento");
			System.out.println("0. Sair");
			System.out.println("===================================");

			escolhaMenu = entrada.nextInt();

			switch (escolhaMenu) {

			case 0:
				continuar = false;
				System.out.println("Saindo...");

				break;

			case 1:

				cadastrarFuncPadrao(entrada, salarioBase, listaFuncionarioPadrao);
				break;

			case 2:

				cadastrarFuncComissionado(entrada, salarioBase, ListaFuncionarioComissionado);
				break;

			case 3:

				cadastrarFuncProducao(entrada, salarioBase, ListaFuncionarioProducao);
				break;

			case 4:

				gerarFolhaPagamento(listaFuncionarioPadrao, ListaFuncionarioComissionado, ListaFuncionarioProducao);

				break;

			default:

				System.out.println("Digite um número de 0 a 4");
			}

		}
		entrada.close();
	}

	public static void cadastrarFuncPadrao(Scanner entrada, double salarioBase,
			ArrayList<String> listaFuncionarioPadrao) {

		System.out.println("Função Cadastrar Funcionário Padrão");
		System.out.println("Digite o nome do funciário");

		entrada.nextLine(); // buffer
		String nomeFuncionarioPadrao = entrada.nextLine();

		System.out.println("Digite a matrícula do funcionário");

		int matriculaFuncionarioPadrao = entrada.nextInt();

		while (matriculaFuncionarioPadrao <= 0) {
			System.out.println("Digite um número válido (positivo)!");
			System.out.println("===================================");
			System.out.println("Digite a matrícula do funcionário");
			matriculaFuncionarioPadrao = entrada.nextInt();
		}

		System.out.println("Digite o valor de extras");
		double valorExtras = entrada.nextInt();

		while (valorExtras < 0) {
			System.out.println("Digite um número válido!");
			System.out.println("===================================");
			System.out.println("Informe o valor de extras");
			valorExtras = entrada.nextInt();
		}

		// dados para cálculo salário final

		double salarioPadrao = salarioBase + valorExtras;

		// folha de pagamento funcionário padrão

		listaFuncionarioPadrao.add("\n Nome: " + nomeFuncionarioPadrao + "\n Matrícula: "
				+ String.valueOf(matriculaFuncionarioPadrao) + "\n Salário Fixo: R$" + salarioBase + "\nExtras: R$ "
				+ valorExtras + "\n Salário final: R$" + salarioPadrao);

		System.out.println("Funcionário cadastrado com sucesso!\n");
	}

	public static void cadastrarFuncComissionado(Scanner entrada, double salarioBase,
			ArrayList<String> listaFuncionarioComissionado) {

		System.out.println("Função Cadastrar Funcionário Comissionado");
		System.out.println("Digite o nome do funciário");

		entrada.nextLine(); // buffer
		String nomeFuncionarioComissionado = entrada.nextLine();

		System.out.println("Digite a matrícula do funcionário");
		int matriculaFuncionarioComissionado = entrada.nextInt();

		while (matriculaFuncionarioComissionado <= 0) {
			System.out.println("Digite um número válido (positivo)!");
			System.out.println("===================================");
			System.out.println("Digite a matrícula do funcionário");
			matriculaFuncionarioComissionado = entrada.nextInt();
		}

		System.out.println("Informe o valor das vendas");
		int valorVendas = entrada.nextInt();

		while (valorVendas < 0) {
			System.out.println("Digite um número válido!");
			System.out.println("===================================");
			System.out.println("Informe o valor das vendas");
			valorVendas = entrada.nextInt();

		}

		System.out.println("Informe o percentual de comissão");
		double percentualComissao = entrada.nextDouble();

		while (percentualComissao < 0) {
			System.out.println("Digite um número válido (positivo)!");
			System.out.println("===================================");
			System.out.println("Informe o percentual de comissão");
			percentualComissao = entrada.nextInt();
		}

		// dados para cálculo do salário final

		double comissaoFinal = valorVendas * (percentualComissao / 100);

		double salarioComissionado = salarioBase + comissaoFinal;

		// folha de pagamento funcionário Comissionado

		listaFuncionarioComissionado.add("\n Nome: " + nomeFuncionarioComissionado + "\n Matrícula: "
				+ String.valueOf(matriculaFuncionarioComissionado) + "\n Salário Fixo: R$" + salarioBase
				+ "\n Comissao: R$ " + comissaoFinal + "\n Salário final: R$" + salarioComissionado);

	}

	public static void cadastrarFuncProducao(Scanner entrada, double salarioBase,
			ArrayList<String> ListaFuncionarioProducao) {

		System.out.println("Função Cadastrar Funcionário Produção");
		System.out.println("Digite o nome do funciário");

		entrada.nextLine(); // buffer
		String nomeFuncionarioProducao = entrada.nextLine();

		System.out.println("Digite a matrícula do funcionário");
		int matriculaFuncionarioProducao = entrada.nextInt();

		while (matriculaFuncionarioProducao <= 0) {
			System.out.println("Digite um número válido (positivo)!");
			System.out.println("===================================");
			System.out.println("Digite a matrícula do funcionário");
			matriculaFuncionarioProducao = entrada.nextInt();

		}

		System.out.println("Informe a quantidade de peças");
		int quantidadePecas = entrada.nextInt();

		while (quantidadePecas < 0) {
			System.out.println("Digite um número válido!");
			System.out.println("===================================");
			System.out.println("Informe a quantidade de peças");
			quantidadePecas = entrada.nextInt();
		}

		System.out.println("Informe o valor da peça");
		double valorPeca = entrada.nextDouble();

		while (valorPeca < 0) {
			System.out.println("Digite um número válido!");
			System.out.println("===================================");
			System.out.println("Informe o valor da peça");
			valorPeca = entrada.nextInt();
		}

		// dados para cálculo salário final
		double bonusProdutividade = valorPeca * quantidadePecas;

		double salarioProducao = bonusProdutividade + salarioBase;

		// Preciso salvar essa info na lista de array.

		ListaFuncionarioProducao.add("\n Nome: " + nomeFuncionarioProducao + "\n Matrícula: "
				+ String.valueOf(matriculaFuncionarioProducao) + "\n Salário Fixo: R$" + salarioBase
				+ "\n Produtividade: R$ " + bonusProdutividade + "\n Salário final: R$" + salarioProducao);

	}

	public static void gerarFolhaPagamento(ArrayList<String> listaFuncionarioPadrao,
			ArrayList<String> ListaFuncionarioComissionado, ArrayList<String> ListaFuncionarioProducao) {

		System.out.println("===================================");
		System.out.println("Folha de pagamento funcionários padrão\n");

		for (String listaPadrao : listaFuncionarioPadrao) {
			System.out.println(listaPadrao + "\n");
		}

		System.out.println("===================================");
		System.out.println("Folha de pagamento funcionários comissionados\n");

		for (String listaComissionado : ListaFuncionarioComissionado) {
			System.out.println(listaComissionado + "\n");
		}

		System.out.println("===================================");
		System.out.println("Folha de pagamento funcionários produtividade\n");

		for (String listaProducao : ListaFuncionarioProducao) {
			System.out.println(listaProducao + "\n");
		}

	}
}
