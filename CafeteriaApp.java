import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CafeteriaApp extends JFrame {

    private final JComboBox<String> comboTipo =
            new JComboBox<>(new String[]{"Espresso", "Americano", "Latte", "Capuccino"});
    private final JComboBox<String> comboTamano =
            new JComboBox<>(new String[]{"Pequeno", "Mediano", "Grande"});
    private final JComboBox<String> comboLeche =
            new JComboBox<>(new String[]{"Entera", "Deslactosada", "Almendra", "Sin leche"});

    private final JLabel lblPedidoActual = new JLabel("Pedido actual: (ninguno todavia)");

    private final DefaultListModel<Coffee> modeloFavoritos = new DefaultListModel<>();
    private final JList<Coffee> listaFavoritos = new JList<>(modeloFavoritos);

    private final JTextArea areaHistorial = new JTextArea(8, 30);

    private Coffee pedidoActual;

    public CafeteriaApp() {
        super("Cafeteria - Builder & Prototype");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(crearPanelArmado(), BorderLayout.WEST);
        add(crearPanelFavoritos(), BorderLayout.CENTER);
        add(crearPanelHistorial(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelArmado() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Armar pedido"));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Tipo de cafe:"));
        panel.add(comboTipo);
        panel.add(Box.createVerticalStrut(8));

        panel.add(new JLabel("Tamano:"));
        panel.add(comboTamano);
        panel.add(Box.createVerticalStrut(8));

        panel.add(new JLabel("Leche:"));
        panel.add(comboLeche);
        panel.add(Box.createVerticalStrut(12));

        JButton btnArmar = new JButton("Armar Cafe (Builder)");
        btnArmar.addActionListener(this::armarCafe);
        panel.add(btnArmar);
        panel.add(Box.createVerticalStrut(8));

        JButton btnGuardarFavorito = new JButton("Guardar como Favorito");
        btnGuardarFavorito.addActionListener(this::guardarFavorito);
        panel.add(btnGuardarFavorito);
        panel.add(Box.createVerticalStrut(8));

        JButton btnConfirmar = new JButton("Confirmar Pedido");
        btnConfirmar.addActionListener(this::confirmarPedido);
        panel.add(btnConfirmar);
        panel.add(Box.createVerticalStrut(12));

        lblPedidoActual.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        panel.add(lblPedidoActual);

        panel.setPreferredSize(new Dimension(260, 400));
        return panel;
    }

    private JPanel crearPanelFavoritos() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Favoritos guardados (Prototype)"));

        panel.add(new JScrollPane(listaFavoritos), BorderLayout.CENTER);

        JButton btnPedirFavorito = new JButton("Pedir este Favorito (Clonar)");
        btnPedirFavorito.addActionListener(this::pedirFavorito);
        panel.add(btnPedirFavorito, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelHistorial() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Historial de pedidos confirmados"));

        areaHistorial.setEditable(false);
        panel.add(new JScrollPane(areaHistorial), BorderLayout.CENTER);

        return panel;
    }

    private void armarCafe(ActionEvent e) {
        pedidoActual = new CoffeeBuilder()
                .setTipo((String) comboTipo.getSelectedItem())
                .setTamano((String) comboTamano.getSelectedItem())
                .setLeche((String) comboLeche.getSelectedItem())
                .build();

        lblPedidoActual.setText("<html>Pedido actual:<br>" + pedidoActual + "</html>");
    }

    private void guardarFavorito(ActionEvent e) {
        if (pedidoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero arma un cafe antes de guardarlo.");
            return;
        }
        Coffee copia = pedidoActual.clone();
        modeloFavoritos.addElement(copia);
    }

    private void pedirFavorito(ActionEvent e) {
        Coffee seleccionado = listaFavoritos.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un favorito de la lista.");
            return;
        }

        Coffee clon = seleccionado.clone();
        pedidoActual = clon;

        comboTipo.setSelectedItem(clon.getTipo());
        comboTamano.setSelectedItem(clon.getTamano());
        comboLeche.setSelectedItem(clon.getLeche());

        lblPedidoActual.setText("<html>Pedido actual (clonado):<br>" + pedidoActual + "</html>");
    }

    private void confirmarPedido(ActionEvent e) {
        if (pedidoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero arma o clona un cafe.");
            return;
        }
        areaHistorial.append("- " + pedidoActual + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CafeteriaApp().setVisible(true));
    }
}
