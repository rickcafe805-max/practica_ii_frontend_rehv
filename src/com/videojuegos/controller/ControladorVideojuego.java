package com.videojuegos.controller;

import com.videojuegos.model.Videojuego;
import com.videojuegos.service.ServicioVideojuego;
import com.videojuegos.view.VentanaVideojuegos;
import java.util.List;
import javax.swing.JOptionPane;

public class ControladorVideojuego {

    private final VentanaVideojuegos ventana;
    private final ServicioVideojuego servicio;

    public ControladorVideojuego(VentanaVideojuegos ventana) {
        this.ventana  = ventana;
        this.servicio = new ServicioVideojuego();

        ventana.agregarListenerGuardar(evento    -> accionGuardar());
        ventana.agregarListenerMostrar(evento    -> accionMostrar());
        ventana.agregarListenerActualizar(evento -> accionActualizar());
        ventana.agregarListenerEliminar(evento   -> accionEliminar());
    }

    private void accionGuardar() {
        Videojuego videojuego = ventana.obtenerDatosFormulario();
        if (videojuego.getNombre().isEmpty()) {
            ventana.mostrarError("El campo Nombre es obligatorio.");
            return;
        }
        try {
            servicio.crear(videojuego);
            ventana.mostrarMensaje("Videojuego guardado correctamente.");
            ventana.limpiarFormulario();
            accionMostrar();
        } catch (Exception excepcion) {
            ventana.mostrarError("Error al guardar:\n" + excepcion.getMessage());
        }
    }

    private void accionMostrar() {
        try {
            List<Videojuego> lista = servicio.obtenerTodos();
            ventana.actualizarTabla(lista);
        } catch (Exception excepcion) {
            ventana.mostrarError("Error al obtener la lista:\n" + excepcion.getMessage());
        }
    }

    private void accionActualizar() {
        int id = ventana.obtenerIdSeleccionado();
        if (id <= 0) {
            ventana.mostrarError("Selecciona un videojuego de la tabla o ingresa su ID.");
            return;
        }
        Videojuego videojuego = ventana.obtenerDatosFormulario();
        if (videojuego.getNombre().isEmpty()) {
            ventana.mostrarError("El campo Nombre es obligatorio.");
            return;
        }
        try {
            servicio.actualizar(id, videojuego);
            ventana.mostrarMensaje("Videojuego actualizado correctamente.");
            ventana.limpiarFormulario();
            accionMostrar();
        } catch (Exception excepcion) {
            ventana.mostrarError("Error al actualizar:\n" + excepcion.getMessage());
        }
    }

    private void accionEliminar() {
        int id = ventana.obtenerIdSeleccionado();
        if (id <= 0) {
            ventana.mostrarError("Selecciona un videojuego de la tabla o ingresa su ID.");
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(
            null,
            "¿Eliminar el videojuego con ID " + id + "?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );
        if (confirmacion != JOptionPane.YES_OPTION) return;
        try {
            servicio.eliminar(id);
            ventana.mostrarMensaje("Videojuego eliminado correctamente.");
            ventana.limpiarFormulario();
            accionMostrar();
        } catch (Exception excepcion) {
            ventana.mostrarError("Error al eliminar:\n" + excepcion.getMessage());
        }
    }
}
