package quest_01;

import java.util.Scanner;

public class ContaBancaria {
    private String nomeCliente;
    private int numConta;
    private double saldo;

    public ContaBancaria(String nomeCliente, int numConta, double saldo) {
        this.nomeCliente = nomeCliente;
        this.numConta = numConta;
        this.saldo = saldo;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public int getNumConta() {
        return numConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void sacar(Scanner sc) {
        System.out.print("Digite o valor do saque: ");
        double saque = sc.nextDouble();
        if (saque <= saldo) {
            saldo -= saque;
            System.out.println("Saque realizado com sucesso. Novo saldo: " + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    public void depositar(Scanner sc) {
        System.out.print("Digite o valor do depósito: ");
        double deposito = sc.nextDouble();
        if (deposito > 0) {
            saldo += deposito;
            System.out.println("Depósito realizado com sucesso. Novo saldo: " + saldo);
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }
}
