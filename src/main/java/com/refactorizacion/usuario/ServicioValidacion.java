package com.refactorizacion.usuario;
public class ServicioValidacion {
    public boolean validarEmail(Usuario usuario) {
        if (usuario == null || usuario.getEmail() == null) return false;
        return usuario.getEmail().contains("@");
    }
    public boolean validarContrasenaSegura(Usuario usuario) {
        if (usuario == null || usuario.getContrasena() == null) return false;
        return usuario.getContrasena().length() >= 8;
    }
}
