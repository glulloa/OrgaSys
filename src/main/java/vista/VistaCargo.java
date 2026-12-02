/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author liz
 */

import controlador.CargoControlador;
import modelo.Cargo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaCargo extends JInternalFrame {

    private CargoControlador controlador;

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtSalarioBase;

    private JTable tablaCargos;
    private DefaultTableModel modeloTabla;

    private JButton btnRegistrar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    public VistaCargo() {

        super("OrgaSys - Gestión de Cargos", true, true, true, true);

        controlador = new CargoControlador();

        setSize(800, 550);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);

        crearComponentes();
        cargarCargos();
    }

    // =========================================================
    // CREAR COMPONENTES
    // =========================================================

    private void crearComponentes() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Título
        JLabel lblTitulo = new JLabel(
                "Gestión de Cargos",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));

        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Datos del Cargo")
        );

        panelFormulario.add(new JLabel("ID:"));

        txtId = new JTextField();
        txtId.setEditable(false);
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Salario Base:"));

        txtSalarioBase = new JTextField();
        panelFormulario.add(txtSalarioBase);

        // Tabla
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Salario Base"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaCargos = new JTable(modeloTabla);

        tablaCargos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaCargos);

        // Panel central
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));

        panelCentro.add(panelFormulario, BorderLayout.NORTH);
        panelCentro.add(scrollTabla, BorderLayout.CENTER);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // Botones
        panelBotones = new JPanel(new FlowLayout());

        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Eventos
        btnRegistrar.addActionListener(e -> registrarCargo());
        btnActualizar.addActionListener(e -> actualizarCargo());
        btnEliminar.addActionListener(e -> eliminarCargo());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        tablaCargos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarCargo();
            }
        });

        setContentPane(panelPrincipal);
    }

    private JPanel panelBotones;

    // =========================================================
    // CARGAR CARGOS
    // =========================================================

    private void cargarCargos() {

        modeloTabla.setRowCount(0);

        try {

            for (Cargo cargo : controlador.listarCargos()) {

                modeloTabla.addRow(new Object[]{
                    cargo.getId(),
                    cargo.getNombre(),
                    cargo.getSalarioBase()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar cargos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // REGISTRAR
    // =========================================================

    private void registrarCargo() {

        try {

            String nombre = txtNombre.getText().trim();

            double salario = Double.parseDouble(
                    txtSalarioBase.getText().trim()
            );

            Cargo cargo = new Cargo(0, nombre, salario);

            controlador.registrarCargo(cargo);

            JOptionPane.showMessageDialog(
                    this,
                    "Cargo registrado correctamente."
            );

            cargarCargos();
            limpiarCampos();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El salario base debe ser un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // ACTUALIZAR
    // =========================================================

    private void actualizarCargo() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un cargo de la tabla."
                );

                return;
            }

            int id = Integer.parseInt(txtId.getText());

            String nombre = txtNombre.getText().trim();

            double salario = Double.parseDouble(
                    txtSalarioBase.getText().trim()
            );

            Cargo cargo = new Cargo(id, nombre, salario);

            controlador.actualizarCargo(cargo);

            JOptionPane.showMessageDialog(
                    this,
                    "Cargo actualizado correctamente."
            );

            cargarCargos();
            limpiarCampos();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El salario base debe ser un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // ELIMINAR
    // =========================================================

    private void eliminarCargo() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un cargo de la tabla."
                );

                return;
            }

            int id = Integer.parseInt(txtId.getText());

            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Seguro que deseas eliminar este cargo?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                controlador.eliminarCargo(id);

                JOptionPane.showMessageDialog(
                        this,
                        "Cargo eliminado correctamente."
                );

                cargarCargos();
                limpiarCampos();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // SELECCIONAR CARGO
    // =========================================================

    private void seleccionarCargo() {

        int fila = tablaCargos.getSelectedRow();

        if (fila >= 0) {

            txtId.setText(
                    modeloTabla.getValueAt(fila, 0).toString()
            );

            txtNombre.setText(
                    modeloTabla.getValueAt(fila, 1).toString()
            );

            txtSalarioBase.setText(
                    modeloTabla.getValueAt(fila, 2).toString()
            );
        }
    }

    // =========================================================
    // LIMPIAR CAMPOS
    // =========================================================

    private void limpiarCampos() {

        txtId.setText("");
        txtNombre.setText("");
        txtSalarioBase.setText("");

        tablaCargos.clearSelection();

        txtNombre.requestFocus();
    }
}