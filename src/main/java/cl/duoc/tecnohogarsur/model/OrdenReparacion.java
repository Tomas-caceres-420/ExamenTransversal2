package cl.duoc.tecnohogarsur.model;


public abstract class OrdenReparacion implements EvaluadorGarantia {

    public static final String[] ESTADOS = { "Ingresada", "En diagnostico", "Reparada", "Entregada" };

    private int id;
    private String codigo;
    private String estado;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private int diasGarantia;
    private Cliente cliente;

    protected OrdenReparacion(String codigo, String marca, String modelo, int anioFabricacion, int diasGarantia) {
        setCodigo(codigo);
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setDiasGarantia(diasGarantia);
        this.estado = ESTADOS[0]; // toda orden nueva parte en Ingresada
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (id != 0) {
            throw new IllegalArgumentException("El código no se puede modificar una vez registrado.");
        }
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        String limpio = codigo.trim().toUpperCase();
        if (limpio.length() != 8 || limpio.startsWith("ORD-") == false || soloDigitos(limpio.substring(4)) == false) {
            throw new IllegalArgumentException("El código debe tener el formato ORD-XXXX con 4 dígitos (ejemplo: ORD-1024).");
        }
        this.codigo = limpio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = validarOpcion(estado, ESTADOS, "El estado");
    }

    public void avanzarEstado() {
        int posicion = 0;
        for (int i = 0; i < ESTADOS.length; i++) {
            if (ESTADOS[i].equals(estado)) {
                posicion = i;
            }
        }
        if (posicion == ESTADOS.length - 1) {
            throw new IllegalArgumentException("La orden " + codigo + " ya está en el estado final (Entregada).");
        }
        estado = ESTADOS[posicion + 1];
    }

    public boolean estaEntregada() {
        return estado.equals(ESTADOS[ESTADOS.length - 1]);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < 1990 || anioFabricacion > 2026) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1990 y 2026.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public int getDiasGarantia() {
        return diasGarantia;
    }

    public void setDiasGarantia(int diasGarantia) {
        if (diasGarantia < 0 || diasGarantia > 1095) {
            throw new IllegalArgumentException("Los días de garantía deben estar entre 0 y 1095.");
        }
        this.diasGarantia = diasGarantia;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("La orden debe tener un cliente.");
        }
        this.cliente = cliente;
    }

    @Override
    public boolean tieneGarantiaVigente() {
        return diasGarantia > 0;
    }

    @Override
    public String obtenerResumenCobertura() {
        if (tieneGarantiaVigente()) {
            return "Cobertura vigente: quedan " + diasGarantia + " días de garantía de fábrica.";
        }
        return "Sin cobertura: la garantía de fábrica está vencida.";
    }

    public abstract String getTipo();

    public abstract String describirArtefacto();

    public abstract double calcularCostoEstimado();

    protected static String validarOpcion(String valor, String[] opciones, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nombreCampo + " es obligatorio.");
        }
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equalsIgnoreCase(valor.trim())) {
                return opciones[i];
            }
        }
        throw new IllegalArgumentException(nombreCampo + " debe ser una de estas opciones: "
                + String.join(", ", opciones) + ".");
    }

    // Devuelve true si el texto tiene solo digitos del 0 al 9
    private boolean soloDigitos(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            if (letra < '0' || letra > '9') {
                return false;
            }
        }
        return true;
    }
}
