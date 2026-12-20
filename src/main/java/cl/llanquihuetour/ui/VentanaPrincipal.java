package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.*;
import cl.llanquihuetour.model.ColaboradorExterno;
import cl.llanquihuetour.model.Guia;
import cl.llanquihuetour.model.Vehiculo;
import cl.llanquihuetour.service.ClienteService;
import cl.llanquihuetour.service.ColaboradorService;
import cl.llanquihuetour.service.GuiaService;
import cl.llanquihuetour.service.VehiculoService;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;
import java.awt.GridLayout;
import java.nio.file.Path;

public class VentanaPrincipal extends JFrame {
    private JTextField txtUno;
    private JTextField txtDos;
    private JTextField txtTres;
    private JLabel lblUno;
    private JLabel lblDos;
    private JLabel lblTres;
    private JTextArea listaEntidades;
    private JComboBox<String> cmbTipo;
    private GestorEntidades ge;
    GuiaService guiaService = new GuiaService();
    ColaboradorService colaboradorService = new ColaboradorService();
    VehiculoService vehiculoService = new VehiculoService();
    ClienteService clienteService = new ClienteService();

    public VentanaPrincipal() {
        ge = new GestorEntidades();

        // Carga data de archivo guias.txt
        cargaDataDeArchivos();

        setTitle("Llanquihue Tour | Gestión de recursos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setMinimumSize(new java.awt.Dimension(640, 550));
        setLocationRelativeTo(null);

        JPanel contenido = new JPanel(new BorderLayout(8, 8));
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        setContentPane(contenido);

        contenido.add(crearFormulario(), BorderLayout.NORTH);

        listaEntidades = new JTextArea();
        listaEntidades.setEditable(false);
        listaEntidades.setLineWrap(true);
        listaEntidades.setWrapStyleWord(true);

        JScrollPane panelLista = new JScrollPane(listaEntidades);
        contenido.add(panelLista, BorderLayout.CENTER);


        cargarResumen(ge);
    }

    private JPanel crearFormulario() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(
                BorderFactory.createTitledBorder("Nueva entidad")
        );

        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.insets = new Insets(3, 3, 3, 3);
        restricciones.fill = GridBagConstraints.HORIZONTAL;

        restricciones.gridx = 0;
        restricciones.gridy = 0;
        restricciones.weightx = 0;
        formulario.add(new JLabel("Tipo:"), restricciones);

        cmbTipo = new JComboBox<>(
                new String[]{"Guía", "Vehículo", "Colaborador Externo", "Clientes"}
        );

        txtUno = new JTextField(20);
        txtDos = new JTextField(20);
        txtTres = new JTextField(20);
        lblUno = new JLabel("Nombre:");
        lblDos = new JLabel("Empresa:");
        lblTres = new JLabel("Especialidad:");

        restricciones.gridx = 1;
        restricciones.weightx = 1;
        formulario.add(cmbTipo, restricciones);

        agregarCampo(formulario, restricciones, lblUno, txtUno, 1);
        agregarCampo(formulario, restricciones, lblDos, txtDos, 2);
        agregarCampo(formulario, restricciones, lblTres, txtTres, 3);

        // Botones del formulario
        JButton botonRegistrar = new JButton("Registrar");
        JButton botonLimpiar = new JButton("Limpiar campos");

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 8, 0));
        panelBotones.add(botonRegistrar);
        panelBotones.add(botonLimpiar);

        restricciones.gridx = 0;
        restricciones.gridy = 4;
        restricciones.gridwidth = 2;
        restricciones.weightx = 1;

        botonLimpiar.addActionListener(e -> limpiarCampos());
        botonRegistrar.addActionListener(e -> registrarEntidad(ge));
        cmbTipo.addActionListener(e -> nuevaSeleccionEntidad());
        formulario.add(panelBotones, restricciones);

        return formulario;
    }

    private void agregarCampo(
            JPanel panel,
            GridBagConstraints restricciones,
            JLabel etiqueta,
            JTextField campo,
            int fila
    ) {
        restricciones.gridwidth = 1;
        restricciones.gridx = 0;
        restricciones.gridy = fila;
        restricciones.weightx = 0;
        panel.add(etiqueta, restricciones);

        restricciones.gridx = 1;
        restricciones.weightx = 1;
        panel.add(campo, restricciones);
    }


    public void limpiarCampos() {
        txtUno.setText("");
        txtDos.setText("");
        txtTres.setText("");
        cmbTipo.setSelectedIndex(0);
    }

    public void cargaDataDeArchivos() {
        // Guias
        try {
            guiaService.agregarTodosGuias(new GestorGuias().cargarGuias(Path.of("src/main/resources", "guias.txt")));
            ge.agregarTodos(guiaService.getListarTodosGuias());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Colaboradores
        try {
            colaboradorService.agregarTodosColaboradores(new GestorColaboradores().cargarColaboradores(Path.of("src/main/resources", "colaboradores.txt")));
            ge.agregarTodos(colaboradorService.getListarTodosColaboradores());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Vehiculos
        try {
            vehiculoService.agregarTodosVehiculos(new GestorVehiculos().cargarVehiculos(Path.of("src/main/resources", "vehiculos.txt")));
            ge.agregarTodos(vehiculoService.getListarTodosVehiculos());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Clientes
        try {
            clienteService.agregarTodosClientes(new GestorClientes().cargarClientes(Path.of("src/main/resources", "clientes.txt")));
            ge.agregarTodos(clienteService.getListarTodosClientes());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void registrarEntidad(GestorEntidades ge) {
        String entidadSeleccionada = cmbTipo.getSelectedItem().toString();
        if (entidadSeleccionada.equals("Guía")) {
            agregarGuia(ge);
        } else if (entidadSeleccionada.equals("Colaborador Externo")) {
            agregarColaborador(ge);
        } else if (entidadSeleccionada.equals("Vehículo")) {
            agregarVehiculo(ge);
        }
        actualizarResumen(ge);
    }

    public void agregarGuia(GestorEntidades ge) {
        if (txtUno.getText().equals("") || txtUno.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre de un Guía es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtUno.requestFocusInWindow();
            throw new IllegalArgumentException("El nombre de un Guía es obligatorio");
        } else if (txtDos.getText().equals("") || txtDos.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre de la Empresa es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtDos.requestFocusInWindow();
            throw new IllegalArgumentException("El nombre de la Empresa es obligatorio");
        } else if (txtTres.getText().equals("") || txtTres.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La Especialidad del Guía es obligatoria", "Error", JOptionPane.ERROR_MESSAGE);
            txtDos.requestFocusInWindow();
            throw new IllegalArgumentException("La Especialidad del Guía es obligatoria");
        }
        //ge.agregar( new Guia(txtUno.getText(), txtDos.getText(), txtTres.getText()));
    }

    public void agregarColaborador(GestorEntidades ge) {
        if (txtUno.getText().equals("") || txtUno.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre de un Colaborador es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtUno.requestFocusInWindow();
            throw new IllegalArgumentException("El nombre de un Colaborador es obligatorio");
        } else if (txtDos.getText().equals("") || txtDos.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre de la Empresa es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtDos.requestFocusInWindow();
            throw new IllegalArgumentException("El nombre de la Empresa es obligatorio");
        } else if (txtTres.getText().equals("") || txtTres.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El trabajo del Colaborador es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtDos.requestFocusInWindow();
            throw new IllegalArgumentException("El trabajo del Colaborador es obligatorio");
        }
        //ge.agregar( new ColaboradorExterno(txtUno.getText(), txtDos.getText(), txtTres.getText()));
    }

    public void agregarVehiculo(GestorEntidades ge) {
        int asientos = 0;
        try {
            asientos = Integer.parseInt(txtTres.getText().trim());
            if (asientos <= 0) {
                JOptionPane.showMessageDialog(null, "Por favor el campo 'Capacidad' debe ser un valor numérico mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                txtTres.requestFocusInWindow();
                throw new IllegalArgumentException("Por favor el campo 'Capacidad' debe ser un valor numérico mayor a 0.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor el campo 'Capacidad' debe ser un valor numérico.", "Error", JOptionPane.ERROR_MESSAGE);
            txtTres.requestFocusInWindow();
            throw new IllegalArgumentException("Por favor el campo 'Capacidad' debe ser un valor numérico.");
        }
        if (txtUno.getText().equals("") || txtUno.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La marca de un vehículo es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtUno.requestFocusInWindow();
            throw new IllegalArgumentException("La marca de un vehículo es obligatorio");
        } else if (txtDos.getText().equals("") || txtDos.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El modelo del vehículo es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
            txtDos.requestFocusInWindow();
            throw new IllegalArgumentException("El modelo del vehículo es obligatorio");
        } else if (txtTres.getText().equals("") || txtTres.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La capacidad del vehículo es obligatoria", "Error", JOptionPane.ERROR_MESSAGE);
            txtDos.requestFocusInWindow();
            throw new IllegalArgumentException("La capacidad del vehículo es obligatoria");
        }
        ge.agregar( new Vehiculo(txtUno.getText(), txtDos.getText(), asientos));
    }

    public void cargarResumen(GestorEntidades ge) {
        listaEntidades.setText(ge.generarResumen());
    }

    public void actualizarResumen(GestorEntidades ge) {
        listaEntidades.setText(ge.generarResumen());
        limpiarCampos();
    }

    public void nuevaSeleccionEntidad() {
        String entidadSeleccionada = cmbTipo.getSelectedItem().toString();
        if (entidadSeleccionada.equals("Guía")) {
            lblUno.setText("Nombre:");
            lblDos.setText("Empresa:");
            lblTres.setText("Especialidad:");
        } else if (entidadSeleccionada.equals("Colaborador Externo")) {
            lblUno.setText("Nombre:");
            lblDos.setText("Empresa:");
            lblTres.setText("Trabajo:");
        } else if (entidadSeleccionada.equals("Vehículo")) {
            lblUno.setText("Marca:");
            lblDos.setText("Modelo:");
            lblTres.setText("Capacidad:");
        }
    }
}
