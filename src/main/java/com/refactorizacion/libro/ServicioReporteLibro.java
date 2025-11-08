package com.refactorizacion.libro;
public class ServicioReporteLibro {
    public void generarReporte(Libro libro) {
        if (libro == null || libro.getTitulo().isEmpty()) return;
        System.out.println("Reporte generado para: " + libro.getTitulo());
    }
}
