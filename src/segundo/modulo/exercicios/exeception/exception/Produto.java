package segundo.modulo.exercicios.exeception.exception;

public class Produto{
    private String nome;
    private int quantidadeemEstoque;

    public void comprar(int quantidade) throws EstoqueInsuficienteException{
        if (quantidadeemEstoque <= 0){
            IllegalArgumentException erro = new IllegalArgumentException("Estoque insuficiente");
        }
        if(quantidade > quantidadeemEstoque){
            throw new  EstoqueInsuficienteException("Quantidade insuficiente para atender o pedido");
        }
        else{
            System.out.println("Obrigado pelo pedido, volte sempre");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidadeemEstoque() {
        return quantidadeemEstoque;
    }

    public void setQuantidadeemEstoque(int quantidadeemEstoque) {
        this.quantidadeemEstoque = quantidadeemEstoque;
    }
}
