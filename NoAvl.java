import java.util.ArrayList;

public class NoAvl {
    private String chaveNome;
    private ArrayList<Emprestimo> emprestimos;
    private NoAvl esq;
    private NoAvl dir;
    private int fatorBalanceamento;

    public NoAvl(Emprestimo primeiro) {
        this.chaveNome = primeiro.getNomeUsuario();
        this.emprestimos = new ArrayList<>();
        this.emprestimos.add(primeiro);
        this.fatorBalanceamento = 0;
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

    public NoAvl getEsq() {
        return esq;
    }

    public void setEsq(NoAvl esq) {
        this.esq = esq;
    }

    public NoAvl getDir() {
        return dir;
    }

    public void setDir(NoAvl dir) {
        this.dir = dir;
    }

    public int getFatorBalanceamento() {
        return fatorBalanceamento;
    }

    public void setFatorBalanceamento(int fatorBalanceamento) {
        this.fatorBalanceamento = fatorBalanceamento;
    }
}
