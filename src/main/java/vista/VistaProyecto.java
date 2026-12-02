/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author liz
 */

import modelo.Proyecto;
import servicio.ProyectoServicioSQLite;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class VistaProyecto extends JInternalFrame {

    private final ProyectoServicioSQLite servicio = new ProyectoServicioSQLite();

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPresupuesto;
    private JTextField txtInicio;
    private JTextField txtFin;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VistaProyecto() {

        super("Gestión de Proyectos - OrgaSys", true, true, true, true);

        setSize(850, 550);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);

        inicializarComponentes();
        cargarProyectos();
    }

    private void inicializarComponentes() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // PANEL DEL FORMULARIO

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 8, 8));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtNombre = new JTextField();
        txtPresupuesto = new JTextField();
        txtInicio = new JTextField();
        txtFin = new JTextField();

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Presupuesto:"));
        panelFormulario.add(txtPresupuesto);

        panelFormulario.add(new JLabel("Fecha Inicio (AAAA-MM-DD):"));
        panelFormulario.add(txtInicio);

        panelFormulario.add(new JLabel("Fecha Fin (AAAA-MM-DD):"));
        panelFormulario.add(txtFin);

        // PANEL DE BOTONES

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        // TABLA DE PROYECTOS

        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Nombre",
                    "Presupuesto",
                    "Fecha Inicio",
                    "Fecha Fin"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);

        JScrollPane scrollTabla = new JScrollPane(tabla);

        // AGREGAR COMPONENTES

        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        // EVENTOS DE LOS BOTONES

        btnRegistrar.addActionListener(e -> registrarProyecto());
        btnActualizar.addActionListener(e -> actualizarProyecto());
        btnEliminar.addActionListener(e -> eliminarProyecto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        // EVENTO DE SELECCIÓN DE TABLA

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarProyecto();
            }
        });
    }

    // REGISTRAR PROYECTO

    private void registrarProyecto() {

        try {

            String nombre = txtNombre.getText().trim();

            double presupuesto = Double.parseDouble(
                    txtPresupuesto.getText().trim()
            );

            LocalDate inicio = LocalDate.parse(
                    txtInicio.getText().trim()
            );

            LocalDate fin = LocalDate.parse(
                    txtFin.getText().trim()
            );

            Proyecto proyecto = new Proyecto(
                    0,
                    nombre,
                    presupuesto,
                    inicio,
                    fin
            );

            servicio.registrarProyecto(proyecto);

            JOptionPane.showMessageDialog(
                    this,
                    "Proyecto registrado correctamente."
            );

            limpiarCampos();
            cargarProyectos();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "El presupuesto debe ser un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ACTUALIZAR PROYECTO

    private void actualizarProyecto() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un proyecto de la tabla."
                );

                return;
            }

            int id = Integer.parseInt(txtId.getText().trim());

            String nombre = txtNombre.getText().trim();

            double presupuesto = Double.parseDouble(
                    txtPresupuesto.getText().trim()
            );

            LocalDate inicio = LocalDate.parse(
                    txtInicio.getText().trim()
            );

            LocalDate fin = LocalDate.parse(
                    txtFin.getText().trim()
            );

            Proyecto proyecto = new Proyecto(
                    id,
                    nombre,
                    presupuesto,
                    inicio,
                    fin
            );

            servicio.actualizarProyecto(proyecto);

            JOptionPane.showMessageDialog(
                    this,
                    "Proyecto actualizado correctamente."
            );

            limpiarCampos();
            cargarProyectos();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Verifica que el presupuesto sea válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ELIMINAR PROYECTO

    private void eliminarProyecto() {

        if (txtId.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un proyecto de la tabla."
            );

            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de eliminar este proyecto?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {

            try {

                int id = Integer.parseInt(
                        txtId.getText().trim()
                );

                servicio.eliminarProyecto(id);

                JOptionPane.showMessageDialog(
                        this,
                        "Proyecto eliminado correctamente."
                );

                limpiarCampos();
                cargarProyectos();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // CARGAR PROYECTOS EN LA TABLA

    private void cargarProyectos() {

        modeloTabla.setRowCount(0);

        List<Proyecto> proyectos = servicio.listarProyectos();

        for (Proyecto proyecto : proyectos) {

            modeloTabla.addRow(new Object[]{
                proyecto.getId(),
                proyecto.getNombre(),
                proyecto.getPresupuesto(),
                proyecto.getInicio(),
                proyecto.getFin()
            });
        }
    }

    // SELECCIONAR PROYECTO DE LA TABLA

    private void seleccionarProyecto() {

        int fila = tabla.getSelectedRow();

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

            txtInicio.setText(
                    modeloTabla.getValueAt(fila, 3).toString()
            );

            txtFin.setText(
                    modeloTabla.getValueAt(fila, 4).toString()
            );
        }
    }

    // LIMPIAR FORMULARIO

    private void limpiarCampos() {

        txtId.setText("");
        txtNombre.setText("");
        txtPresupuesto.setText("");
        txtInicio.setText("");
        txtFin.setText("");

        tabla.clearSelection();
    }
}
