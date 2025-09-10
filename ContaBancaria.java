public class ContaBancaria {

    String nome;
    double saldo;

    
    public ContaBancaria(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial;
    }

    
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");

        } else {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        }
    }

    
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");

        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque.");

        } else {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
        }
    }

    
    public void exibirSaldo() {
        System.out.println("Titular da conta bancária: " + nome);
        System.out.println("Saldo atual após o saque é de: R$ " + saldo);
    }
}