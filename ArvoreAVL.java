import java.util.ArrayList;

public class ArvoreAVL {
    private NoAvl raiz;
    private boolean balancear;
    private int quant;

    public ArvoreAVL() {
        this.raiz = null;
        this.quant = 0;
        this.balancear = false;
    }

    public int getQuant() {
        return quant;
    }

    public void inserir(Emprestimo emp) {
        this.raiz = inserir(emp, this.raiz);
    }

    private NoAvl inserir(Emprestimo emp, NoAvl no) {
        if (no == null) {
            this.quant++;
            this.balancear = true;
            return new NoAvl(emp);
        }

        int cmp = emp.compararNome(no.getChaveNome());
        if (cmp < 0) {
            no.setEsq(inserir(emp, no.getEsq()));
            no = balancearDir(no);
            return no;
        } else if (cmp > 0) {
            no.setDir(inserir(emp, no.getDir()));
            no = balancearEsq(no);
            return no;
        } else {
            // Mesmo nomeUsuario: armazena todos os emprestimos no mesmo no
            no.adicionarEmprestimo(emp);
            this.balancear = false;
            return no;
        }
    }

    private NoAvl balancearDir(NoAvl no) {
        if (this.balancear) {
            switch (no.getFatorBalanceamento()) {
                case 1:
                    no.setFatorBalanceamento(0);
                    this.balancear = false;
                    break;
                case 0:
                    no.setFatorBalanceamento(-1);
                    break;
                case -1:
                    no = rotacaoDireita(no);
                    break;
            }
        }
        return no;
    }

    private NoAvl balancearEsq(NoAvl no) {
        if (this.balancear) {
            switch (no.getFatorBalanceamento()) {
                case -1:
                    no.setFatorBalanceamento(0);
                    this.balancear = false;
                    break;
                case 0:
                    no.setFatorBalanceamento(1);
                    break;
                case 1:
                    no = rotacaoEsquerda(no);
                    break;
            }
        }
        return no;
    }

    private NoAvl rotacaoDireita(NoAvl no) {
        NoAvl temp1 = no.getEsq();
        NoAvl temp2;

        if (temp1.getFatorBalanceamento() == -1) {
            // Rotacao simples a direita
            no.setEsq(temp1.getDir());
            temp1.setDir(no);
            no.setFatorBalanceamento(0);
            no = temp1;
        } else {
            // Rotacao dupla a direita
            temp2 = temp1.getDir();
            temp1.setDir(temp2.getEsq());
            temp2.setEsq(temp1);
            no.setEsq(temp2.getDir());
            temp2.setDir(no);

            if (temp2.getFatorBalanceamento() == -1) {
                no.setFatorBalanceamento(1);
            } else {
                no.setFatorBalanceamento(0);
            }

            if (temp2.getFatorBalanceamento() == 1) {
                temp1.setFatorBalanceamento(-1);
            } else {
                temp1.setFatorBalanceamento(0);
            }

            no = temp2;
        }

        no.setFatorBalanceamento(0);
        this.balancear = false;
        return no;
    }

    private NoAvl rotacaoEsquerda(NoAvl no) {
        NoAvl temp1 = no.getDir();
        NoAvl temp2;

        if (temp1.getFatorBalanceamento() == 1) {
            // Rotacao simples a esquerda
            no.setDir(temp1.getEsq());
            temp1.setEsq(no);
            no.setFatorBalanceamento(0);
            no = temp1;
        } else {
            // Rotacao dupla a esquerda
            temp2 = temp1.getEsq();
            temp1.setEsq(temp2.getDir());
            temp2.setDir(temp1);
            no.setDir(temp2.getEsq());
            temp2.setEsq(no);

            if (temp2.getFatorBalanceamento() == 1) {
                no.setFatorBalanceamento(-1);
            } else {
                no.setFatorBalanceamento(0);
            }

            if (temp2.getFatorBalanceamento() == -1) {
                temp1.setFatorBalanceamento(1);
            } else {
                temp1.setFatorBalanceamento(0);
            }

            no = temp2;
        }

        no.setFatorBalanceamento(0);
        this.balancear = false;
        return no;
    }

    public ArrayList<Emprestimo> buscarEmprestimosPorNome(String nome) {
        NoAvl atual = this.raiz;
        while (atual != null) {
            int cmp = nome.compareToIgnoreCase(atual.getChaveNome());
            if (cmp == 0) {
                return atual.getEmprestimos();
            } else if (cmp < 0) {
                atual = atual.getEsq();
            } else {
                atual = atual.getDir();
            }
        }
        return new ArrayList<>();
    }
}