package com.refactorizacion.usuario;
public class ServicioAutenticacion {
    public boolean autenticar(Usuario usuario, String contrasenaIngresada) {
        if (usuario == null || contrasenaIngresada == null) return false;
        return usuario.getContrasena().equals(contrasenaIngresada);
    }
}
