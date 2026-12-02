/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.beans.PropertyVetoException;
import servicio.ImportadorPaises;

public class VistaPrincipal extends JFrame {

    private JButton btnEmpleados;
    private JButton btnDepartamentos;
    private JButton btnCargos;
    private JButton btnProyectos;
    private JButton btnAsignaciones;
    private JButton btnSalir;

    private JDesktopPane escritorio;
    private JPanel panelInicio;
    private boolean importacionEnCurso = false;

    public VistaPrincipal() {
        configurarVentana();
        inicializarComponentes();
        crearMenu();
        importarPaisesAutomaticamente();
    }

    private void configurarVentana() {
        setTitle("OrgaSys - Sistema de Organización");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void inicializarComponentes() {
        escritorio = new JDesktopPane();
        escritorio.setBackground(new Color(235, 240, 245));

        panelInicio = new JPanel(new BorderLayout(10, 10));
        panelInicio.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel lblTitulo = new JLabel(
                "OrgaSys - Sistema de Organización", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel lblSubtitulo = new JLabel(
                "Seleccione el módulo que desea administrar", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panelTitulo = new JPanel(new GridLayout(2, 1, 5, 5));
        panelTitulo.add(lblTitulo);
        panelTitulo.add(lblSubtitulo);

        JPanel panelBotones = new JPanel(new GridLayout(3, 2, 20, 20));
        btnEmpleados = new JButton("Empleados");
        btnDepartamentos = new JButton("Departamentos");
        btnCargos = new JButton("Cargos");
        btnProyectos = new JButton("Proyectos");
        btnAsignaciones = new JButton("Asignaciones");
        btnSalir = new JButton("Salir");

        Font fuenteBotones = new Font("Arial", Font.PLAIN, 16);
        btnEmpleados.setFont(fuenteBotones);
        btnDepartamentos.setFont(fuenteBotones);
        btnCargos.setFont(fuenteBotones);
        btnProyectos.setFont(fuenteBotones);
        btnAsignaciones.setFont(fuenteBotones);
        btnSalir.setFont(fuenteBotones);

        panelBotones.add(btnEmpleados);
        panelBotones.add(btnDepartamentos);
        panelBotones.add(btnCargos);
        panelBotones.add(btnProyectos);
        panelBotones.add(btnAsignaciones);
        panelBotones.add(btnSalir);

        panelInicio.add(panelTitulo, BorderLayout.NORTH);
        panelInicio.add(panelBotones, BorderLayout.CENTER);
        escritorio.add(panelInicio);
        add(escritorio, BorderLayout.CENTER);

        centrarPanelInicio();
        escritorio.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                centrarPanelInicio();
                ajustarVentanasInternas();
            }
        });

        btnEmpleados.addActionListener(e -> abrirVentanaInterna(new VistaEmpleado()));
        btnDepartamentos.addActionListener(e -> abrirVentanaInterna(new VistaDepartamento()));
        btnCargos.addActionListener(e -> abrirVentanaInterna(new VistaCargo()));
        btnProyectos.addActionListener(e -> abrirVentanaInterna(new VistaProyecto()));
        btnAsignaciones.addActionListener(e -> abrirVentanaInterna(new VistaAsignacion()));
        btnSalir.addActionListener(e -> confirmarSalida());
    }

    /** Centra y adapta el panel inicial al área visible del escritorio. */
    private void centrarPanelInicio() {
        if (escritorio == null || panelInicio == null) {
            return;
        }

        int anchoEscritorio = escritorio.getWidth();
        int altoEscritorio = escritorio.getHeight();
        if (anchoEscritorio <= 0 || altoEscritorio <= 0) {
            return;
        }

        int ancho = Math.min(750, Math.max(520, anchoEscritorio - 100));
        int alto = Math.min(400, Math.max(300, altoEscritorio - 100));
        ancho = Math.min(ancho, anchoEscritorio);
        alto = Math.min(alto, altoEscritorio);

        panelInicio.setBounds(
                Math.max(0, (anchoEscritorio - ancho) / 2),
                Math.max(0, (altoEscritorio - alto) / 2),
                ancho,
                alto);
    }

    /**
     * Abre una ventana MDI con un tamaño limitado al escritorio disponible.
     * Si el módulo ya está abierto, lo selecciona en lugar de duplicarlo.
     */
    private void abrirVentanaInterna(JInternalFrame nuevaVentana) {
        for (JInternalFrame ventana : escritorio.getAllFrames()) {
            if (ventana.getClass().equals(nuevaVentana.getClass())) {
                try {
                    ventana.setIcon(false);
                    ventana.setSelected(true);
                    ventana.toFront();
                } catch (PropertyVetoException ex) {
                    ex.printStackTrace();
                }
                return;
            }
        }

        Dimension tamanoPreferido = nuevaVentana.getSize();
        int anchoDisponible = Math.max(500, escritorio.getWidth() - 50);
        int altoDisponible = Math.max(350, escritorio.getHeight() - 70);

        int ancho = Math.min(tamanoPreferido.width, anchoDisponible);
        int alto = Math.min(tamanoPreferido.height, altoDisponible);
        nuevaVentana.setSize(ancho, alto);

        escritorio.add(nuevaVentana);

        int cantidadAbiertas = escritorio.getAllFrames().length - 1;
        int margen = 20;
        int x = margen + (cantidadAbiertas * 28);
        int y = margen + (cantidadAbiertas * 28);
        x = Math.min(x, Math.max(0, escritorio.getWidth() - ancho));
        y = Math.min(y, Math.max(0, escritorio.getHeight() - alto));
        nuevaVentana.setLocation(x, y);
        nuevaVentana.setVisible(true);

        try {
            nuevaVentana.setSelected(true);
        } catch (PropertyVetoException ex) {
            ex.printStackTrace();
        }
    }

