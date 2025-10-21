package quest_01;

import java.util.Scanner;

public class ContaPoupanca extends ContaBancaria {
    private static final double TAXA_JUROS = 0.005;

    public ContaPoupanca(String nomeCliente, int numConta, double saldo) {
        super(nomeCliente, numConta, saldo);
    }

    public void aplicarJuros() {
        double juros = getSaldo() * TAXA_JUROS;
        setSaldo(getSaldo() + juros);
        System.out.println("Juros aplicados. Novo saldo: " + getSaldo());
    }

    @Override
    public void depositar(Scanner sc) {
        super.depositar(sc);
        System.out.println("Depósito registrado com sucesso.");
    }
}
