public class Ordenacao {

    private static final int LIMITE_INSERCAO = 20;

    // 1) HEAPSORT (baseado em heapSort + refazHeap)
    public static void heapsort(Emprestimo[] lista) {
        int quant = lista.length;
        if (quant <= 1) {
            return;
        }

        int dir = quant - 1;
        int esq = (dir - 1) / 2;

        while (esq >= 0) {
            refazHeap(lista, esq, quant - 1);
            esq--;
        }

        while (dir > 0) {
            Emprestimo temp = lista[0];
            lista[0] = lista[dir];
            lista[dir] = temp;
            dir--;
            refazHeap(lista, 0, dir);
        }
    }

    private static void refazHeap(Emprestimo[] lista, int esq, int dir) {
        int i = esq;
        int mF = 2 * i + 1; // maior filho
        Emprestimo raiz = lista[i];
        boolean heap = false;

        while ((mF <= dir) && (!heap)) {
            if (mF < dir) {
                if (lista[mF].compararChaveCompleta(lista[mF + 1]) < 0) {
                    mF++;
                }
            }
            if (raiz.compararChaveCompleta(lista[mF]) < 0) {
                lista[i] = lista[mF];
                i = mF;
                mF = 2 * i + 1;
            } else {
                heap = true;
            }
        }
        lista[i] = raiz;
    }

    // 2) QUICKSORT
    public static void quicksort(Emprestimo[] lista) {
        if (lista.length <= 1) {
            return;
        }
        ordenaQuick(lista, 0, lista.length - 1);
    }

    private static void ordenaQuick(Emprestimo[] lista, int esq, int dir) {
        int i = esq;
        int j = dir;
        Emprestimo pivo = lista[(i + j) / 2];

        do {
            while (lista[i].compararChaveCompleta(pivo) < 0) {
                i++;
            }
            while (lista[j].compararChaveCompleta(pivo) > 0) {
                j--;
            }
            if (i <= j) {
                Emprestimo temp = lista[i];
                lista[i] = lista[j];
                lista[j] = temp;
                i++;
                j--;
            }
        } while (i <= j);

        if (esq < j) {
            ordenaQuick(lista, esq, j);
        }
        if (dir > i) {
            ordenaQuick(lista, i, dir);
        }
    }

    // 3) QUICKSORT COM INSERCAO DIRETA (<= 20 elementos)
    public static void quicksortComInsercao(Emprestimo[] lista) {
        if (lista.length <= 1) {
            return;
        }
        ordenaQuickHibrido(lista, 0, lista.length - 1);
    }

    private static void ordenaQuickHibrido(Emprestimo[] lista, int esq, int dir) {
        if (esq >= dir) {
            return;
        }

        if (dir - esq + 1 <= LIMITE_INSERCAO) {
            insercaoDiretaIntervalo(lista, esq, dir);
            return;
        }

        int i = esq;
        int j = dir;
        Emprestimo pivo = lista[(i + j) / 2];

        do {
            while (lista[i].compararChaveCompleta(pivo) < 0) {
                i++;
            }
            while (lista[j].compararChaveCompleta(pivo) > 0) {
                j--;
            }
            if (i <= j) {
                Emprestimo temp = lista[i];
                lista[i] = lista[j];
                lista[j] = temp;
                i++;
                j--;
            }
        } while (i <= j);

        if (esq < j) {
            ordenaQuickHibrido(lista, esq, j);
        }
        if (dir > i) {
            ordenaQuickHibrido(lista, i, dir);
        }
    }

    private static void insercaoDiretaIntervalo(Emprestimo[] lista, int esq, int dir) {
        for (int i = esq + 1; i <= dir; i++) {
            Emprestimo temp = lista[i];
            int j = i - 1;
            while ((j >= esq) && (lista[j].compararChaveCompleta(temp) > 0)) {
                lista[j + 1] = lista[j];
                j--;
            }
            lista[j + 1] = temp;
        }
    }
}