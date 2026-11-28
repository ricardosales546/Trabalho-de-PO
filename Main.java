import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

// Classe principal responsavel por fazer os testes de ordenacao e pesquisa,
// medir os tempos de execucao e gerar os 72 arquivos de saida
public class Main {

    // Numero de repeticoes de cada procedimento para calcular a media de tempo
    private static final int REPETICOES = 5;

    // Nome do arquivo que contem os 400 nomes de usuarios para as consultas de pesquisa
    private static final String ARQUIVO_NOMES_PESQUISA = "nomes.txt";

    // Lista dos 12 arquivos de entrada (4 tamanhos x 3 disposicoes: alea, inv e ord)
    private static final String[] ARQUIVOS_ENTRADA = {
        "emprestimo1000alea.txt", "emprestimo1000inv.txt", "emprestimo1000ord.txt",
        "emprestimo5000alea.txt", "emprestimo5000inv.txt", "emprestimo5000ord.txt",
        "emprestimo10000alea.txt", "emprestimo10000inv.txt", "emprestimo10000ord.txt",
        "emprestimo50000alea.txt", "emprestimo50000inv.txt", "emprestimo50000ord.txt"
    };

    public static void main(String[] args) {
        // Carrega a lista de nomes para pesquisa uma unica vez antes de iniciar os testes
        ArrayList<String> nomesPesquisa = carregarNomesPesquisa(ARQUIVO_NOMES_PESQUISA);

        // Percorre cada um dos 12 arquivos de entrada
        for (String arquivoEntrada : ARQUIVOS_ENTRADA) {
            // Extrai o sufixo (ex.: "1000alea.txt") para nomear os 6 arquivos de saida correspondentes
            String sufixo = extrairSufixo(arquivoEntrada);

            // Executa os 3 metodos de ordenacao (chave secundaria: nomeUsuario; desempate: codigoEmprestimo)
            executarOrdenacao("Heapsort", arquivoEntrada, "heap" + sufixo, 1);
            executarOrdenacao("Quicksort", arquivoEntrada, "quick" + sufixo, 2);
            executarOrdenacao("Quicksort+Insercao", arquivoEntrada, "QuickIns" + sufixo, 3);

            // Executa as 3 estruturas de pesquisa pela chave secundaria (nomeUsuario)
            executarPesquisaABB(arquivoEntrada, "ABB" + sufixo, nomesPesquisa);
            executarPesquisaAVL(arquivoEntrada, "AVL" + sufixo, nomesPesquisa);
            executarPesquisaHash(arquivoEntrada, "Hash" + sufixo, nomesPesquisa);
        }
    }

    // Executa o algoritmo de ordenacao escolhido REPETICOES vezes, mede o tempo total
    // com System.nanoTime() e imprime no console a media em milissegundos por execucao.
    private static void executarOrdenacao(String nomeMetodo, String arquivoEntrada,
                                           String arquivoSaida, int metodo) {
        long inicio = System.nanoTime();

        for (int exec = 0; exec < REPETICOES; exec++) {
            // Recarrega os registros a cada rodada para que o estado inicial nao seja reaproveitado
            ArrayList<Emprestimo> lista = carregarEmprestimos(arquivoEntrada);
            Emprestimo[] vetor = lista.toArray(new Emprestimo[0]);

            // Seleciona o algoritmo conforme o codigo passado
            if (metodo == 1) {
                Ordenacao.heapsort(vetor);
            } else if (metodo == 2) {
                Ordenacao.quicksort(vetor);
            } else if (metodo == 3) {
                Ordenacao.quicksortComInsercao(vetor);
            }

            // Sobrescreve o arquivo de saida ao final de cada repeticao
            salvarOrdenacao(arquivoSaida, vetor);
        }

        long fim = System.nanoTime();
        double mediaMs = ((fim - inicio) / 1_000_000.0) / REPETICOES;
        System.out.printf("%-22s | %-24s | Média: %.4f ms%n", nomeMetodo, arquivoEntrada, mediaMs);
    }

