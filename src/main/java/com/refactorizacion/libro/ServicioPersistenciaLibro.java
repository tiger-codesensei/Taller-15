package com.refactorizacion.libro;
public class ServicioPersistenciaLibro {
    public void guardarEnBaseDeDatos(Libro libro) {
        if (libro == null || libro.getIsbn().isEmpty()) return;
        System.out.println("Guardando en BD el libro con ISBN: " + libro.getIsbn());
    }
}
