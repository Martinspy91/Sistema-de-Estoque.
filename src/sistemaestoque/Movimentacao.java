package sistemaestoque;
public class Movimentacao {

    // Atributos
    private String codigoProduto;
    private String nomeProduto;
    private String tipo;
    private int quantidade;
    private String data;
    private String horario;
    private String motivo;

    // Construtor
    public Movimentacao(String codigoProduto, String nomeProduto,
            String tipo, int quantidade, String data,
            String horario, String motivo) {

        this.codigoProduto = codigoProduto;
        this.nomeProduto = nomeProduto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.data = data;
        this.horario = horario;
        this.motivo = motivo;
    }

    // Getters e Setters

    public String getCodigoProduto() {
        return codigoProduto;
    }

    public void setCodigoProduto(String codigoProduto) {
        this.codigoProduto = codigoProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

}
