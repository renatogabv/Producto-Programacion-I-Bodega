package com.bodega.sistemabodega;

import com.bodega.sistemabodega.util.Validador;

public class Cliente extends EntidadComercial {

    public Cliente(String dni, String nombre) {
        super(dni, nombre);
    }

    public Cliente(String dni, String nombre, String telefono) {
        super(dni, nombre, telefono);
    }

    @Override
    public void setDocumento(String dni) {
        String limpio = (dni == null) ? null : dni.trim();
        if (!Validador.esDni(limpio)) {
            throw new IllegalArgumentException("DNI invalido, debe tener 8 digitos");
        }
        this.documento = limpio;
    }
    
    @Override
    public String generarResumen() {
        return "[CLIENTE] " + getNombre()
                    + " | DNI: " + getDocumento()
                    + " | Tel: "  + (getTelefono() != null ? getTelefono(): "Sin telefono");
    }
    @Override
    public String toString() {
        return "Cliente{ "
                + "DNI = " + getDocumento()
                + ", nombre = " + getNombre()
                + ", telefono = " + (getTelefono() != null ? getTelefono() : "Sin telefono")
                + " }";
    }
}
