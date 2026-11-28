import java.util.ArrayList;

// Item armazenado na lista encadeada de cada posicao da tabela hash.
// Guarda um nome de usuario (chave secundaria) e todos os emprestimos desse usuario.
public class ItemHash {
    private String chaveNome;
    private ArrayList<Emprestimo> emprestimos;

    public ItemHash(Emprestimo primeiro) {
        this.chaveNome = primeiro.getNomeUsuario();
        this.emprestimos = new ArrayList<>();
        this.emprestimos.add(primeiro);
    }

    public String getChaveNome() {
        return chaveNome;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void adicionarEmprestimo(Emprestimo emp) {
        this.emprestimos.add(emp);
    }
}
