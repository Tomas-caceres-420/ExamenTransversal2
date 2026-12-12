package cl.duoc.tecnohogarsur.model;


public class OrdenTelevisor extends OrdenReparacion {

    public static final String TIPO = "Televisor";
    public static final String[] PANELES = { "LED", "OLED", "QLED" };
    private static final double COSTO_BASE = 25000;

    private int pulgadas;
    private String tipoPanel;

    public OrdenTelevisor(String codigo, String marca, String modelo, int anioFabricacion, int diasGarantia,
            int pulgadas, String tipoPanel) {
        super(codigo, marca, modelo, anioFabricacion, diasGarantia);
        setPulgadas(pulgadas);
        setTipoPanel(tipoPanel);
    }

    public int getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(int pulgadas) {
        if (pulgadas < 24 || pulgadas > 98) {
            throw new IllegalArgumentException("Las pulgadas deben estar entre 24 y 98.");
        }
        this.pulgadas = pulgadas;
    }

    public String getTipoPanel() {
        return tipoPanel;
    }

    public void setTipoPanel(String tipoPanel) {
        this.tipoPanel = validarOpcion(tipoPanel, PANELES, "El tipo de panel");
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String describirArtefacto() {
        return pulgadas + " pulgadas, panel " + tipoPanel;
    }

    @Override
    public double calcularCostoEstimado() {
        double costo = COSTO_BASE;
        if (tipoPanel.equals("OLED")) {
            costo += 8000;
        } else if (tipoPanel.equals("QLED")) {
            costo += 5000;
        }
        return costo;
    }
}