    /** Evita que las ventanas internas queden fuera del escritorio al redimensionar. */
    private void ajustarVentanasInternas() {
        if (escritorio == null || escritorio.getWidth() <= 0 || escritorio.getHeight() <= 0) {
            return;
        }

        int anchoMaximo = Math.max(500, escritorio.getWidth() - 30);
        int altoMaximo = Math.max(350, escritorio.getHeight() - 30);

        for (JInternalFrame ventana : escritorio.getAllFrames()) {
            int ancho = Math.min(ventana.getWidth(), anchoMaximo);
            int alto = Math.min(ventana.getHeight(), altoMaximo);
            ventana.setSize(ancho, alto);

            int x = Math.max(0, Math.min(ventana.getX(), escritorio.getWidth() - ancho));
            int y = Math.max(0, Math.min(ventana.getY(), escritorio.getHeight() - alto));
            ventana.setLocation(x, y);
        }
    }

    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> confirmarSalida());
        menuArchivo.add(itemSalir);

        JMenu menuGestion = new JMenu("Gestión");
        JMenuItem itemEmpleados = new JMenuItem("Empleados");
        JMenuItem itemDepartamentos = new JMenuItem("Departamentos");
        JMenuItem itemCargos = new JMenuItem("Cargos");
        JMenuItem itemProyectos = new JMenuItem("Proyectos");
        JMenuItem itemAsignaciones = new JMenuItem("Asignaciones");
        JMenuItem itemPaises = new JMenuItem("Países");

        itemEmpleados.addActionListener(e -> abrirVentanaInterna(new VistaEmpleado()));
        itemDepartamentos.addActionListener(e -> abrirVentanaInterna(new VistaDepartamento()));
        itemCargos.addActionListener(e -> abrirVentanaInterna(new VistaCargo()));
        itemProyectos.addActionListener(e -> abrirVentanaInterna(new VistaProyecto()));
        itemAsignaciones.addActionListener(e -> abrirVentanaInterna(new VistaAsignacion()));
        itemPaises.addActionListener(e -> abrirVentanaInterna(new VistaPais()));

        menuGestion.add(itemEmpleados);
        menuGestion.add(itemDepartamentos);
        menuGestion.add(itemCargos);
        menuGestion.add(itemProyectos);
        menuGestion.add(itemAsignaciones);
        menuGestion.add(itemPaises);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de OrgaSys");
        itemAcercaDe.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "OrgaSys\nSistema de Organización y Gestión",
                "Acerca de",
                JOptionPane.INFORMATION_MESSAGE));
        menuAyuda.add(itemAcercaDe);

        barraMenu.add(menuArchivo);
        barraMenu.add(menuGestion);
        barraMenu.add(menuAyuda);
        setJMenuBar(barraMenu);
    }

    private void confirmarSalida() {
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea salir de OrgaSys?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // =========================================
    // IMPORTACIÓN AUTOMÁTICA DE PAÍSES
    // =========================================
    private void importarPaisesAutomaticamente() {
        if (importacionEnCurso) {
            System.out.println("La importación de países ya está en curso.");
            return;
        }

        importacionEnCurso = true;
        System.out.println("Iniciando proceso de importación automática de países...");

        SwingWorker<Integer, Void> trabajador = new SwingWorker<>() {
            @Override
            protected Integer doInBackground() throws Exception {
                ImportadorPaises importador = new ImportadorPaises();
                return importador.importarPaises();
            }

            @Override
            protected void done() {
                importacionEnCurso = false;
                try {
                    int cantidad = get();
                    System.out.println("Proceso de importación de países finalizado.");
                    System.out.println("Registros recibidos y procesados: " + cantidad);

                    if (cantidad == 0) {
                        System.out.println("Aviso: no se procesaron países. Verifique la respuesta de la API.");
                    } else {
                        System.out.println("Aviso: la cantidad procesada no garantiza que el catálogo completo haya sido importado.");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("La espera de la importación fue interrumpida.");
                } catch (java.util.concurrent.ExecutionException e) {
                    Throwable causa = e.getCause();
                    String detalle = causa != null ? causa.getMessage() : e.getMessage();
                    System.err.println("No se pudo completar la importación automática de países.");
                    System.err.println("Detalle del error: " + detalle);

                    JOptionPane.showMessageDialog(
                            VistaPrincipal.this,
                            "No se pudo importar el catálogo de países.\n"
                            + "Puede continuar utilizando OrgaSys.\n\n"
                            + "Detalle: " + detalle,
                            "Importación de países",
                            JOptionPane.WARNING_MESSAGE);

                    if (causa != null) {
                        causa.printStackTrace();
                    } else {
                        e.printStackTrace();
                    }
                }
            }
        };
        trabajador.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VistaPrincipal().setVisible(true));
    }
}