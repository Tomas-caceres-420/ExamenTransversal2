package cl.duoc.tecnohogarsur.model;


public class OrdenLavadora extends OrdenReparacion {

    public static final String TIPO = "Lavadora";
    public static final String[] TIPOS_CARGA = { "Frontal", "Superior" };
    private static final double COSTO_BASE = 30000;
    private static final double COSTO_POR_KG = 400;

    private int capacidadKg;
    private String tipoCarga;

    public OrdenLavadora(String codigo, String marca, String modelo, int anioFabricacion, int diasGarantia,
            int capacidadKg, String tipoCarga) {
        super(codigo, marca, modelo, anioFabricacion, diasGarantia);
        setCapacidadKg(capacidadKg);
        setTipoCarga(tipoCarga);
    }

    public int getCapacidadKg() {
        return capacidadKg;
    }

    public void setCapacidadKg(int capacidadKg) {
        if (capacidadKg < 5 || capacidadKg > 25) {
            throw new IllegalArgumentException("La capacidad de carga debe estar entre 5 y 25 kg.");
        }
        this.capacidadKg = capacidadKg;
    }

    public String getTipoCarga() {
        return tipoCarga;
    }

    public void setTipoCarga(String tipoCarga) {
        this.tipoCarga = validarOpcion(tipoCarga, TIPOS_CARGA, "El tipo de carga");
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String describirArtefacto() {
        return capacidadKg + " kg, carga " + tipoCarga;
    }

    @Override
    public double calcularCostoEstimado() {
        return COSTO_BASE + COSTO_POR_KG * capacidadKg;
    }
}
