package segundo.modulo.exercicios.exeception;



public class ContaBancaria {
    private double saldo = 100;

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque deve ser maior que zero. ");
        }if (valor > saldo ){
            throw new IllegalStateException("Saldo insuficiente");

        } else {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!!");
            System.out.println("Saldo Atual: R$ " + this.saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
