package com.videojuegos.view;

import com.videojuegos.controller.ControladorVideojuego;
import com.videojuegos.model.ModeloTablaVideojuego;
import com.videojuegos.model.Videojuego;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaVideojuegos extends JFrame {

    // ── Campos del formulario ──────────────────────────────────────
    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoPlataforma;
    private JTextField campoGenero;
    private JTextField campoLanzamiento;

    // ── Botones ────────────────────────────────────────────────────
    private JButton botonGuardar;
    private JButton botonMostrar;
    private JButton botonActualizar;
    private JButton botonEliminar;

    // ── Tabla ──────────────────────────────────────────────────────
    private JTable tabla;
    private ModeloTablaVideojuego modeloTabla;

    // ── Colores ────────────────────────────────────────────────────
    private static final Color COLOR_FONDO      = new Color(238, 238, 238);
    private static final Color COLOR_BORDE      = new Color(190, 190, 190);
    private static final Color COLOR_CABECERA   = new Color(210, 210, 215);
    private static final Color COLOR_SELECCION  = new Color(184, 214, 240);
    private static final Color COLOR_BTN_VERDE  = new Color(144, 210, 144);
    private static final Color COLOR_BTN_AZUL   = new Color(140, 190, 230);
    private static final Color COLOR_BTN_NARANJA = new Color(240, 210, 160);
    private static final Color COLOR_BTN_ROJO   = new Color(230, 120, 120);

    public VentanaVideojuegos() {
        inicializarInterfaz();
        new ControladorVideojuego(this);
    }

    private void inicializarInterfaz() {
        setTitle("Videojuegos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(920, 560);
        setMinimumSize(new Dimension(820, 500));
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignorado) {}

        JPanel panelRaiz = new JPanel(new BorderLayout(0, 8));
        panelRaiz.setBorder(new EmptyBorder(14, 14, 14, 14));
        panelRaiz.setBackground(COLOR_FONDO);

        panelRaiz.add(construirPanelFormulario(), BorderLayout.NORTH);
        panelRaiz.add(construirPanelTabla(),      BorderLayout.CENTER);

        setContentPane(panelRaiz);
    }

    // ── Panel superior: campos + botones ──────────────────────────
    private JPanel construirPanelFormulario() {
        JPanel panelFormulario = new JPanel(new BorderLayout(0, 8));
        panelFormulario.setOpaque(false);

        // Fila de campos
        JPanel filaCampos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        filaCampos.setOpaque(false);

        campoId          = crearCampoTexto(55);
        campoNombre      = crearCampoTexto(170);
        campoPlataforma  = crearCampoTexto(140);
        campoGenero      = crearCampoTexto(110);
        campoLanzamiento = crearCampoTexto(110);

        filaCampos.add(crearParEtiquetaCampo("ID \u25be",           campoId));
        filaCampos.add(crearParEtiquetaCampo("Nombre \u25be",       campoNombre));
        filaCampos.add(crearParEtiquetaCampo("Plataforma \u25be",   campoPlataforma));
        filaCampos.add(crearParEtiquetaCampo("Genero \u25be",       campoGenero));
        filaCampos.add(crearParEtiquetaCampo("Lanzamiento \u25be",  campoLanzamiento));

        // Fila de botones
        JPanel filaBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        filaBotones.setOpaque(false);

        botonGuardar    = crearBoton("\uD83D\uDCBE  Guardar",    COLOR_BTN_VERDE,   150);
        botonMostrar    = crearBoton("\uD83D\uDDA5  Mostrar",    COLOR_BTN_AZUL,    150);
        botonActualizar = crearBoton("\u270F  Actualizar",       COLOR_BTN_NARANJA, 150);
        botonEliminar   = crearBoton("\uD83D\uDDD1  Eliminar",   COLOR_BTN_ROJO,    150);

        filaBotones.add(botonGuardar);
        filaBotones.add(botonMostrar);
        filaBotones.add(botonActualizar);
        filaBotones.add(botonEliminar);

        panelFormulario.add(filaCampos,  BorderLayout.NORTH);
        panelFormulario.add(filaBotones, BorderLayout.CENTER);

        return panelFormulario;
    }

    private JPanel crearParEtiquetaCampo(String etiqueta, JTextField campo) {
        JPanel par = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        par.setOpaque(false);
        JLabel label = new JLabel(etiqueta);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        par.add(label);
        par.add(campo);
        return par;
    }

    private JTextField crearCampoTexto(int ancho) {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setPreferredSize(new Dimension(ancho, 30));
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE, 1, true),
            new EmptyBorder(2, 6, 2, 6)
        ));
        return campo;
    }

    private JButton crearBoton(String texto, Color colorFondo, int ancho) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setPreferredSize(new Dimension(ancho, 38));
        boton.setBackground(colorFondo);
        boton.setForeground(new Color(50, 50, 50));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(colorFondo.darker(), 1, true),
            new EmptyBorder(4, 10, 4, 10)
        ));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { boton.setBackground(colorFondo.darker()); }
            public void mouseExited(MouseEvent e)  { boton.setBackground(colorFondo); }
        });
        return boton;
    }

    // ── Panel de tabla ────────────────────────────────────────────
    private JPanel construirPanelTabla() {
        modeloTabla = new ModeloTablaVideojuego();
        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(26);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setGridColor(new Color(215, 215, 215));
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(true);
        tabla.setSelectionBackground(COLOR_SELECCION);
        tabla.setSelectionForeground(Color.BLACK);
        tabla.setFillsViewportHeight(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader cabecera = tabla.getTableHeader();
        cabecera.setFont(new Font("Segoe UI", Font.BOLD, 13));
        cabecera.setBackground(COLOR_CABECERA);
        cabecera.setForeground(new Color(50, 50, 50));
        cabecera.setPreferredSize(new Dimension(0, 30));
        cabecera.setReorderingAllowed(false);

        int[] anchos = {50, 200, 160, 130, 130};
        for (int i = 0; i < anchos.length; i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        // Al seleccionar fila → rellena formulario
        tabla.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting()) rellenarFormularioDesdeFila();
        });

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(new LineBorder(COLOR_BORDE, 1));
        scrollTabla.getViewport().setBackground(Color.WHITE);

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setOpaque(false);
        panelTabla.add(scrollTabla, BorderLayout.CENTER);
        return panelTabla;
    }

    private void rellenarFormularioDesdeFila() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) rellenarFormulario(modeloTabla.getVideojuego(fila));
    }

    // ── Métodos públicos para el controlador ──────────────────────

    public void agregarListenerGuardar(ActionListener al)    { botonGuardar.addActionListener(al); }
    public void agregarListenerMostrar(ActionListener al)    { botonMostrar.addActionListener(al); }
    public void agregarListenerActualizar(ActionListener al) { botonActualizar.addActionListener(al); }
    public void agregarListenerEliminar(ActionListener al)   { botonEliminar.addActionListener(al); }

    public Videojuego obtenerDatosFormulario() {
        Videojuego videojuego = new Videojuego();
        try { videojuego.setId(Integer.parseInt(campoId.getText().trim())); } catch (Exception ignorado) {}
        videojuego.setNombre(campoNombre.getText().trim());
        videojuego.setPlataforma(campoPlataforma.getText().trim());
        videojuego.setGenero(campoGenero.getText().trim());
        videojuego.setLanzamiento(campoLanzamiento.getText().trim());
        return videojuego;
    }

    public int obtenerIdSeleccionado() {
        try { return Integer.parseInt(campoId.getText().trim()); } catch (Exception e) { return -1; }
    }

    public void limpiarFormulario() {
        campoId.setText("");
        campoNombre.setText("");
        campoPlataforma.setText("");
        campoGenero.setText("");
        campoLanzamiento.setText("");
    }

    public void rellenarFormulario(Videojuego videojuego) {
        campoId.setText(String.valueOf(videojuego.getId()));
        campoNombre.setText(videojuego.getNombre());
        campoPlataforma.setText(videojuego.getPlataforma());
        campoGenero.setText(videojuego.getGenero());
        campoLanzamiento.setText(videojuego.getLanzamiento());
    }

    public void actualizarTabla(List<Videojuego> lista) {
        modeloTabla.setLista(lista);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
