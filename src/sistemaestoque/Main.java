package sistemaestoque;

public class Main {

    public static void main(String[] args) {

        GerenciadorEstoque.carregarDados();

        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });

    }

}
