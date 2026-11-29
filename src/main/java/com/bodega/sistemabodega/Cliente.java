package com.bodega.sistemabodega;

import com.bodega.sistemabodega.util.Validador;

public class Cliente extends EntidadComercial {
    
private double fiado;

    public Cliente(String dni, String nombre) {
        super(dni, nombre);
    }

    public Cliente(String dni, String nombre, String telefono) {
        super(dni, nombre, telefono);
        this.fiado = 0.0;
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
    public boolean validarDocumento() {
        return Validador.esDni(documento);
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
