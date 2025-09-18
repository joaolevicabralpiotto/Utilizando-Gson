import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {


        String json = """
                   {
                   "nome": "João Levi Cabral Piotto",
                  "idade": 20,
                  "cidade": "São Jose do Rio Preto"
                  }
                """;

        Gson gson = new Gson();
        PessoaRecord minhaPessoa = gson.fromJson(json, PessoaRecord.class);
        System.out.println(minhaPessoa);

        Pessoa p1 = new Pessoa();
        p1.setNome(minhaPessoa.nome());
        p1.setIdade(minhaPessoa.idade());
        p1.setCidade(minhaPessoa.cidade());

        System.out.println(p1);
    }
}
