package sistemaestoque;
import java.util.ArrayList;
import java.io.*;

public class GerenciadorEstoque {

    private static final ArrayList<Produto> produtos = new ArrayList<>();
    private static final ArrayList<Movimentacao> movimentacoes = new ArrayList<>();

    public static ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public static ArrayList<Movimentacao> getMovimentacoes() {
        return movimentacoes;
    }

    // SALVAR PRODUTOS
    public static void salvarProdutos() {

        try (PrintWriter gravador = new PrintWriter(
                new FileWriter("produtos.txt"))) {

            for (Produto produto : produtos) {

                gravador.println(
                    produto.getCodigo() + "|" +
                    produto.getNome() + "|" +
                    produto.getCategoria() + "|" +
                    produto.getQuantidade() + "|" +
                    produto.getPrecoCompra() + "|" +
                    produto.getPrecoVenda() + "|" +
                    produto.getEstoqueMinimo() + "|" +
                    produto.getObservacoes()
                );
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar produtos: " + e.getMessage());
        }
    }

    // CARREGAR PRODUTOS
    public static void carregarProdutos() {

        File arquivo = new File("produtos.txt");

        if (!arquivo.exists()) {
            return;
        }

        produtos.clear();

        try (BufferedReader leitor = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split("\\|", -1);

                Produto produto = new Produto(
                    dados[0],
                    dados[1],
                    dados[2],
                    Integer.parseInt(dados[3]),
                    Double.parseDouble(dados[4]),
                    Double.parseDouble(dados[5]),
                    Integer.parseInt(dados[6]),
                    dados[7]
                );

                produtos.add(produto);
            }

        } catch (Exception e) {
            System.out.println("Erro ao carregar produtos: " + e.getMessage());
        }
    }

    // SALVAR MOVIMENTAÇÕES
    public static void salvarMovimentacoes() {

        try (PrintWriter gravador = new PrintWriter(
                new FileWriter("movimentacoes.txt"))) {

            for (Movimentacao movimentacao : movimentacoes) {

                gravador.println(
                    movimentacao.getCodigoProduto() + "|" +
                    movimentacao.getNomeProduto() + "|" +
                    movimentacao.getTipo() + "|" +
                    movimentacao.getQuantidade() + "|" +
                    movimentacao.getData() + "|" +
                    movimentacao.getHorario() + "|" +
                    movimentacao.getMotivo()
                );
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar movimentações: " + e.getMessage());
        }
    }

    // CARREGAR MOVIMENTAÇÕES
    public static void carregarMovimentacoes() {

        File arquivo = new File("movimentacoes.txt");

        if (!arquivo.exists()) {
            return;
        }

        movimentacoes.clear();

        try (BufferedReader leitor = new BufferedReader(
                new FileReader(arquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split("\\|", -1);

                Movimentacao movimentacao = new Movimentacao(
                    dados[0],
                    dados[1],
                    dados[2],
                    Integer.parseInt(dados[3]),
                    dados[4],
                    dados[5],
                    dados[6]
                );

                movimentacoes.add(movimentacao);
            }

        } catch (Exception e) {
            System.out.println("Erro ao carregar movimentações: " + e.getMessage());
        }
    }
    // CARREGAR TODOS OS DADOS DO SISTEMA
public static void carregarDados() {

    carregarProdutos();

    carregarMovimentacoes();

}
}
