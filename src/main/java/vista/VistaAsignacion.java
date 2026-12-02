/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author liz
 */

import modelo.Asignacion;
import modelo.Empleado;
import modelo.Proyecto;
import servicio.AsignacionServicioSQLite;
import servicio.EmpleadoServicioSQLite;
import servicio.ProyectoServicioSQLite;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VistaAsignacion extends JInternalFrame {

    private final AsignacionServicioSQLite servicioAsignacion
            = new AsignacionServicioSQLite();

    private final EmpleadoServicioSQLite servicioEmpleado
            = new EmpleadoServicioSQLite();

    private final ProyectoServicioSQLite servicioProyecto
            = new ProyectoServicioSQLite();

    private JTextField txtId;
    private JTextField txtHoras;

    private JComboBox<Empleado> cmbEmpleado;
    private JComboBox<Proyecto> cmbProyecto;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VistaAsignacion() {

        super("Gestión de Asignaciones - OrgaSys", true, true, true, true);

        setSize(900, 600);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);

        inicializarComponentes();
        cargarEmpleados();
        cargarProyectos();
        cargarAsignaciones();
    }

    // INICIALIZAR COMPONENTES

    private void inicializarComponentes() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // FORMULARIO

        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 8, 8));

        txtId = new JTextField();
        txtId.setEditable(false);

        cmbEmpleado = new JComboBox<>();
        cmbProyecto = new JComboBox<>();

        txtHoras = new JTextField();

        panelFormulario.add(new JLabel("ID de Asignación:"));
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Empleado:"));
        panelFormulario.add(cmbEmpleado);

        panelFormulario.add(new JLabel("Proyecto:"));
        panelFormulario.add(cmbProyecto);

        panelFormulario.add(new JLabel("Horas semanales:"));
        panelFormulario.add(txtHoras);

        // BOTONES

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

        // TABLA

        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Empleado",
                    "Proyecto",
                    "Horas Semanales"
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

        // AGREGAR PANELES

        panelPrincipal.add(panelFormulario, BorderLayout.NORTH);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        // EVENTOS

        btnRegistrar.addActionListener(e -> registrarAsignacion());
        btnActualizar.addActionListener(e -> actualizarAsignacion());
        btnEliminar.addActionListener(e -> eliminarAsignacion());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarAsignacion();
            }
        });

        // RENDERIZADOR DE EMPLEADOS

        cmbEmpleado.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista,
                    Object valor,
                    int indice,
                    boolean seleccionado,
                    boolean enfocado) {

                super.getListCellRendererComponent(
                        lista,
                        valor,
                        indice,
                        seleccionado,
                        enfocado
                );

                if (valor instanceof Empleado) {

                    Empleado empleado = (Empleado) valor;

                    setText(
                            empleado.getId()
                            + " - "
                            + empleado.getNombre()
                            + " "
                            + empleado.getApellido()
                    );
                }

                return this;
            }
        });

        // RENDERIZADOR DE PROYECTOS

        cmbProyecto.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista,
                    Object valor,
                    int indice,
                    boolean seleccionado,
                    boolean enfocado) {

                super.getListCellRendererComponent(
                        lista,
                        valor,
                        indice,
                        seleccionado,
                        enfocado
                );

                if (valor instanceof Proyecto) {

                    Proyecto proyecto = (Proyecto) valor;

                    setText(
                            proyecto.getId()
                            + " - "
                            + proyecto.getNombre()
                    );
                }

                return this;
            }
        });
    }

    // CARGAR EMPLEADOS

    private void cargarEmpleados() {

        cmbEmpleado.removeAllItems();

        List<Empleado> empleados = servicioEmpleado.listarEmpleados();

        for (Empleado empleado : empleados) {
            cmbEmpleado.addItem(empleado);
        }
    }

    // CARGAR PROYECTOS

    private void cargarProyectos() {

        cmbProyecto.removeAllItems();

        List<Proyecto> proyectos = servicioProyecto.listarProyectos();

        for (Proyecto proyecto : proyectos) {
            cmbProyecto.addItem(proyecto);
        }
    }

    // REGISTRAR ASIGNACIÓN

    private void registrarAsignacion() {

        try {

            Empleado empleado = (Empleado) cmbEmpleado.getSelectedItem();
            Proyecto proyecto = (Proyecto) cmbProyecto.getSelectedItem();

            if (empleado == null) {
                mostrarMensaje("Debe seleccionar un empleado.");
                return;
            }

            if (proyecto == null) {
                mostrarMensaje("Debe seleccionar un proyecto.");
                return;
            }

            double horas = Double.parseDouble(
                    txtHoras.getText().trim()
            );

            Asignacion asignacion = new Asignacion(
                    0,
                    empleado,
                    proyecto,
                    horas
            );

            servicioAsignacion.registrarAsignacion(asignacion);

            mostrarMensaje("Asignación registrada correctamente.");

            limpiarCampos();
            cargarAsignaciones();

        } catch (NumberFormatException ex) {

            mostrarError("Las horas deben ser un número válido.");

        } catch (Exception ex) {

            mostrarError(ex.getMessage());
        }
    }

    // ACTUALIZAR ASIGNACIÓN

    private void actualizarAsignacion() {

        try {

            if (txtId.getText().trim().isEmpty()) {

                mostrarMensaje("Seleccione una asignación de la tabla.");
                return;
            }

            int id = Integer.parseInt(txtId.getText().trim());

            Empleado empleado = (Empleado) cmbEmpleado.getSelectedItem();
            Proyecto proyecto = (Proyecto) cmbProyecto.getSelectedItem();

            if (empleado == null || proyecto == null) {

                mostrarMensaje(
                        "Debe seleccionar un empleado y un proyecto."
                );

                return;
            }

            double horas = Double.parseDouble(
                    txtHoras.getText().trim()
            );

            Asignacion asignacion = new Asignacion(
                    id,
                    empleado,
                    proyecto,
                    horas
            );

            servicioAsignacion.actualizarAsignacion(asignacion);

            mostrarMensaje("Asignación actualizada correctamente.");

            limpiarCampos();
            cargarAsignaciones();

        } catch (NumberFormatException ex) {

            mostrarError("Las horas deben ser un número válido.");

        } catch (Exception ex) {

            mostrarError(ex.getMessage());
        }
    }

    // ELIMINAR ASIGNACIÓN

    private void eliminarAsignacion() {

        if (txtId.getText().trim().isEmpty()) {

            mostrarMensaje("Seleccione una asignación de la tabla.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar esta asignación?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {

            try {

                int id = Integer.parseInt(txtId.getText().trim());

                servicioAsignacion.eliminarAsignacion(id);

                mostrarMensaje("Asignación eliminada correctamente.");

                limpiarCampos();
                cargarAsignaciones();

            } catch (Exception ex) {

                mostrarError(ex.getMessage());
            }
        }
    }

    // CARGAR ASIGNACIONES EN LA TABLA

    private void cargarAsignaciones() {

        modeloTabla.setRowCount(0);

        List<Asignacion> asignaciones
                = servicioAsignacion.listarAsignaciones();

        for (Asignacion asignacion : asignaciones) {

            Empleado empleado = asignacion.getEmpleado();
            Proyecto proyecto = asignacion.getProyecto();

            String nombreEmpleado
                    = empleado.getNombre() + " " + empleado.getApellido();

            String nombreProyecto
                    = proyecto.getNombre();

            modeloTabla.addRow(new Object[]{
                asignacion.getId(),
                nombreEmpleado,
                nombreProyecto,
                asignacion.getHorasSemanales()
            });
        }
    }

    // SELECCIONAR ASIGNACIÓN DE LA TABLA

    private void seleccionarAsignacion() {

        int fila = tabla.getSelectedRow();

        if (fila >= 0) {

            int id = Integer.parseInt(
                    modeloTabla.getValueAt(fila, 0).toString()
            );

            try {

                Asignacion asignacion
                        = servicioAsignacion.buscarAsignacion(id);

                txtId.setText(String.valueOf(asignacion.getId()));

                seleccionarEmpleadoPorId(
                        asignacion.getEmpleado().getId()
                );

                seleccionarProyectoPorId(
                        asignacion.getProyecto().getId()
                );

                txtHoras.setText(
                        String.valueOf(asignacion.getHorasSemanales())
                );

            } catch (Exception ex) {

                mostrarError(
                        "Error al seleccionar la asignación: "
                        + ex.getMessage()
                );
            }
        }
    }

    // SELECCIONAR EMPLEADO POR ID

    private void seleccionarEmpleadoPorId(int empleadoId) {

        for (int i = 0; i < cmbEmpleado.getItemCount(); i++) {

            Empleado empleado = cmbEmpleado.getItemAt(i);

            if (empleado != null
                    && empleado.getId() == empleadoId) {

                cmbEmpleado.setSelectedIndex(i);
                return;
            }
        }
    }

    // SELECCIONAR PROYECTO POR ID

    private void seleccionarProyectoPorId(int proyectoId) {

        for (int i = 0; i < cmbProyecto.getItemCount(); i++) {

            Proyecto proyecto = cmbProyecto.getItemAt(i);

            if (proyecto != null
                    && proyecto.getId() == proyectoId) {

                cmbProyecto.setSelectedIndex(i);
                return;
            }
        }
    }

    // LIMPIAR FORMULARIO

    private void limpiarCampos() {

        txtId.setText("");
        txtHoras.setText("");

        if (cmbEmpleado.getItemCount() > 0) {
            cmbEmpleado.setSelectedIndex(0);
        }

        if (cmbProyecto.getItemCount() > 0) {
            cmbProyecto.setSelectedIndex(0);
        }

        tabla.clearSelection();
    }

    // MOSTRAR MENSAJES

    private void mostrarMensaje(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "OrgaSys",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // MOSTRAR ERRORES

    private void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
