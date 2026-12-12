package cl.duoc.tecnohogarsur.model;


public class OrdenRefrigerador extends OrdenReparacion {

    public static final String TIPO = "Refrigerador";
    public static final String[] SISTEMAS_FRIO = { "No Frost", "Convencional" };
    private static final double COSTO_BASE = 35000;

    private int capacidadLitros;
    private String sistemaFrio;

    public OrdenRefrigerador(String codigo, String marca, String modelo, int anioFabricacion, int diasGarantia,
            int capacidadLitros, String sistemaFrio) {
        super(codigo, marca, modelo, anioFabricacion, diasGarantia);
        setCapacidadLitros(capacidadLitros);
        setSistemaFrio(sistemaFrio);
    }

    public int getCapacidadLitros() {
        return capacidadLitros;
    }

    public void setCapacidadLitros(int capacidadLitros) {
        if (capacidadLitros < 80 || capacidadLitros > 800) {
            throw new IllegalArgumentException("La capacidad debe estar entre 80 y 800 litros.");
        }
        this.capacidadLitros = capacidadLitros;
    }

    public String getSistemaFrio() {
        return sistemaFrio;
    }

    public void setSistemaFrio(String sistemaFrio) {
        this.sistemaFrio = validarOpcion(sistemaFrio, SISTEMAS_FRIO, "El sistema de frío");
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String describirArtefacto() {
        return capacidadLitros + " litros, sistema " + sistemaFrio;
    }

    @Override
    public double calcularCostoEstimado() {
        double costo = COSTO_BASE;
        if (sistemaFrio.equals("No Frost")) {
            costo += 10000;
        }
        return costo;
    }
}
