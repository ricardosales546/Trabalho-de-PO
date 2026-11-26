import java.util.ArrayList;

public class ArvoreABB {
    private NoABB raiz;
    private int quant;

    public ArvoreABB() {
        this.raiz = null;
        this.quant = 0;
    }

    public int getQuant() {
        return quant;
    }

    public NoABB pesquisar(String nome) {
        return pesquisar(nome, this.raiz);
    }

    private NoABB pesquisar(String nome, NoABB no) {
        if (no == null) {
            return null;
        }
        int cmp = nome.compareToIgnoreCase(no.getChaveNome());
        if (cmp == 0) {
            return no;
        }
        if (cmp < 0) {
            return pesquisar(nome, no.getEsq());
        }
        return pesquisar(nome, no.getDir());
    }

    public void inserir(Emprestimo emp) {
        this.raiz = inserir(emp, this.raiz);
    }

    private NoABB inserir(Emprestimo emp, NoABB no) {
        if (no == null) {
            this.quant++;
            return new NoABB(emp);
        }
        int cmp = emp.compararNome(no.getChaveNome());
        if (cmp < 0) {
            no.setEsq(inserir(emp, no.getEsq()));
        } else if (cmp > 0) {
            no.setDir(inserir(emp, no.getDir()));
        } else {
            // Mesmo nomeUsuario: armazena todos os emprestimos do mesmo usuario
            no.adicionarEmprestimo(emp);
        }
        return no;
    }

    // Caminhamento central (in-order) gerando lista ordenada de nos
    public ArrayList<NoABB> camCentral() {
        ArrayList<NoABB> vo = new ArrayList<>();
        return camCentral(this.raiz, vo);
    }

    private ArrayList<NoABB> camCentral(NoABB no, ArrayList<NoABB> vo) {
        if (no != null) {
            vo = camCentral(no.getEsq(), vo);
            vo.add(no);
            vo = camCentral(no.getDir(), vo);
        }
        return vo;
    }

    // Balanceamento: 1) CamCentral (VO), 2/3) inserir pelo meio recursivamente
    public ArvoreABB balancear() {
        ArvoreABB aux = new ArvoreABB();
        ArrayList<NoABB> vo = camCentral();
        balancear(vo, aux, 0, vo.size() - 1);
        return aux;
    }

    private void balancear(ArrayList<NoABB> vo, ArvoreABB aux, int inicio, int fim) {
        if (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            NoABB noOriginal = vo.get(meio);
            ArrayList<Emprestimo> listaNo = noOriginal.getEmprestimos();
            for (int i = 0; i < listaNo.size(); i++) {
                aux.inserir(listaNo.get(i));
            }
            balancear(vo, aux, inicio, meio - 1);
            balancear(vo, aux, meio + 1, fim);
        }
    }

    public ArrayList<Emprestimo> buscarEmprestimosPorNome(String nome) {
        NoABB encontrado = pesquisar(nome);
        if (encontrado == null) {
            return new ArrayList<>();
        }
        return encontrado.getEmprestimos();
    }
}