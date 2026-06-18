package view;

import model.Tenis;
import service.TenisService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ConsoleMenu extends JFrame {

    // Componentes del formulario
    private JTextField txtClave, txtMarca, txtModelo, txtTalla, txtCosto, txtDescripcion, txtExistencias, txtReorden;
    private JCheckBox chkEstatus;

    // Componentes de la tabla
    private JTable tablaTenis;
    private DefaultTableModel modeloTabla;

    // Botones de acción
    private JButton btnAgregar, btnModificar, btnEliminar, btnLimpiar, btnReporte;

    // Paleta de colores agradable
    private final Color COLOR_FONDO = Color.decode("#F4F6F9");
    private final Color COLOR_BOTON = Color.decode("#2980B9");
    private final Color COLOR_TEXTO_BOTON = Color.WHITE;
    private final Color COLOR_PANEL = Color.WHITE;

    // Servicio para manejar los datos
    private TenisService tenisService;

    public ConsoleMenu() {
        // Inicializamos nuestro servicio
        this.tenisService = new TenisService();

        // Configuración básica de la ventana
        setTitle("Catálogo de Tenis - Gestión de Inventario");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(COLOR_FONDO);

        // Inicializar la interfaz
        inicializarComponentes();

        // Llenar la tabla al arrancar con los datos guardados en el archivo
        llenarTabla();
    }

    private void inicializarComponentes() {
        // 1. PANEL SUPERIOR: Título
        JLabel lblTitulo = new JLabel("Gestión de Catálogo de Tenis", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.decode("#2C3E50"));
        lblTitulo.setBorder(new EmptyBorder(15, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. PANEL CENTRAL: Formulario y Botones
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setOpaque(false);
        panelCentral.setBorder(new EmptyBorder(0, 20, 0, 20));

        // 2.1 Formulario
        JPanel panelFormulario = new JPanel(new GridLayout(5, 4, 15, 15));
        panelFormulario.setBackground(COLOR_PANEL);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#DCE1E3"), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        // Instanciar campos
        txtClave = new JTextField();
        txtMarca = new JTextField();
        txtModelo = new JTextField();
        txtTalla = new JTextField();
        txtCosto = new JTextField();
        txtDescripcion = new JTextField();
        txtExistencias = new JTextField();
        txtReorden = new JTextField();
        chkEstatus = new JCheckBox("Activo (Disponible)");
        chkEstatus.setBackground(COLOR_PANEL);

        // Añadir etiquetas y campos
        panelFormulario.add(crearLabel("Clave (ID):")); panelFormulario.add(txtClave);
        panelFormulario.add(crearLabel("Marca:")); panelFormulario.add(txtMarca);
        panelFormulario.add(crearLabel("Modelo:")); panelFormulario.add(txtModelo);
        panelFormulario.add(crearLabel("Talla:")); panelFormulario.add(txtTalla);
        panelFormulario.add(crearLabel("Costo ($):")); panelFormulario.add(txtCosto);
        panelFormulario.add(crearLabel("Descripción:")); panelFormulario.add(txtDescripcion);
        panelFormulario.add(crearLabel("Existencias:")); panelFormulario.add(txtExistencias);
        panelFormulario.add(crearLabel("Reorden:")); panelFormulario.add(txtReorden);
        panelFormulario.add(crearLabel("Estatus:")); panelFormulario.add(chkEstatus);

        panelCentral.add(panelFormulario, BorderLayout.CENTER);

        // 2.2 Panel de Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);

        btnAgregar = crearBoton("Agregar (Alta)", COLOR_BOTON);
        btnModificar = crearBoton("Modificar (Cambio)", Color.decode("#F39C12")); // Naranja
        btnEliminar = crearBoton("Eliminar (Baja)", Color.decode("#E74C3C")); // Rojo
        btnLimpiar = crearBoton("Limpiar Campos", Color.decode("#95A5A6")); // Gris
        btnReporte = crearBoton("Generar Reporte", COLOR_BOTON);

        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnReporte);

        panelCentral.add(panelBotones, BorderLayout.SOUTH);
        add(panelCentral, BorderLayout.CENTER);

        // 3. PANEL INFERIOR: Tabla
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(10, 20, 20, 20));
        panelTabla.setOpaque(false);

        String[] columnas = {"Clave", "Marca", "Modelo", "Talla", "Costo", "Descripción", "Existencias", "Estatus", "Reorden"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaTenis = new JTable(modeloTabla);

        tablaTenis.setRowHeight(25);
        tablaTenis.getTableHeader().setBackground(Color.decode("#BDC3C7"));
        tablaTenis.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(tablaTenis);
        scrollPane.setPreferredSize(new Dimension(860, 200));
        panelTabla.add(scrollPane, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.SOUTH);

        // 4. Asignar Eventos
        asignarEventos();
    }

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(Color.decode("#34495E"));
        return label;
    }

    // Se ajustó este método para recibir el color y forzar el pintado
    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorFondo);
        boton.setForeground(COLOR_TEXTO_BOTON);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // SOLUCIÓN PARA BOTONES BLANCOS EN WINDOWS/MAC:
        boton.setOpaque(true);
        boton.setBorderPainted(false);

        return boton;
    }

    private void asignarEventos() {
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnAgregar.addActionListener(e -> agregarTenis());
        btnModificar.addActionListener(e -> modificarTenis());
        btnEliminar.addActionListener(e -> eliminarTenis());
        btnReporte.addActionListener(e -> {
            boolean exito = tenisService.generarReporteEnTexto();
            if (exito) {
                JOptionPane.showMessageDialog(this, "¡Reporte generado con éxito!\nBusca el archivo 'Reporte_Inventario.txt' en tu carpeta.", "Reporte Listo", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Hubo un error al generar el reporte.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void agregarTenis() {
        try {
            int clave = Integer.parseInt(txtClave.getText());
            int costo = Integer.parseInt(txtCosto.getText());

            Tenis nuevoTenis = crearObjetoDesdeFormulario(clave, costo);

            boolean exito = tenisService.registrarTenis(nuevoTenis);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Tenis registrado exitosamente.");
                limpiarCampos();
                llenarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error: Ya existe un registro con la clave " + clave, "Duplicado", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La Clave y el Costo deben ser números enteros.", "Error de captura", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarTenis() {
        try {
            int clave = Integer.parseInt(txtClave.getText());
            int costo = Integer.parseInt(txtCosto.getText());

            Tenis tenisActualizado = crearObjetoDesdeFormulario(clave, costo);

            boolean exito = tenisService.actualizarTenis(tenisActualizado);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Tenis actualizado correctamente.");
                limpiarCampos();
                llenarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se encontró ningún tenis con la clave " + clave, "No encontrado", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La Clave y el Costo deben ser números enteros.", "Error de captura", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarTenis() {
        try {
            int clave = Integer.parseInt(txtClave.getText());

            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar el tenis con clave " + clave + "?", "Confirmar baja", JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                boolean exito = tenisService.darDeBajaTenis(clave);
                if (exito) {
                    JOptionPane.showMessageDialog(this, "Tenis eliminado correctamente.");
                    limpiarCampos();
                    llenarTabla();
                } else {
                    JOptionPane.showMessageDialog(this, "Error: No se encontró ningún tenis con la clave " + clave, "No encontrado", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa una Clave numérica válida para eliminar.", "Error de captura", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void llenarTabla() {
        // Limpiamos la tabla primero
        modeloTabla.setRowCount(0);

        // Obtenemos los datos del servicio
        List<Tenis> inventario = tenisService.obtenerInventario();

        // Usamos un ciclo clásico para llenar la tabla fila por fila
        for (int i = 0; i < inventario.size(); i++) {
            Tenis t = inventario.get(i);

            String estatusTexto = t.isEstatus() ? "Activo" : "Inactivo";

            Object[] fila = {
                    t.getClave(),
                    t.getMarca(),
                    t.getModelo(),
                    t.getTalla(),
                    t.getCosto(),
                    t.getDescripcion(),
                    t.getExistencias(),
                    estatusTexto,
                    t.getReorden()
            };
            modeloTabla.addRow(fila);
        }
    }

    private Tenis crearObjetoDesdeFormulario(int clave, int costo) {
        Tenis t = new Tenis();
        t.setClave(clave);
        t.setMarca(txtMarca.getText());
        t.setModelo(txtModelo.getText());
        t.setTalla(txtTalla.getText());
        t.setCosto(costo);
        t.setDescripcion(txtDescripcion.getText());
        t.setExistencias(txtExistencias.getText());
        t.setEstatus(chkEstatus.isSelected());
        t.setReorden(txtReorden.getText());
        return t;
    }

    private void limpiarCampos() {
        txtClave.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtTalla.setText("");
        txtCosto.setText("");
        txtDescripcion.setText("");
        txtExistencias.setText("");
        txtReorden.setText("");
        chkEstatus.setSelected(false);
    }
}