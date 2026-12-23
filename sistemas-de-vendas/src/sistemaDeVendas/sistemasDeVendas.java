package sistemaDeVendas;

import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

public class sistemasDeVendas {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createWindow().setVisible(true));
    }

    static JFrame createWindow() {
        JFrame window = new JFrame("Sistema de Vendas");
        window.setSize(900, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new FlowLayout());
        window.setJMenuBar(createMenuBar());
        return window;
    }

    static JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(menu("Produtos", "Novo Produto", "Editar Produto", "Excluir Produto"));
        menuBar.add(menu("Clientes", "Novo Cliente", "Visualizar Cliente"));
        menuBar.add(menu("Vendas", "Histórico de Vendas", "Dashboard de Vendas"));
        menuBar.add(menu("Relatórios", "Relatório de Vendas", "Relatório de Clientes"));
        menuBar.add(menu("Configurações", "Configurações Gerais", "Configurações de Usuário"));
        menuBar.add(menu("Ajuda", "Documentação", "Suporte"));
        return menuBar;
    }

    private static JMenu menu(String title, String... items) {
        JMenu menu = new JMenu(title);
        for (String item : items) {
            menu.add(new JMenuItem(item));
        }
        return menu;
    }
}
