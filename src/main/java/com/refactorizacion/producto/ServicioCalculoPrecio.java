package com.refactorizacion.producto;
public class ServicioCalculoPrecio {
    private static final double IMPUESTO = 0.19;
    public double calcularPrecioFinal(Producto producto) {
        if (producto == null || producto.getPrecioBase() < 0) return 0.0;
        double impuesto = producto.getPrecioBase() * IMPUESTO;
        return producto.getPrecioBase() + impuesto;
    }
}
