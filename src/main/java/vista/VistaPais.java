/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author liz
 */

import dao.PaisDAO;
import modelo.Pais;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.beans.PropertyVetoException;

public class VistaPais extends JInternalFrame {

    private JTextField txtId;
    private JTextField txtCodigo;
    private JTextField txtNombre;

    private JTable tablaPaises;
    private DefaultTableModel modeloTabla;

    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnCargar;
    private JButton btnCerrar;

    private PaisDAO paisDAO;

    public VistaPais() {

        super("OrgaSys - Gestión de Países", true, true, true, true);

        paisDAO = new PaisDAO();

        configurarVentana();
        inicializarComponentes();
        cargarPaises();
    }

    private void configurarVentana() {

        setSize(750, 500);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setLocation(40, 40);
    }

    private void inicializarComponentes() {

        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Datos del País")
        );

        txtId = new JTextField();
        txtId.setEditable(false);

        txtCodigo = new JTextField();
        txtNombre = new JTextField();

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Código:"));
        panelFormulario.add(txtCodigo);

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Código", "Nombre"}, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaPaises = new JTable(modeloTabla);
        tablaPaises.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaPaises);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        btnCargar = new JButton("Cargar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCargar);
        panelBotones.add(btnCerrar);

        add(panelFormulario, BorderLayout.NORTH);
        add(scrollTabla, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Eventos de botones
        btnGuardar.addActionListener(e -> guardarPais());
        btnActualizar.addActionListener(e -> actualizarPais());
        btnEliminar.addActionListener(e -> eliminarPais());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnCargar.addActionListener(e -> cargarPaises());
        btnCerrar.addActionListener(e -> dispose());

        // Selección de un país en la tabla
        tablaPaises.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                seleccionarPais();
            }
        });
    }

    private void cargarPaises() {

        modeloTabla.setRowCount(0);

        try {

            for (Pais pais : paisDAO.listarTodos()) {

                modeloTabla.addRow(new Object[]{
                        pais.getId(),
                        pais.getCodigo(),
                        pais.getNombre()
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar países:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void seleccionarPais() {

        int fila = tablaPaises.getSelectedRow();

        if (fila >= 0) {

            txtId.setText(
                    modeloTabla.getValueAt(fila, 0).toString()
            );

            txtCodigo.setText(
                    modeloTabla.getValueAt(fila, 1).toString()
            );

            txtNombre.setText(
                    modeloTabla.getValueAt(fila, 2).toString()
            );
        }
    }

    private boolean validarCampos() {

        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar el código y el nombre del país.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (codigo.length() > 10) {

            JOptionPane.showMessageDialog(
                    this,
                    "El código no debe superar los 10 caracteres.",
                    "Código inválido",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        return true;
    }

    private void guardarPais() {

        if (!validarCampos()) {
            return;
        }

        try {

            Pais pais = new Pais(
                    0,
                    txtCodigo.getText().trim().toUpperCase(),
                    txtNombre.getText().trim()
            );

            paisDAO.insertar(pais);

            JOptionPane.showMessageDialog(
                    this,
                    "País guardado correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarPaises();
            limpiarFormulario();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al guardar el país:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void actualizarPais() {

        if (txtId.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un país de la tabla para actualizar.",
                    "Selección requerida",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validarCampos()) {
            return;
        }

        try {

            Pais pais = new Pais(
                    Integer.parseInt(txtId.getText()),
                    txtCodigo.getText().trim().toUpperCase(),
                    txtNombre.getText().trim()
            );

            boolean actualizado = paisDAO.actualizar(pais);

            if (actualizado) {

                JOptionPane.showMessageDialog(
                        this,
                        "País actualizado correctamente.",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                );

                cargarPaises();
                limpiarFormulario();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontró el país para actualizar.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al actualizar el país:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void eliminarPais() {

        if (txtId.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un país de la tabla para eliminar.",
                    "Selección requerida",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar este país?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(txtId.getText());

            boolean eliminado = paisDAO.eliminar(id);

            if (eliminado) {

                JOptionPane.showMessageDialog(
                        this,
                        "País eliminado correctamente.",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                );

                cargarPaises();
                limpiarFormulario();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontró el país para eliminar.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al eliminar el país:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarFormulario() {

        txtId.setText("");
        txtCodigo.setText("");
        txtNombre.setText("");

        tablaPaises.clearSelection();

        txtCodigo.requestFocus();
    }
}