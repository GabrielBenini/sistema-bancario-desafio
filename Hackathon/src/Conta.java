import java.util.ArrayList;
import java.util.List;

public class Conta {

    private int numero;
    private Cliente titular;
    private double saldo;
    private List<Transacao> extrato;

    public Conta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
        this.extrato = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) return;

        this.saldo += valor;
        Transacao transacao = new Transacao("Depósito", valor, numero, numero);
        extrato.add(transacao);
    }

    public boolean sacar(double valor) {
        if (valor <= 0 || valor > this.saldo) {
            return false;
        }

        this.saldo -= valor;
        Transacao transacao = new Transacao("Saque", valor, numero, numero);
        extrato.add(transacao);
        return true;
    }

    public boolean transferir(double valor, Conta destino) {
        if (valor <= 0 || valor > this.saldo) {
            return false;
        }

        this.saldo -= valor;
        destino.saldo += valor;

        Transacao transacaoOrigem = new Transacao("Transferência", valor, this.numero, destino.getNumero());
        Transacao transacaoDestino = new Transacao("Transferência", valor, this.numero, destino.getNumero());

        this.extrato.add(transacaoOrigem);
        destino.extrato.add(transacaoDestino);

        return true;
    }

    public void mostrarExtrato() {
        if (extrato.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
            return;
        }

        for (Transacao t : extrato) {
            System.out.println(t);
        }
    }
}
