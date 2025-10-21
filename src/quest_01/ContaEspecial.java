package quest_01;

import java.util.Scanner;

public class ContaEspecial extends ContaBancaria {
    private double limiteCredito;

    public ContaEspecial(String nomeCliente, int numConta, double saldo, double limiteCredito) {
        super(nomeCliente, numConta, saldo);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void sacar(Scanner sc) {
        System.out.print("Digite o valor do saque: ");
        double saque = sc.nextDouble();
        double saldoDisponivel = getSaldo() + limiteCredito;

        if (saque <= saldoDisponivel) {
            setSaldo(getSaldo() - saque);
            System.out.println("Saque realizado. Novo saldo: " + getSaldo());
        } else {
            System.out.println("Limite insuficiente.");
        }
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }
}
