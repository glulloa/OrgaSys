/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author liz
 */

import controlador.DepartamentoControlador;
import modelo.Departamento;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaDepartamento extends JInternalFrame {

    private DepartamentoControlador controlador;

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPresupuesto;

    private JTable tablaDepartamentos;
    private DefaultTableModel modeloTabla;

    private JButton btnRegistrar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    public VistaDepartamento() {

        super("OrgaSys - Gestión de Departamentos", true, true, true, true);

        controlador = new DepartamentoControlador();

        setSize(800, 550);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);

        crearComponentes();
        cargarDepartamentos();
    }

    private void crearComponentes() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Título
        JLabel lblTitulo = new JLabel(
                "Gestión de Departamentos",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));

        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // Formulario
        JPanel panelFormulario = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder(
                        "Datos del Departamento"
                )
        );

        panelFormulario.add(new JLabel("ID:"));

        txtId = new JTextField();
        txtId.setEditable(false);
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Presupuesto:"));

        txtPresupuesto = new JTextField();
        panelFormulario.add(txtPresupuesto);

        // Tabla
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Presupuesto"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaDepartamentos = new JTable(modeloTabla);

        tablaDepartamentos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaDepartamentos);

        // Panel central
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));

        panelCentro.add(panelFormulario, BorderLayout.NORTH);
        panelCentro.add(scrollTabla, BorderLayout.CENTER);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout());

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
        btnRegistrar.addActionListener(e -> registrarDepartamento());
        btnActualizar.addActionListener(e -> actualizarDepartamento());
        btnEliminar.addActionListener(e -> eliminarDepartamento());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        tablaDepartamentos.getSelectionModel()
                .addListSelectionListener(e -> {
                    if (!e.getValueIsAdjusting()) {
                        seleccionarDepartamento();
                    }
                });

        setContentPane(panelPrincipal);
    }

    private void cargarDepartamentos() {

        modeloTabla.setRowCount(0);

        try {
            for (Departamento departamento
                    : controlador.listarDepartamentos()) {

                modeloTabla.addRow(new Object[]{
                    departamento.getId(),
                    departamento.getNombre(),
                    departamento.getPresupuesto()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar departamentos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void registrarDepartamento() {

        try {
            String nombre = txtNombre.getText().trim();

            double presupuesto = Double.parseDouble(
                    txtPresupuesto.getText().trim()
            );

            Departamento departamento = new Departamento(
                    0,
                    nombre,
                    presupuesto
            );

            controlador.registrarDepartamento(departamento);

            JOptionPane.showMessageDialog(
                    this,
                    "Departamento registrado correctamente."
            );

            cargarDepartamentos();
            limpiarCampos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "El presupuesto debe ser un número válido.",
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

    private void actualizarDepartamento() {

        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un departamento de la tabla."
                );
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            String nombre = txtNombre.getText().trim();

            double presupuesto = Double.parseDouble(
                    txtPresupuesto.getText().trim()
            );

            Departamento departamento = new Departamento(
                    id,
                    nombre,
                    presupuesto
            );

            controlador.actualizarDepartamento(departamento);

            JOptionPane.showMessageDialog(
                    this,
                    "Departamento actualizado correctamente."
            );

            cargarDepartamentos();
            limpiarCampos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "El presupuesto debe ser un número válido.",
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

    private void eliminarDepartamento() {

        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un departamento de la tabla."
                );
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Seguro que deseas eliminar este departamento?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                controlador.eliminarDepartamento(id);

                JOptionPane.showMessageDialog(
                        this,
                        "Departamento eliminado correctamente."
                );

                cargarDepartamentos();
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

    private void seleccionarDepartamento() {

        int fila = tablaDepartamentos.getSelectedRow();

        if (fila >= 0) {
            txtId.setText(
                    modeloTabla.getValueAt(fila, 0).toString()
            );

            txtNombre.setText(
                    modeloTabla.getValueAt(fila, 1).toString()
            );

            txtPresupuesto.setText(
                    modeloTabla.getValueAt(fila, 2).toString()
            );
        }
    }

    private void limpiarCampos() {

        txtId.setText("");
        txtNombre.setText("");
        txtPresupuesto.setText("");

        tablaDepartamentos.clearSelection();

        txtNombre.requestFocus();
    }
}
