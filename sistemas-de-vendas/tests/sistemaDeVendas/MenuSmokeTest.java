package sistemaDeVendas;

import java.awt.FlowLayout;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.SwingUtilities;

public class MenuSmokeTest {
    private static int checks;

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JMenuBar bar = sistemasDeVendas.createMenuBar();
            check(bar.getMenuCount() == 6, "Quantidade de menus");
            verifyMenu(bar, 0, "Produtos", "Novo Produto", "Editar Produto", "Excluir Produto");
            verifyMenu(bar, 1, "Clientes", "Novo Cliente", "Visualizar Cliente");
            verifyMenu(bar, 2, "Vendas", "Histórico de Vendas", "Dashboard de Vendas");
            verifyMenu(bar, 3, "Relatórios", "Relatório de Vendas", "Relatório de Clientes");
            verifyMenu(bar, 4, "Configurações", "Configurações Gerais", "Configurações de Usuário");
            verifyMenu(bar, 5, "Ajuda", "Documentação", "Suporte");
            if (!GraphicsEnvironment.isHeadless()) {
                JFrame window = sistemasDeVendas.createWindow();
                try {
                    check("Sistema de Vendas".equals(window.getTitle()), "Título da janela");
                    check(window.getWidth() == 900 && window.getHeight() == 600, "Dimensões");
                    check(window.getDefaultCloseOperation() == JFrame.EXIT_ON_CLOSE, "Fechamento");
                    check(window.getContentPane().getLayout() instanceof FlowLayout, "Layout");
                    check(window.getJMenuBar().getMenuCount() == 6, "Menus na janela");
                    window.setVisible(true);
                    check(window.isShowing(), "Janela visível");
                } finally {
                    window.dispose();
                }
            } else {
                System.out.println("Modo headless: testes de janela não executados.");
            }
            System.out.println("Verificações aprovadas: " + checks);
        });
    }

    private static void verifyMenu(JMenuBar bar, int index, String title, String... items) {
        JMenu menu = bar.getMenu(index);
        check(title.equals(menu.getText()), "Título: " + title);
        check(menu.getItemCount() == items.length, "Quantidade: " + title);
        for (int i = 0; i < items.length; i++) {
            check(items[i].equals(menu.getItem(i).getText()), "Item: " + items[i]);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        checks++;
    }
}
