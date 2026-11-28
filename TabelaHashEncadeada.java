import java.util.ArrayList;

public class TabelaHashEncadeada {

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

    // Calcula o tamanho da tabela: o primeiro numero primo maior ou igual a quantidade
    // de registros. Assim o tamanho se adapta a cada arquivo (1000, 5000, 10000, 50000)
    // e o modulo por um primo espalha melhor as chaves, reduzindo colisoes.
    public static int calcularTamanhoPrimo(int quantRegistros) {
        int candidato = quantRegistros;
        if (candidato < 2) {
            candidato = 2;
        }
        while (!ehPrimo(candidato)) {
            candidato++;
        }
        return candidato;
    }

    // Verifica se um numero e primo testando divisores ate a raiz quadrada dele
    private static boolean ehPrimo(int n) {
        if (n < 2) {
            return false;
        }
        if (n % 2 == 0) {
            return n == 2;
        }
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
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
            if (item.getChaveNome().equalsIgnoreCase(emp.getNomeUsuario())) {
                item.adicionarEmprestimo(emp);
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
            if (item.getChaveNome().equalsIgnoreCase(nome.trim())) {
                return item.getEmprestimos();
            }
        }
        return new ArrayList<>();
    }
}
