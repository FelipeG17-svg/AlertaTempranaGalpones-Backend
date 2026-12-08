package com.example.galpones.model;

/**
 * Roles de usuario. Cada constante sobrescribe los metodos abstractos con sus
 * propios privilegios (polimorfismo): quien usa un Rol solo pregunta
 * "puedeEditarGalpones()" y cada rol responde distinto.
 */
public enum Rol {

    ADMINISTRADOR {
        @Override public boolean puedeEditarGalpones() { return true; }
        @Override public boolean puedeGestionarUsuarios() { return true; }
        @Override public boolean puedeRegistrarAcciones() { return true; }
    },
    SUPERVISOR {
        @Override public boolean puedeEditarGalpones() { return true; }
        @Override public boolean puedeGestionarUsuarios() { return false; }
        @Override public boolean puedeRegistrarAcciones() { return true; }
    },
    OPERARIO {
        @Override public boolean puedeEditarGalpones() { return false; }
        @Override public boolean puedeGestionarUsuarios() { return false; }
        @Override public boolean puedeRegistrarAcciones() { return true; }
    },
    VETERINARIO {
        @Override public boolean puedeEditarGalpones() { return false; }
        @Override public boolean puedeGestionarUsuarios() { return false; }
        @Override public boolean puedeRegistrarAcciones() { return false; }
    };

    public abstract boolean puedeEditarGalpones();

    public abstract boolean puedeGestionarUsuarios();

    public abstract boolean puedeRegistrarAcciones();
}
