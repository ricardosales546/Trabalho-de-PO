import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    // Define o padrão brasileiro (dia/mês/ano) para formatar e ler datas
    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Atributos private final para não serem modificados após a criação do objeto
    private final int codigoEmprestimo;
    private final String nomeUsuario;
    private final String tituloLivro;
    private final String autor;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataDevolucao;

    // Construtor de Emprestimo
    public Emprestimo(int codigoEmprestimo, String nomeUsuario, String tituloLivro,
                      String autor, LocalDate dataEmprestimo, LocalDate dataDevolucao) {
        this.codigoEmprestimo = codigoEmprestimo;
        this.nomeUsuario = nomeUsuario;
        this.tituloLivro = tituloLivro;
        this.autor = autor;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    // Apenas getters, pois os atributos são final e não são alterados depois de criados
    public int getCodigoEmprestimo() {
        return codigoEmprestimo;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public String getAutor() {
        return autor;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    // Ordenação: chave secundária (nomeUsuario) e desempate pela chave primária (codigoEmprestimo)
    public int compararChaveCompleta(Emprestimo outro) {
        int cmpNome = this.nomeUsuario.compareToIgnoreCase(outro.nomeUsuario);
        if (cmpNome != 0) {
            return cmpNome;
        }
        return Integer.compare(this.codigoEmprestimo, outro.codigoEmprestimo);
    }

    // Pesquisa pela chave secundária (nomeUsuario)
    public int compararNome(String nome) {
        return this.nomeUsuario.compareToIgnoreCase(nome);
    }

    // Formata o registro no padrão delimitado por ponto e vírgula para os arquivos ordenados
    public String toLinhaArquivo() {
        return codigoEmprestimo + ";" + nomeUsuario + ";" + tituloLivro + ";" + autor + ";"
                + dataEmprestimo.format(FORMATO_DATA) + ";" + dataDevolucao.format(FORMATO_DATA);
    }

    // Formata os campos de um empréstimo para exibição no arquivo de resultado da pesquisa
    public String toDetalhePesquisa() {
        return "Empréstimo: " + codigoEmprestimo + "\n"
                + "Livro: " + tituloLivro + "\n"
                + "Autor: " + autor + "\n"
                + "Data do empréstimo: " + dataEmprestimo.format(FORMATO_DATA) + "\n"
                + "Data de devolução: " + dataDevolucao.format(FORMATO_DATA) + "\n";
    }
}