    // Carrega os emprestimos, monta a ABB por nomeUsuario, aplica o balanceamento
    // e salva o resultado das consultas em 5 repeticoes, calculando o tempo medio.
    private static void executarPesquisaABB(String arquivoEntrada, String arquivoSaida,
                                           ArrayList<String> nomesPesquisa) {
        long inicio = System.nanoTime();

        for (int exec = 0; exec < REPETICOES; exec++) {
            ArrayList<Emprestimo> lista = carregarEmprestimos(arquivoEntrada);
            ArvoreABB abb = new ArvoreABB();
            for (int i = 0; i < lista.size(); i++) {
                abb.inserir(lista.get(i));
            }
            // Balanceia a arvore apos a carga (caminhamento central + insercao pelo meio)
            ArvoreABB abbBalanceada = abb.balancear();

            salvarResultadoPesquisa(arquivoSaida, nomesPesquisa, abbBalanceada, null, null, 1);
        }

        long fim = System.nanoTime();
        double mediaMs = ((fim - inicio) / 1_000_000.0) / REPETICOES;
        System.out.printf("%-22s | %-24s | Média: %.4f ms%n", "Pesquisa ABB", arquivoEntrada, mediaMs);
    }

    // Carrega os emprestimos, insere na arvore AVL (que se autobalanceia a cada insercao)
    // e grava os resultados das consultas em 5 repeticoes, calculando o tempo medio.
    private static void executarPesquisaAVL(String arquivoEntrada, String arquivoSaida,
                                           ArrayList<String> nomesPesquisa) {
        long inicio = System.nanoTime();

        for (int exec = 0; exec < REPETICOES; exec++) {
            ArrayList<Emprestimo> lista = carregarEmprestimos(arquivoEntrada);
            ArvoreAVL avl = new ArvoreAVL();
            for (int i = 0; i < lista.size(); i++) {
                avl.inserir(lista.get(i));
            }

            salvarResultadoPesquisa(arquivoSaida, nomesPesquisa, null, avl, null, 2);
        }

        long fim = System.nanoTime();
        double mediaMs = ((fim - inicio) / 1_000_000.0) / REPETICOES;
        System.out.printf("%-22s | %-24s | Média: %.4f ms%n", "Pesquisa AVL", arquivoEntrada, mediaMs);
    }

    // Carrega os emprestimos, insere na tabela hash encadeada de tamanho primo
    // e grava os resultados das consultas em 5 repeticoes, calculando o tempo medio.
    private static void executarPesquisaHash(String arquivoEntrada, String arquivoSaida,
                                            ArrayList<String> nomesPesquisa) {
        long inicio = System.nanoTime();

        for (int exec = 0; exec < REPETICOES; exec++) {
            ArrayList<Emprestimo> lista = carregarEmprestimos(arquivoEntrada);
            // Tamanho da tabela calculado para cada arquivo: primeiro primo >= quantidade de registros
            int tamanhoTabela = TabelaHashEncadeada.calcularTamanhoPrimo(lista.size());
            TabelaHashEncadeada hash = new TabelaHashEncadeada(tamanhoTabela);
            for (int i = 0; i < lista.size(); i++) {
                hash.inserir(lista.get(i));
            }

            salvarResultadoPesquisa(arquivoSaida, nomesPesquisa, null, null, hash, 3);
        }

        long fim = System.nanoTime();
        double mediaMs = ((fim - inicio) / 1_000_000.0) / REPETICOES;
        System.out.printf("%-22s | %-24s | Média: %.4f ms%n", "Pesquisa Hashing", arquivoEntrada, mediaMs);
    }

