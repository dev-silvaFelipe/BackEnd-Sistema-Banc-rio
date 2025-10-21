package quest_01;

import java.util.List;
import java.util.Scanner;

public class GerirContas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n1. Incluir conta");
            System.out.println("2. Sacar");
            System.out.println("3. Depositar");
            System.out.println("4. Aplicar juros (Poupança)");
            System.out.println("5. Mostrar contas");
            System.out.println("6. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                   criarConta(sc);
                    break;

                case 2:
                    System.out.print("Número da conta: ");
                    int numSaque = sc.nextInt();
                    ContaDao daoSaque = new ContaDao();
                    ContaBancaria contaSaque = daoSaque.buscarContaPorNumero(numSaque);
                    if(contaSaque != null) {
                    	contaSaque.sacar(sc);
                    	daoSaque.atualizarSaldo(contaSaque);
                    }else {
                    	System.out.println("Conta não encontrada.");
                    }
                    break;

                case 3:
                    System.out.print("Número da conta: ");
                    int numDeposito = sc.nextInt();
                    ContaDao daoDeposito = new ContaDao();
                    ContaBancaria contaDeposito = daoDeposito.buscarContaPorNumero(numDeposito);
                    if(contaDeposito != null) {
                    	contaDeposito.depositar(sc);
                    	daoDeposito.atualizarSaldo(contaDeposito);
                    }else {
                    	System.out.println("Conta não encontrada. ");
                    }
                    break;

                case 4:
                    System.out.print("Número da conta: ");
                    int numJuros = sc.nextInt();
                    ContaDao daoJuros = new ContaDao();
                    ContaBancaria contaJuros = daoJuros.buscarContaPorNumero(numJuros);
                    if(contaJuros instanceof ContaPoupanca) {
                    	((ContaPoupanca) contaJuros).aplicarJuros();
                    	daoJuros.atualizarSaldo(contaJuros);
                    }
                    break;

                case 5:
                    ContaDao dao = new ContaDao();
                    List<ContaBancaria> todas = dao.listarContas();
                    if(todas.isEmpty()) {
                    	System.out.println("Nenhuma conta encontrada");
                    } else {
                    	for(ContaBancaria conta:todas) {
                    		System.out.println("\n Nome: "+ conta.getNomeCliente() +"\n\r"
                    		+ "Conta: " + conta.getNumConta() +"\r\n"
                    		+ "Saldo: " + conta.getSaldo());
                    		if(conta instanceof ContaEspecial) {
                    			System.out.println("\nLimite de crédito: " + ((ContaEspecial)conta).getLimiteCredito());
                    		}
                    	}
                    }
                    break;

                case 6:
                    System.out.println("Saindo...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 6);
    }

    public static void criarConta(Scanner sc) {
        sc.nextLine();
        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine();
        System.out.print("Número da conta: ");
        int numero = sc.nextInt();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();

        System.out.println("1. Conta Poupança");
        System.out.println("2. Conta Especial");
        System.out.print("Tipo: ");
        int tipo = sc.nextInt();
        ContaBancaria novaConta;
        if (tipo == 1) {
            novaConta = new ContaPoupanca(nome, numero, saldo);
        } else if (tipo == 2) {
            System.out.print("Limite de crédito: ");
            double limite = sc.nextDouble();
            novaConta = new ContaEspecial(nome, numero, saldo, limite);
        } else {
            System.out.println("Tipo inválido.");
            return;
        }
        ContaDao dao = new ContaDao();
        dao.salvarConta(novaConta);
    }
    
}
