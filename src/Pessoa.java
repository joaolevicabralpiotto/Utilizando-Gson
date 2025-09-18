public class Pessoa {
   public String nome;
   public int idade;
   public String cidade;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    @Override
    public String toString() {
        return "\n\nO NOME: " + nome + "\nIDADE: " + idade + "\nCIDADE: " + cidade;
    }
}


