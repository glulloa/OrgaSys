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
import dao.DepartamentoDAO;
import dao.CargoDAO;
import dao.ProyectoDAO;
import modelo.*;
import controlador.EmpleadoControlador;
import controlador.PlanillaAPIControlador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class VistaEmpleado extends JInternalFrame {

    private final EmpleadoControlador controlador = new EmpleadoControlador();
    private final PlanillaAPIControlador planillaAPIControlador = new PlanillaAPIControlador();

    private final PaisDAO paisDAO = new PaisDAO();
    private final DepartamentoDAO departamentoDAO = new DepartamentoDAO();
    private final CargoDAO cargoDAO = new CargoDAO();
    private final ProyectoDAO proyectoDAO = new ProyectoDAO();

    private JComboBox<Pais> cmbPais;
    private JComboBox<Departamento> cmbDepartamento;
    private JComboBox<Cargo> cmbCargo;
    private JComboBox<Proyecto> cmbProyecto;
    private JTextField txtHorasSemanales;
    private JComboBox<String> cmbTipoEmpleado;

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtIdentidad;

    private JTextField txtSalarioMensual;
    private JTextField txtTarifaHora;
    private JTextField txtHorasMensuales;
    private JTextField txtSalarioBase;
    private JTextField txtVentasMensuales;
    private JTextField txtPorcentajeComision;

    private JLabel lblSalarioCalculado;

    private JPanel panelDatosTipo;

    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;

    private int idSeleccionado = -1;

    public VistaEmpleado() {

        super("OrgaSys - Gestión de Empleados", true, true, true, true);

        setSize(1100, 750);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);

        crearInterfaz();
        cargarCombos();
        cargarEmpleados();
    }

    // =========================================================
    // CREAR INTERFAZ
    // =========================================================

    private void crearInterfaz() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel panelFormulario = new JPanel(new GridLayout(0, 2, 10, 10));

        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtIdentidad = new JTextField();

        cmbPais = new JComboBox<>();
        cmbDepartamento = new JComboBox<>();
        cmbCargo = new JComboBox<>();
        cmbProyecto = new JComboBox<>();
        cmbProyecto.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean enfocado) {
                super.getListCellRendererComponent(
                        lista, valor, indice, seleccionado, enfocado);
                if (valor == null) {
                    setText("Sin asignación inicial");
                } else if (valor instanceof Proyecto) {
                    setText(((Proyecto) valor).getNombre());
                }
                return this;
            }
        });
        txtHorasSemanales = new JTextField("1");

        cmbTipoEmpleado = new JComboBox<>(new String[]{
            "Permanente",
            "Por Hora",
            "Por Comisión"
        });

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellido:"));
        panelFormulario.add(txtApellido);

        panelFormulario.add(new JLabel("Identidad:"));
        panelFormulario.add(txtIdentidad);

        panelFormulario.add(new JLabel("País:"));
        panelFormulario.add(cmbPais);

        panelFormulario.add(new JLabel("Departamento:"));
        panelFormulario.add(cmbDepartamento);

        panelFormulario.add(new JLabel("Cargo:"));
        panelFormulario.add(cmbCargo);

        panelFormulario.add(new JLabel("Proyecto inicial (opcional):"));
        panelFormulario.add(cmbProyecto);

        panelFormulario.add(new JLabel("Horas semanales (si eliges proyecto):"));
        panelFormulario.add(txtHorasSemanales);

        panelFormulario.add(new JLabel("Tipo de empleado:"));
        panelFormulario.add(cmbTipoEmpleado);

        // Panel dinámico de datos salariales
        panelDatosTipo = new JPanel(new GridLayout(0, 2, 10, 10));
        panelDatosTipo.setBorder(
                BorderFactory.createTitledBorder("Datos salariales")
        );

        lblSalarioCalculado = new JLabel("Salario calculado: L. 0.00");

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));

        panelSuperior.add(panelFormulario, BorderLayout.NORTH);
        panelSuperior.add(panelDatosTipo, BorderLayout.CENTER);
        panelSuperior.add(lblSalarioCalculado, BorderLayout.SOUTH);

        cmbTipoEmpleado.addActionListener(e -> cambiarCamposTipo());

        // =====================================================
        // TABLA
        // =====================================================

        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Nombre",
                    "Apellido",
                    "Identidad",
                    "País",
                    "Departamento",
                    "Cargo",
                    "Tipo",
                    "Salario"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaEmpleados = new JTable(modelModeloTabla());
        tablaEmpleados.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tablaEmpleados.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarEmpleado();
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tablaEmpleados);

        // =====================================================
        // BOTONES
        // =====================================================

        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnRecargar = new JButton("Cargar");
        JButton btnCerrar = new JButton("Cerrar");
        JButton btnPlanillaDepartamento =
        new JButton("Planilla por Departamento");

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnRecargar);
        panelBotones.add(btnCerrar);
        panelBotones.add(btnPlanillaDepartamento);

        // Acciones de los botones
        btnGuardar.addActionListener(e -> guardarEmpleado());
        btnActualizar.addActionListener(e -> actualizarEmpleado());
        btnEliminar.addActionListener(e -> eliminarEmpleado());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnRecargar.addActionListener(e -> cargarEmpleados());
        btnPlanillaDepartamento.addActionListener(e -> mostrarPlanillaPorDepartamento());

        // Cerrar solamente esta ventana interna
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.add(panelBotones, BorderLayout.NORTH);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        cambiarCamposTipo();
    }

    private DefaultTableModel modelModeloTabla() {
        return modeloTabla;
    }

    // =========================================================
    // CAMPOS DINÁMICOS
    // =========================================================

    private void cambiarCamposTipo() {

        panelDatosTipo.removeAll();

        String tipo = (String) cmbTipoEmpleado.getSelectedItem();

        txtSalarioMensual = null;
        txtTarifaHora = null;
        txtHorasMensuales = null;
        txtSalarioBase = null;
        txtVentasMensuales = null;
        txtPorcentajeComision = null;

        if ("Permanente".equals(tipo)) {

            txtSalarioMensual = new JTextField();

            panelDatosTipo.add(new JLabel("Salario mensual:"));
            panelDatosTipo.add(txtSalarioMensual);

        } else if ("Por Hora".equals(tipo)) {

            txtTarifaHora = new JTextField();
            txtHorasMensuales = new JTextField();

            panelDatosTipo.add(new JLabel("Tarifa por hora:"));
            panelDatosTipo.add(txtTarifaHora);

            panelDatosTipo.add(new JLabel("Horas mensuales:"));
            panelDatosTipo.add(txtHorasMensuales);

        } else if ("Por Comisión".equals(tipo)) {

            txtSalarioBase = new JTextField();
            txtVentasMensuales = new JTextField();
            txtPorcentajeComision = new JTextField();

            panelDatosTipo.add(new JLabel("Salario base:"));
            panelDatosTipo.add(txtSalarioBase);

            panelDatosTipo.add(new JLabel("Ventas mensuales:"));
            panelDatosTipo.add(txtVentasMensuales);

            panelDatosTipo.add(new JLabel("Porcentaje de comisión:"));
            panelDatosTipo.add(txtPorcentajeComision);
        }

        panelDatosTipo.revalidate();
        panelDatosTipo.repaint();
    }

    // =========================================================
    // CARGAR COMBOBOX
    // =========================================================

    private void cargarCombos() {

        try {

            cmbPais.removeAllItems();
            cmbDepartamento.removeAllItems();
            cmbCargo.removeAllItems();
            cmbProyecto.removeAllItems();
            cmbProyecto.addItem(null); // Permite registrar sin asignación inicial.

            List<Pais> paises = paisDAO.listarTodos();

            for (Pais pais : paises) {
                cmbPais.addItem(pais);
            }

            List<Departamento> departamentos =
                    departamentoDAO.listarTodos();

            for (Departamento departamento : departamentos) {
                cmbDepartamento.addItem(departamento);
            }

            List<Cargo> cargos = cargoDAO.listarTodos();

            for (Cargo cargo : cargos) {
                cmbCargo.addItem(cargo);
            }

            for (Proyecto proyecto : proyectoDAO.listarTodos()) {
                cmbProyecto.addItem(proyecto);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar los datos de los ComboBox:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // CONSTRUIR EMPLEADO
    // =========================================================

    private Empleado construirEmpleado() {

        String tipo = (String) cmbTipoEmpleado.getSelectedItem();

        Empleado empleado;

        if ("Permanente".equals(tipo)) {

            double salarioMensual =
                    Double.parseDouble(txtSalarioMensual.getText());

            EmpleadoPermanente permanente =
                    new EmpleadoPermanente();

            permanente.setSalarioMensual(salarioMensual);

            empleado = permanente;

        } else if ("Por Hora".equals(tipo)) {

            double tarifa =
                    Double.parseDouble(txtTarifaHora.getText());

            double horas =
                    Double.parseDouble(txtHorasMensuales.getText());

            EmpleadoPorHora porHora =
                    new EmpleadoPorHora();

            porHora.setTarifaPorHora(tarifa);
            porHora.setHorasMensuales(horas);

            empleado = porHora;

        } else {

            double salarioBase =
                    Double.parseDouble(txtSalarioBase.getText());

            double ventas =
                    Double.parseDouble(txtVentasMensuales.getText());

            double porcentaje =
                    Double.parseDouble(txtPorcentajeComision.getText());

            EmpleadoPorComision porComision =
                    new EmpleadoPorComision();

            porComision.setSalarioBase(salarioBase);
            porComision.setVentasMensuales(ventas);
            porComision.setPorcentajeComision(porcentaje);

            empleado = porComision;
        }

        // Datos heredados
        empleado.setNombre(txtNombre.getText().trim());
        empleado.setApellido(txtApellido.getText().trim());
        empleado.setIdentidad(txtIdentidad.getText().trim());

        // Relaciones
        empleado.setPais((Pais) cmbPais.getSelectedItem());
        empleado.setDepartamento(
                (Departamento) cmbDepartamento.getSelectedItem()
        );
        empleado.setCargo((Cargo) cmbCargo.getSelectedItem());

        if (idSeleccionado != -1) {
            empleado.setId(idSeleccionado);
        }

        return empleado;
    }

    // =========================================================
    // GUARDAR EMPLEADO
    // =========================================================

    private void guardarEmpleado() {

        try {

            Empleado empleado = construirEmpleado();

            Proyecto proyectoInicial = (Proyecto) cmbProyecto.getSelectedItem();
            double horasSemanales = 0;
            if (proyectoInicial != null) {
                horasSemanales = Double.parseDouble(txtHorasSemanales.getText().trim());
            }
            controlador.registrarEmpleado(empleado, proyectoInicial, horasSemanales);

            JOptionPane.showMessageDialog(
                    this,
                    "Empleado guardado correctamente."
            );

            cargarEmpleados();
            limpiarFormulario();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Verifica que los valores salariales sean números válidos.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al guardar empleado:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // ACTUALIZAR EMPLEADO
    // =========================================================

    private void actualizarEmpleado() {

        if (idSeleccionado == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un empleado de la tabla."
            );

            return;
        }

        try {

            Empleado empleado = construirEmpleado();

            controlador.actualizarEmpleado(empleado);

            JOptionPane.showMessageDialog(
                    this,
                    "Empleado actualizado correctamente."
            );

            cargarEmpleados();
            limpiarFormulario();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Verifica los valores salariales.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al actualizar empleado:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // ELIMINAR EMPLEADO
    // =========================================================

    private void eliminarEmpleado() {

        if (idSeleccionado == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un empleado de la tabla."
            );

            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar este empleado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            controlador.eliminarEmpleado(idSeleccionado);

            JOptionPane.showMessageDialog(
                    this,
                    "Empleado eliminado correctamente."
            );

            cargarEmpleados();
            limpiarFormulario();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al eliminar empleado:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // CARGAR EMPLEADOS
    // =========================================================

    private void cargarEmpleados() {

        modeloTabla.setRowCount(0);

        try {

List<Empleado> empleados = controlador.listarEmpleados()
        .stream()
        .sorted(
                java.util.Comparator
                        .comparing(
                                Empleado::getApellido,
                                String.CASE_INSENSITIVE_ORDER
                        )
                        .thenComparing(
                                Empleado::getNombre,
                                String.CASE_INSENSITIVE_ORDER
                        )
        )
        .collect(Collectors.toList());

            for (Empleado empleado : empleados) {

                modeloTabla.addRow(new Object[]{
                    empleado.getId(),
                    empleado.getNombre(),
                    empleado.getApellido(),
                    empleado.getIdentidad(),
                    empleado.getPais() != null
                    ? empleado.getPais().getNombre() : "",
                    empleado.getDepartamento() != null
                    ? empleado.getDepartamento().getNombre() : "",
                    empleado.getCargo() != null
                    ? empleado.getCargo().getNombre() : "",
                    obtenerTipo(empleado),
                    String.format("L. %.2f", empleado.calcularSalario())
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar empleados:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

// =========================================================
// PLANILLA POR DEPARTAMENTO UTILIZANDO STREAMS
// =========================================================
private void mostrarPlanillaPorDepartamento() {

    try {

        List<Empleado> empleados = controlador.listarEmpleados();

        // Agrupar empleados por nombre de departamento utilizando Streams
        Map<String, List<Empleado>> empleadosPorDepartamento =
                empleados.stream()
                        .collect(Collectors.groupingBy(
                                empleado -> empleado.getDepartamento() != null
                                        ? empleado.getDepartamento().getNombre()
                                        : "Sin departamento",
                                LinkedHashMap::new,
                                Collectors.toList()
                        ));

        DefaultTableModel modeloResumen = new DefaultTableModel(
                new Object[]{
                    "Departamento",
                    "Cantidad de empleados",
                    "Total de planilla"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        // Calcular los resultados de cada departamento usando Streams
        empleadosPorDepartamento.forEach((departamento, listaEmpleados) -> {

            double totalSalarios = listaEmpleados.stream()
                    .mapToDouble(Empleado::calcularSalario)
                    .sum();

            int cantidadEmpleados = listaEmpleados.size();

            modeloResumen.addRow(new Object[]{
                departamento,
                cantidadEmpleados,
                String.format("L. %.2f", totalSalarios)
            });
        });

        // Calcular total general usando Streams
        int cantidadTotal = empleados.stream()
                .mapToInt(empleado -> 1)
                .sum();

        double totalGeneral = empleados.stream()
                .mapToDouble(Empleado::calcularSalario)
                .sum();

        modeloResumen.addRow(new Object[]{
            "TOTAL GENERAL",
            cantidadTotal,
            String.format("L. %.2f", totalGeneral)
        });

        JTable tablaResumen = new JTable(modeloResumen);
        tablaResumen.setRowHeight(25);
        tablaResumen.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollResumen = new JScrollPane(tablaResumen);
        scrollResumen.setPreferredSize(
                new Dimension(650, 300));

        JButton btnEnviarAPI = new JButton("Enviar resumen a API");

        JPanel panelResumen = new JPanel(new BorderLayout(8, 8));
        panelResumen.add(scrollResumen, BorderLayout.CENTER);
        panelResumen.add(btnEnviarAPI, BorderLayout.SOUTH);

        // Construir el contenido que se enviará usando los datos calculados.
        StringBuilder resumenAPI = new StringBuilder();
        resumenAPI.append("Resumen de planilla mensual por departamento\n\n");

        for (int fila = 0; fila < modeloResumen.getRowCount(); fila++) {
            resumenAPI.append("Departamento: ")
                    .append(modeloResumen.getValueAt(fila, 0))
                    .append(" | Empleados: ")
                    .append(modeloResumen.getValueAt(fila, 1))
                    .append(" | Planilla: ")
                    .append(modeloResumen.getValueAt(fila, 2))
                    .append("\n");
        }

        btnEnviarAPI.addActionListener(ev -> {
            btnEnviarAPI.setEnabled(false);
            btnEnviarAPI.setText("Enviando...");

            String contenidoResumen = resumenAPI.toString();

            SwingWorker<integracion.JSONPlaceholderAPI.ResultadoPost, Void>
                    worker = new SwingWorker<integracion.JSONPlaceholderAPI.ResultadoPost, Void>() {
                @Override
                protected integracion.JSONPlaceholderAPI.ResultadoPost doInBackground()
                        throws Exception {
                    return planillaAPIControlador.enviarResumenPlanilla(
                            contenidoResumen);
                }

                @Override
                protected void done() {
                    btnEnviarAPI.setEnabled(true);
                    btnEnviarAPI.setText("Enviar resumen a API");

                    try {
                        integracion.JSONPlaceholderAPI.ResultadoPost resultado = get();

                        // Ventana compacta para mostrar la respuesta JSON sin
                        // extender excesivamente el diálogo emergente.
                        JPanel panelRespuesta = new JPanel(new BorderLayout(8, 8));
                        JLabel lblEstado = new JLabel(
                                "Resumen enviado correctamente. Código HTTP: "
                                + resultado.getCodigoHttp());
                        JTextArea areaRespuesta = new JTextArea(
                                resultado.getDatos().toPrettyString());
                        areaRespuesta.setEditable(false);
                        areaRespuesta.setLineWrap(true);
                        areaRespuesta.setWrapStyleWord(true);
                        areaRespuesta.setCaretPosition(0);
                        areaRespuesta.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

                        JScrollPane scrollRespuesta = new JScrollPane(areaRespuesta);
                        scrollRespuesta.setPreferredSize(new Dimension(560, 280));
                        panelRespuesta.add(lblEstado, BorderLayout.NORTH);
                        panelRespuesta.add(scrollRespuesta, BorderLayout.CENTER);
                        panelRespuesta.setPreferredSize(new Dimension(580, 330));

                        JOptionPane.showMessageDialog(
                                VistaEmpleado.this,
                                panelRespuesta,
                                "Respuesta API",
                                JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        Throwable causa = ex.getCause() != null
                                ? ex.getCause() : ex;

                        JOptionPane.showMessageDialog(
                                VistaEmpleado.this,
                                "No se pudo enviar el resumen a la API:\n"
                                + causa.getMessage(),
                                "Error de API",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            };

            worker.execute();
        });

        JOptionPane.showMessageDialog(
                this,
                panelResumen,
                "Planilla Mensual por Departamento",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al calcular la planilla por departamento:\n"
                + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

    // =========================================================
    // OBTENER TIPO DE EMPLEADO
    // =========================================================

    private String obtenerTipo(Empleado empleado) {

        if (empleado instanceof EmpleadoPermanente) {
            return "Permanente";
        }

        if (empleado instanceof EmpleadoPorHora) {
            return "Por Hora";
        }

        if (empleado instanceof EmpleadoPorComision) {
            return "Por Comisión";
        }

        return "Desconocido";
    }

    // =========================================================
    // SELECCIONAR EMPLEADO DE LA TABLA
    // =========================================================

    private void seleccionarEmpleado() {

        int fila = tablaEmpleados.getSelectedRow();

        if (fila == -1) {
            return;
        }

        idSeleccionado = Integer.parseInt(
                modeloTabla.getValueAt(fila, 0).toString()
        );

        try {

            Empleado empleado = controlador.buscarEmpleado(idSeleccionado);

            txtNombre.setText(empleado.getNombre());
            txtApellido.setText(empleado.getApellido());
            txtIdentidad.setText(empleado.getIdentidad());

            seleccionarPais(empleado.getPais());
            seleccionarDepartamento(empleado.getDepartamento());
            seleccionarCargo(empleado.getCargo());

            if (empleado instanceof EmpleadoPermanente) {

                cmbTipoEmpleado.setSelectedItem("Permanente");

                txtSalarioMensual.setText(
                        String.valueOf(
                                ((EmpleadoPermanente) empleado)
                                        .getSalarioMensual()
                        )
                );

            } else if (empleado instanceof EmpleadoPorHora) {

                cmbTipoEmpleado.setSelectedItem("Por Hora");

                txtTarifaHora.setText(
                        String.valueOf(
                                ((EmpleadoPorHora) empleado)
                                        .getTarifaPorHora()
                        )
                );

                txtHorasMensuales.setText(
                        String.valueOf(
                                ((EmpleadoPorHora) empleado)
                                        .getHorasMensuales()
                        )
                );

            } else if (empleado instanceof EmpleadoPorComision) {

                cmbTipoEmpleado.setSelectedItem("Por Comisión");

                EmpleadoPorComision comision =
                        (EmpleadoPorComision) empleado;

                txtSalarioBase.setText(
                        String.valueOf(comision.getSalarioBase())
                );

                txtVentasMensuales.setText(
                        String.valueOf(comision.getVentasMensuales())
                );

                txtPorcentajeComision.setText(
                        String.valueOf(comision.getPorcentajeComision())
                );
            }

            lblSalarioCalculado.setText(
                    String.format(
                            "Salario calculado: L. %.2f",
                            empleado.calcularSalario()
                    )
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al seleccionar empleado:\n" + e.getMessage()
            );
        }
    }

    // =========================================================
    // SELECCIONAR OBJETOS DE LOS COMBOBOX
    // =========================================================

    private void seleccionarPais(Pais pais) {

        if (pais == null) {
            return;
        }

        for (int i = 0; i < cmbPais.getItemCount(); i++) {

            Pais actual = cmbPais.getItemAt(i);

            if (actual.getId() == pais.getId()) {
                cmbPais.setSelectedIndex(i);
                return;
            }
        }
    }

    private void seleccionarDepartamento(Departamento departamento) {

        if (departamento == null) {
            return;
        }

        for (int i = 0; i < cmbDepartamento.getItemCount(); i++) {

            Departamento actual = cmbDepartamento.getItemAt(i);

            if (actual.getId() == departamento.getId()) {
                cmbDepartamento.setSelectedIndex(i);
                return;
            }
        }
    }

    private void seleccionarCargo(Cargo cargo) {

        if (cargo == null) {
            return;
        }

        for (int i = 0; i < cmbCargo.getItemCount(); i++) {

            Cargo actual = cmbCargo.getItemAt(i);

            if (actual.getId() == cargo.getId()) {
                cmbCargo.setSelectedIndex(i);
                return;
            }
        }
    }

    // =========================================================
    // LIMPIAR FORMULARIO
    // =========================================================

    private void limpiarFormulario() {

        idSeleccionado = -1;

        txtNombre.setText("");
        txtApellido.setText("");
        txtIdentidad.setText("");
        if (cmbProyecto != null) cmbProyecto.setSelectedIndex(0);
        if (txtHorasSemanales != null) txtHorasSemanales.setText("1");

        cmbTipoEmpleado.setSelectedIndex(0);

        cambiarCamposTipo();

        lblSalarioCalculado.setText(
                "Salario calculado: L. 0.00"
        );

        tablaEmpleados.clearSelection();
    }
}