    // Le um arquivo de emprestimos separado por ";" e retorna a lista de objetos Emprestimo.
    private static ArrayList<Emprestimo> carregarEmprestimos(String caminho) {
        String caminhoResolvido = resolverCaminhoEntrada(caminho);
        ArrayList<Emprestimo> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoResolvido))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                // Ignora linhas em branco
                if (linha.isEmpty()) {
                    continue;
                }
                // Divide em ate 6 campos; ignora linhas incompletas ou malformadas
                String[] partes = linha.split(";", -1);
                if (partes.length < 6) {
                    continue;
                }
                int codigo = Integer.parseInt(partes[0].trim());
                String nome = partes[1].trim();
                String titulo = partes[2].trim();
                String autor = partes[3].trim();
                LocalDate dtEmp = LocalDate.parse(partes[4].trim(), Emprestimo.FORMATO_DATA);
                LocalDate dtDev = LocalDate.parse(partes[5].trim(), Emprestimo.FORMATO_DATA);

                lista.add(new Emprestimo(codigo, nome, titulo, autor, dtEmp, dtDev));
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo " + caminhoResolvido + ": " + e.getMessage());
        }
        return lista;
    }

    // Le o arquivo com os nomes a serem pesquisados, removendo espacos e linhas vazias.
    private static ArrayList<String> carregarNomesPesquisa(String caminho) {
        String caminhoResolvido = resolverCaminhoEntrada(caminho);
        ArrayList<String> nomes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoResolvido))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String nome = linha.trim();
                if (!nome.isEmpty()) {
                    nomes.add(nome);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo de nomes " + caminhoResolvido + ": " + e.getMessage());
        }
        return nomes;
    }

    // Procura o arquivo de entrada nas pastas esperadas do projeto antes de usar o caminho direto
    private static String resolverCaminhoEntrada(String nomeArquivo) {
        String[] diretoriosBase = {
            "arquivos de teste",
            "Trabalho-de-PO" + File.separator + "arquivos de teste"
        };
        for (String dir : diretoriosBase) {
            File candidato = new File(dir, nomeArquivo);
            if (candidato.isFile()) {
                return candidato.getPath();
            }
        }
        return nomeArquivo;
    }

    // Grava o vetor ja ordenado no arquivo de saida, uma linha por emprestimo
    private static void salvarOrdenacao(String arquivoSaida, Emprestimo[] vetor) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivoSaida))) {
            for (int i = 0; i < vetor.length; i++) {
                bw.write(vetor[i].toLinhaArquivo());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao gravar " + arquivoSaida + ": " + e.getMessage());
        }
    }

    // Consulta cada nome na estrutura selecionada (1 = ABB, 2 = AVL, 3 = Hash)
    // e escreve os emprestimos encontrados (ou a mensagem de ausencia) e o total.
    private static void salvarResultadoPesquisa(String arquivoSaida, ArrayList<String> nomesPesquisa,
                                                ArvoreABB abb, ArvoreAVL avl,
                                                TabelaHashEncadeada hash, int tipoEstrutura) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivoSaida))) {
            for (int i = 0; i < nomesPesquisa.size(); i++) {
                String nome = nomesPesquisa.get(i);
                ArrayList<Emprestimo> encontrados;

                if (tipoEstrutura == 1) {
                    encontrados = abb.buscarEmprestimosPorNome(nome);
                } else if (tipoEstrutura == 2) {
                    encontrados = avl.buscarEmprestimosPorNome(nome);
                } else {
                    encontrados = hash.buscarEmprestimosPorNome(nome);
                }

                bw.write("NOME: " + nome);
                bw.newLine();

                if (encontrados == null || encontrados.isEmpty()) {
                    bw.write("NÃO POSSUI EMPRÉSTIMOS");
                    bw.newLine();
                } else {
                    for (int j = 0; j < encontrados.size(); j++) {
                        bw.write(encontrados.get(j).toDetalhePesquisa());
                    }
                    bw.write("TOTAL: " + encontrados.size() + " empréstimos");
                    bw.newLine();
                }
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao gravar " + arquivoSaida + ": " + e.getMessage());
        }
    }

    // Remove o prefixo "emprestimo" para gerar o sufixo dos arquivos de saida
    private static String extrairSufixo(String nomeArquivo) {
        String prefixo = "emprestimo";
        if (nomeArquivo.startsWith(prefixo)) {
            return nomeArquivo.substring(prefixo.length());
        }
        return nomeArquivo;
    }
}
