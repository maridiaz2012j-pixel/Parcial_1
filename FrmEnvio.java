package vista;

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JScrollPane;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import modelos.Envio;
import modelos.EnvioTerrestre;
import modelos.EnvioAereo;
import modelos.EnvioMaritimo;
import servicios.EnvioServicio;

public class FrmEnvio extends JFrame {

    private JTable tabla;
    private JTextField txtCliente, txtCodigo, txtPeso, txtDistancia;
    private JComboBox<String> cmbTipo;

    public FrmEnvio() {

        setTitle("Envios");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(5,2));

        panel.add(new JLabel("Cliente"));
        txtCliente = new JTextField();
        panel.add(txtCliente);

        panel.add(new JLabel("Codigo"));
        txtCodigo = new JTextField();
        panel.add(txtCodigo);

        panel.add(new JLabel("Peso"));
        txtPeso = new JTextField();
        panel.add(txtPeso);

        panel.add(new JLabel("Distancia"));
        txtDistancia = new JTextField();
        panel.add(txtDistancia);

        panel.add(new JLabel("Tipo"));
        cmbTipo = new JComboBox<>(new String[]{"Terrestre","Aereo","Maritimo"});
        panel.add(cmbTipo);

        add(panel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel botones = new JPanel();

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");

        botones.add(btnAgregar);
        botones.add(btnEliminar);

        add(botones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> {

            String cliente = txtCliente.getText();
            String codigo = txtCodigo.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            double distancia = Double.parseDouble(txtDistancia.getText());

            Envio envio;

            if(cmbTipo.getSelectedIndex() == 0)
                envio = new EnvioTerrestre(cliente, codigo, peso, distancia);
            else if(cmbTipo.getSelectedIndex() == 1)
                envio = new EnvioAereo(cliente, codigo, peso, distancia);
            else
                envio = new EnvioMaritimo(cliente, codigo, peso, distancia);

            EnvioServicio.agregar(envio);
            EnvioServicio.mostrar(tabla);
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila >= 0) {
                EnvioServicio.eliminar(fila);
                EnvioServicio.mostrar(tabla);
            }
        });
    }
}
            
        

}
