package cl.duoc.tecnohogarsur;

import cl.duoc.tecnohogarsur.model.Cliente;
import cl.duoc.tecnohogarsur.model.OrdenLavadora;
import cl.duoc.tecnohogarsur.model.OrdenRefrigerador;
import cl.duoc.tecnohogarsur.model.OrdenReparacion;
import cl.duoc.tecnohogarsur.model.OrdenTelevisor;

public class PruebaModelo {

    public static void main(String[] args) {
        try {
            Cliente cliente = new Cliente("12.345.678-5", "Camila Rojas Soto", "987654321");
            System.out.println("Cliente: " + cliente);

            OrdenReparacion[] ordenes = new OrdenReparacion[3];
            ordenes[0] = new OrdenTelevisor("ORD-1024", "Samsung", "UN55AU7000", 2021, 120, 55, "QLED");
            ordenes[1] = new OrdenRefrigerador("ORD-0089", "Fensa", "Nordik 400", 2020, 0, 400, "No Frost");
            ordenes[2] = new OrdenLavadora("ORD-0481", "Mademsa", "Aqua 10", 2019, 45, 10, "Superior");

            for (OrdenReparacion orden : ordenes) {
                orden.setCliente(cliente);
                System.out.println(orden.getCodigo() + " | " + orden.getTipo() + " | " + orden.describirArtefacto()
                        + " | " + orden.getEstado() + " | $" + orden.calcularCostoEstimado());
                System.out.println("    " + orden.obtenerResumenCobertura());
            }

            ordenes[0].avanzarEstado();
            System.out.println("Nuevo estado de ORD-1024: " + ordenes[0].getEstado());

            new OrdenTelevisor("ORD-9999", "LG", "X", 2020, 10, 120, "LED");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
