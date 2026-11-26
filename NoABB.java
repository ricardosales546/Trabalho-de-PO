import java.util.ArrayList;

public class NoABB {
    private String chaveNome;
    private ArrayList<Emprestimo> emprestimos;
    private NoABB esq;
    private NoABB dir;

    public NoABB(Emprestimo primeiro) {
        this.chaveNome = primeiro.getNomeUsuario();
        this.emprestimos = new ArrayList<>();
        this.emprestimos.add(primeiro);
        this.esq = null;
        this.dir = null;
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

    public NoABB getEsq() {
        return esq;
    }

    public void setEsq(NoABB esq) {
        this.esq = esq;
    }

    public NoABB getDir() {
        return dir;
    }

    public void setDir(NoABB dir) {
        this.dir = dir;
    }
}