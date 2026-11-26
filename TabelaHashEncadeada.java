import java.util.ArrayList;

public class TabelaHashEncadeada {

    private static class ItemHash {
        String chaveNome;
        ArrayList<Emprestimo> emprestimos;

        ItemHash(Emprestimo primeiro) {
            this.chaveNome = primeiro.getNomeUsuario();
            this.emprestimos = new ArrayList<>();
            this.emprestimos.add(primeiro);
        }
    }

    private final ArrayList<ItemHash>[] vetor;
    private final int m;

    @SuppressWarnings("unchecked")
    public TabelaHashEncadeada(int m) {
        this.m = m;
        this.vetor = new ArrayList[m];
        for (int i = 0; i < m; i++) {
            this.vetor[i] = new ArrayList<>();
        }
    }

    // Transforma chave textual (nomeUsuario) em endereco [0, m-1] via modulo por primo m
    private int funcaoHashing(String chave) {
        String limpa = chave.trim().toLowerCase();
        long soma = 0;
        for (int i = 0; i < limpa.length(); i++) {
            char carac = limpa.charAt(i);
            soma = (soma * 131 + carac);
            if (soma < 0) {
                soma = -soma;
            }
        }
        return (int) (soma % this.m);
    }

    public void inserir(Emprestimo emp) {
        int endereco = funcaoHashing(emp.getNomeUsuario());
        ArrayList<ItemHash> listaEncadeada = vetor[endereco];

        for (int i = 0; i < listaEncadeada.size(); i++) {
            ItemHash item = listaEncadeada.get(i);
            if (item.chaveNome.equalsIgnoreCase(emp.getNomeUsuario())) {
                item.emprestimos.add(emp);
                return;
            }
        }
        listaEncadeada.add(new ItemHash(emp));
    }

    public ArrayList<Emprestimo> buscarEmprestimosPorNome(String nome) {
        int endereco = funcaoHashing(nome);
        ArrayList<ItemHash> listaEncadeada = vetor[endereco];

        for (int i = 0; i < listaEncadeada.size(); i++) {
            ItemHash item = listaEncadeada.get(i);
            if (item.chaveNome.equalsIgnoreCase(nome.trim())) {
                return item.emprestimos;
            }
        }
        return new ArrayList<>();
    }
}