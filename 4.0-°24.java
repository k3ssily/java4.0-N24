public class Pessoa {

    private String nome;
    private String codigo;
    private int idade;

    public void setNome(String nome){
        if(nome.matches("[A-Za-z ]+")){
            this.nome = nome;
        }
    }

    public void setCodigo(String codigo){
        if(codigo.matches("[0-9]+")){
            this.codigo = codigo;
        }
    }

    public void setIdade(int idade){
        if(idade >= 0){
            this.idade = idade;
        }
    }

    public void exibir(){
        System.out.println("Nome: " + nome);
        System.out.println("Código: " + codigo);
        System.out.println("Idade: " + idade);
    }
}

public class Main {
    public static void main(String[] args) {

        Pessoa p = new Pessoa();

        p.setNome("Carlos");
        p.setCodigo("1234");
        p.setIdade(30);

        p.exibir();
    }
}