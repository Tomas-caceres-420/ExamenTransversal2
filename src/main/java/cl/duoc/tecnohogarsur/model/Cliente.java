package cl.duoc.tecnohogarsur.model;


public class Cliente {

    private int id;
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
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

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }
        String limpio = rut.trim().replace(".", "").toUpperCase();
        // El RUT debe tener 7 u 8 digitos, un guion y el digito verificador (un numero o la letra K)
        boolean formatoValido = true;
        int posicionGuion = limpio.indexOf("-");
        if (posicionGuion != 7 && posicionGuion != 8) {
            formatoValido = false;
        } else if (limpio.length() != posicionGuion + 2) {
            formatoValido = false;
        } else {
            String numeros = limpio.substring(0, posicionGuion);
            char digito = limpio.charAt(limpio.length() - 1);
            if (soloDigitos(numeros) == false) {
                formatoValido = false;
            }
            if (soloDigitos(String.valueOf(digito)) == false && digito != 'K') {
                formatoValido = false;
            }
        }
        if (formatoValido == false) {
            throw new IllegalArgumentException("El RUT no tiene un formato válido. Use 12.345.678-5 o 12345678-5.");
        }

        String cuerpo = limpio.substring(0, limpio.length() - 2);
        char dvIngresado = limpio.charAt(limpio.length() - 1);

        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma = suma + (cuerpo.charAt(i) - '0') * multiplicador;
            multiplicador++;
            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }
        int resto = 11 - (suma % 11);
        char dvCalculado;
        if (resto == 11) {
            dvCalculado = '0';
        } else if (resto == 10) {
            dvCalculado = 'K';
        } else {
            dvCalculado = (char) ('0' + resto);
        }
        if (dvIngresado != dvCalculado) {
            throw new IllegalArgumentException("El dígito verificador del RUT no es correcto.");
        }
        this.rut = limpio;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        String limpio = telefono.trim();
        if (limpio.length() != 9 || soloDigitos(limpio) == false) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos numéricos (ejemplo: 987654321).");
        }
        this.telefono = limpio;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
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
