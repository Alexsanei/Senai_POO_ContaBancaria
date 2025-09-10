public class mainConta {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Alexsander", 0);

        conta.exibirSaldo();
        conta.depositar(150);
        conta.sacar(60);

        System.out.println("--------------------");
        
        conta.exibirSaldo();
    }
}