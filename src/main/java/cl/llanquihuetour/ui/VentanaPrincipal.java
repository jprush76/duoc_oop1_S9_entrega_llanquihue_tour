package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.*;
import cl.llanquihuetour.model.ColaboradorExterno;
import cl.llanquihuetour.model.Guia;
import cl.llanquihuetour.model.Cliente;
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
import java.awt.CardLayout;

/**
 * Clase de Ventana Principal
 * Muestra la ventana con todos sus componentes.
 */
public class VentanaPrincipal extends JFrame {
    private CardLayout cardLayout;
    private JPanel panelCampos;

    // Campos del Guía
    private JTextField txtGuiaNombre;
    private JTextField txtGuiaRut;
    private JTextField txtGuiaEmpresa;
    private JTextField txtGuiaEspecialidad;

    // Campos del Colaborador Externo
    private JTextField txtColaboradorNombre;
    private JTextField txtColaboradorRut;
    private JTextField txtColaboradorEmpresa;
    private JTextField txtColaboradorTrabajo;

    // Campos del Vehículo
    private JTextField txtVehiculoMarca;
    private JTextField txtVehiculoModelo;
    private JTextField txtVehiculoCapacidad;

    // Campos del Cliente
    private JTextField txtClienteNombre;
    private JTextField txtClienteRut;
    private JTextField txtClienteEmpresa;
    private JTextField txtClienteContactoEmergencia;
    private JTextField txtClienteNecesidadesEspeciales;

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
                new String[]{"Guía", "Vehículo", "Colaborador Externo", "Cliente"}
        );

        restricciones.gridx = 1;
        restricciones.weightx = 1;
        formulario.add(cmbTipo, restricciones);

        cardLayout = new CardLayout();
        panelCampos = new JPanel(cardLayout);

        // Agregar los paneles de las entidades
        panelCampos.add(crearPanelGuia(), "Guía");
        panelCampos.add(crearPanelVehiculo(), "Vehículo");
        panelCampos.add(crearPanelColaborador(), "Colaborador Externo");
        panelCampos.add(crearPanelCliente(), "Cliente");

        // Incorporar CardLayout al formulario
        restricciones.gridx = 0;
        restricciones.gridy = 1;
        restricciones.gridwidth = 2;
        restricciones.weightx = 1;

        formulario.add(panelCampos, restricciones);

        // Botones del formulario
        JButton botonRegistrar = new JButton("Registrar");
        JButton botonLimpiar = new JButton("Limpiar campos");

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 8, 0));
        panelBotones.add(botonRegistrar);
        panelBotones.add(botonLimpiar);

        restricciones.gridx = 0;
        restricciones.gridy = 2; //4
        restricciones.gridwidth = 2;
        restricciones.weightx = 1;

        formulario.add(panelBotones, restricciones);

        // Listeners
        botonLimpiar.addActionListener(e -> limpiarCampos());
        botonRegistrar.addActionListener(e -> registrarEntidad(ge));
        cmbTipo.addActionListener(e -> nuevaSeleccionEntidad());

        return formulario;
    }

    private GridBagConstraints crearRestricciones() {

        GridBagConstraints restricciones = new GridBagConstraints();

        restricciones.insets = new Insets(3, 3, 3, 3);
        restricciones.fill = GridBagConstraints.HORIZONTAL;
        restricciones.anchor = GridBagConstraints.NORTHWEST;

        return restricciones;
    }

    private void agregarEspacioInferior(JPanel panel, int fila) {

        GridBagConstraints restricciones = new GridBagConstraints();

        restricciones.gridx = 0;
        restricciones.gridy = fila;
        restricciones.gridwidth = 2;
        restricciones.weighty = 1;
        restricciones.fill = GridBagConstraints.VERTICAL;

        panel.add(Box.createVerticalGlue(), restricciones);
    }

    /**
     * Metodo que crea el panel del Guia con todos sus campos para agregar.
     * @return JPanel
     */
    private JPanel crearPanelGuia() {

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints restricciones = crearRestricciones();

        txtGuiaNombre = new JTextField(20);
        txtGuiaRut = new JTextField(20);
        txtGuiaEmpresa = new JTextField(20);
        txtGuiaEspecialidad = new JTextField(20);

        agregarCampo(panel, restricciones, new JLabel("Nombre:"), txtGuiaNombre, 0);
        agregarCampo(panel, restricciones, new JLabel("RUT:"), txtGuiaRut, 1);
        agregarCampo(panel, restricciones, new JLabel("Empresa:"), txtGuiaEmpresa, 2);
        agregarCampo(panel, restricciones, new JLabel("Especialidad:"), txtGuiaEspecialidad, 3);
        agregarEspacioInferior(panel, 4);

        return panel;
    }

    /**
     * Metodo que crea el panel del Colaborador con todos sus campos para agregar.
     * @return JPanel
     */
    private JPanel crearPanelColaborador() {

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints restricciones = crearRestricciones();

        txtColaboradorNombre = new JTextField(20);
        txtColaboradorRut = new JTextField(20);
        txtColaboradorEmpresa = new JTextField(20);
        txtColaboradorTrabajo = new JTextField(20);

        agregarCampo(panel, restricciones, new JLabel("Nombre:"), txtColaboradorNombre, 0);
        agregarCampo(panel, restricciones, new JLabel("RUT:"), txtColaboradorRut, 1);
        agregarCampo(panel, restricciones, new JLabel("Empresa:"), txtColaboradorEmpresa, 2);
        agregarCampo(panel, restricciones, new JLabel("Trabajo:"), txtColaboradorTrabajo, 3);
        agregarEspacioInferior(panel, 4);

        return panel;
    }

    /**
     * Metodo que crea el panel del Vehiculo con todos sus campos para agregar.
     * @return JPanel
     */
    private JPanel crearPanelVehiculo() {

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints restricciones = crearRestricciones();

        txtVehiculoMarca = new JTextField(20);
        txtVehiculoModelo = new JTextField(20);
        txtVehiculoCapacidad = new JTextField(20);

        agregarCampo(panel, restricciones, new JLabel("Marca:"), txtVehiculoMarca, 0);
        agregarCampo(panel, restricciones, new JLabel("Modelo:"), txtVehiculoModelo, 1);
        agregarCampo(panel, restricciones, new JLabel("Capacidad:"), txtVehiculoCapacidad, 2);
        agregarEspacioInferior(panel, 3);

        return panel;
    }

    /**
     * Metodo que crea el panel del Cliente con todos sus campos para agregar.
     * @return JPanel
     */
    private JPanel crearPanelCliente() {

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints restricciones = crearRestricciones();

        txtClienteNombre = new JTextField(20);
        txtClienteRut = new JTextField(20);
        txtClienteEmpresa = new JTextField(20);
        txtClienteContactoEmergencia = new JTextField(20);
        txtClienteNecesidadesEspeciales = new JTextField(20);

        agregarCampo(panel, restricciones, new JLabel("Nombre:"), txtClienteNombre, 0);
        agregarCampo(panel, restricciones, new JLabel("RUT:"), txtClienteRut, 1);
        agregarCampo(panel, restricciones, new JLabel("Empresa:"), txtClienteEmpresa, 2);
        agregarCampo(panel, restricciones, new JLabel("Contacto de emergencia:"), txtClienteContactoEmergencia, 3);
        agregarCampo(panel, restricciones, new JLabel("Necesidades especiales:"), txtClienteNecesidadesEspeciales, 4);
        agregarEspacioInferior(panel, 5);

        return panel;
    }

    private void agregarCampo( JPanel panel, GridBagConstraints restricciones, JLabel etiqueta, JTextField campo, int fila) {
        restricciones.gridwidth = 1;
        restricciones.gridx = 0;
        restricciones.gridy = fila;
        restricciones.weightx = 0;
        panel.add(etiqueta, restricciones);

        restricciones.gridx = 1;
        restricciones.weightx = 1;
        panel.add(campo, restricciones);
    }

    /**
     * Metodo de apoyo para limpiar los textboxes
     * @param campos
     */
    private void limpiarTextFields(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    /**
     * Metodo que limpia los campos, dependiendo de la entidad que este seleccionada
     * en el Combobox inicial
     */
    public void limpiarCampos() {
        String entidadSeleccionada = cmbTipo.getSelectedItem().toString();

        switch (entidadSeleccionada) {
            case "Guía":
                limpiarTextFields(
                        txtGuiaNombre,
                        txtGuiaRut,
                        txtGuiaEmpresa,
                        txtGuiaEspecialidad
                );
                txtGuiaNombre.requestFocusInWindow();
                break;

            case "Colaborador Externo":
                limpiarTextFields(
                        txtColaboradorNombre,
                        txtColaboradorRut,
                        txtColaboradorEmpresa,
                        txtColaboradorTrabajo
                );
                txtColaboradorNombre.requestFocusInWindow();
                break;

            case "Vehículo":
                limpiarTextFields(
                        txtVehiculoMarca,
                        txtVehiculoModelo,
                        txtVehiculoCapacidad
                );
                txtVehiculoMarca.requestFocusInWindow();
                break;

            case "Cliente":
                limpiarTextFields(
                        txtClienteNombre,
                        txtClienteRut,
                        txtClienteEmpresa,
                        txtClienteContactoEmergencia,
                        txtClienteNecesidadesEspeciales
                );
                txtClienteNombre.requestFocusInWindow();
                break;
        }
    }

    /**
     * Metodo que carga la información desde los archivos de texto en carpeta resources.
     */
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
        boolean registrado = false;

        if (entidadSeleccionada.equals("Guía")) {
            registrado = agregarGuia(ge);
        } else if (entidadSeleccionada.equals("Colaborador Externo")) {
            registrado = agregarColaborador(ge);
        } else if (entidadSeleccionada.equals("Vehículo")) {
            registrado = agregarVehiculo(ge);
        } else if (entidadSeleccionada.equals("Cliente")) {
            registrado = agregarCliente(ge);
        }

        if (registrado) {
            actualizarResumen(ge);
        }
    }

    private boolean validarCampo(JTextField campo, String mensaje) {
        if (campo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog( this, mensaje,"Error", JOptionPane.ERROR_MESSAGE);
            campo.requestFocusInWindow();
            return false;
        }
        return true;
    }

    /**
     * Metodo que agrega el guia al gestor de entidades
     * @param ge
     * @return
     */
    public boolean agregarGuia(GestorEntidades ge) {
        if (!validarCampo(txtGuiaNombre, "El nombre del Guía es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtGuiaRut, "El RUT del Guía es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtGuiaEmpresa, "La empresa es obligatoria")) {
            return false;
        }

        if (!validarCampo(txtGuiaEspecialidad, "La especialidad es obligatoria")) {
            return false;
        }

        Guia guia = new Guia(
                txtGuiaNombre.getText().trim(),
                txtGuiaRut.getText().trim(),
                txtGuiaEmpresa.getText().trim(),
                txtGuiaEspecialidad.getText().trim()
        );

        ge.agregar(guia);
        return true;
    }

    /**
     * Metodo que agrega el colaborador al gestor de entidades
     * @param ge
     * @return
     */
    public boolean agregarColaborador(GestorEntidades ge) {
        if (!validarCampo(txtColaboradorNombre, "El nombre del Colaborador es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtColaboradorRut, "El RUT del Colaborador es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtColaboradorEmpresa, "La empresa es obligatoria")) {
            return false;
        }

        if (!validarCampo(txtColaboradorTrabajo, "El trabajo es obligatorio")) {
            return false;
        }

        ColaboradorExterno colaborador = new ColaboradorExterno(
                txtColaboradorNombre.getText().trim(),
                txtColaboradorRut.getText().trim(),
                txtColaboradorEmpresa.getText().trim(),
                txtColaboradorTrabajo.getText().trim()
        );

        ge.agregar(colaborador);
        return true;
    }

    /**
     * Metodo que agrega el vehiculo al gestor de entidades
     * @param ge
     * @return
     */
    public boolean agregarVehiculo(GestorEntidades ge) {
        if (!validarCampo(txtVehiculoMarca, "La marca es obligatoria")) {
            return false;
        }

        if (!validarCampo(txtVehiculoModelo, "El modelo es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtVehiculoCapacidad, "La capacidad es obligatoria")) {
            return false;
        }

        int capacidad;

        try {
            capacidad = Integer.parseInt(txtVehiculoCapacidad.getText().trim());
            if (capacidad <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog( this, "La capacidad debe ser un número entero mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
            txtVehiculoCapacidad.requestFocusInWindow();
            return false;
        }

        Vehiculo vehiculo = new Vehiculo(
                txtVehiculoMarca.getText().trim(),
                txtVehiculoModelo.getText().trim(),
                capacidad
        );
        ge.agregar(vehiculo);
        return true;
    }

    /**
     * Metodo que agrega el cliente al gestor de entidades
     * @param ge
     * @return
     */
    public boolean agregarCliente(GestorEntidades ge) {

        if (!validarCampo(txtClienteNombre, "El nombre del Cliente es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtClienteRut, "El RUT del Cliente es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtClienteEmpresa, "La empresa es obligatoria")) {
            return false;
        }

        if (!validarCampo(txtClienteContactoEmergencia, "El contacto de emergencia es obligatorio")) {
            return false;
        }

        if (!validarCampo(txtClienteContactoEmergencia, "Las necesidades especiales son obligatorias")) {
            return false;
        }

        Cliente cliente = new Cliente(
                txtClienteNombre.getText().trim(),
                txtClienteRut.getText().trim(),
                txtClienteEmpresa.getText().trim(),
                txtClienteContactoEmergencia.getText().trim(),
                txtClienteNecesidadesEspeciales.getText().trim()
        );

        ge.agregar(cliente);
        return true;
    }

    public void cargarResumen(GestorEntidades ge) {
        listaEntidades.setText(ge.generarResumen());
    }

    public void actualizarResumen(GestorEntidades ge) {
        listaEntidades.setText(ge.generarResumen());
        limpiarCampos();
    }

    /**
     * Metodo que cambia los campos a mostrar dependiendo de la seleccion en el combobox
     */
    public void nuevaSeleccionEntidad() {
        String entidadSeleccionada = cmbTipo.getSelectedItem().toString();
        cardLayout.show(panelCampos, entidadSeleccionada);
    }
}
