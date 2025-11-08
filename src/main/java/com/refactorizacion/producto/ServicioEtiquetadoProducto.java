package com.refactorizacion.producto;
public class ServicioEtiquetadoProducto {
    public void generarEtiqueta(Producto producto) {
        if (producto == null || producto.getNombre().isEmpty()) return;
        System.out.println("Etiqueta impresa para: " + producto.getNombre());
    }
}
