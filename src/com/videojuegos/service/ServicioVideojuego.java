package com.videojuegos.service;

import com.videojuegos.model.Videojuego;
import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class ServicioVideojuego {

    // *** Cambia esta URL por la de tu backend en render.com ***
    private static final String URL_BASE = "https://practica-ii-rehv.onrender.com/videojuegos";

    public List<Videojuego> obtenerTodos() throws Exception {
        URL url = new URL(URL_BASE);
        HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
        conexion.setRequestMethod("GET");
        conexion.setRequestProperty("Accept", "application/json");

        if (conexion.getResponseCode() != 200)
            throw new Exception("Error GET: HTTP " + conexion.getResponseCode());

        String respuesta = leerRespuesta(conexion);
        return parsearLista(respuesta);
    }

    public Videojuego crear(Videojuego videojuego) throws Exception {
        URL url = new URL(URL_BASE);
        HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
        conexion.setRequestMethod("POST");
        conexion.setRequestProperty("Content-Type", "application/json");
        conexion.setRequestProperty("Accept", "application/json");
        conexion.setDoOutput(true);

        String cuerpo = aJson(videojuego);
        try (OutputStream salida = conexion.getOutputStream()) {
            salida.write(cuerpo.getBytes("UTF-8"));
        }

        int codigoRespuesta = conexion.getResponseCode();
        if (codigoRespuesta != 200 && codigoRespuesta != 201)
            throw new Exception("Error POST: HTTP " + codigoRespuesta);

        return parsearUno(leerRespuesta(conexion));
    }

    public Videojuego actualizar(int id, Videojuego videojuego) throws Exception {
        URL url = new URL(URL_BASE + "/" + id);
        HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
        conexion.setRequestMethod("PUT");
        conexion.setRequestProperty("Content-Type", "application/json");
        conexion.setRequestProperty("Accept", "application/json");
        conexion.setDoOutput(true);

        String cuerpo = aJson(videojuego);
        try (OutputStream salida = conexion.getOutputStream()) {
            salida.write(cuerpo.getBytes("UTF-8"));
        }

        if (conexion.getResponseCode() != 200)
            throw new Exception("Error PUT: HTTP " + conexion.getResponseCode());

        return parsearUno(leerRespuesta(conexion));
    }

    public void eliminar(int id) throws Exception {
        URL url = new URL(URL_BASE + "/" + id);
        HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
        conexion.setRequestMethod("DELETE");

        int codigoRespuesta = conexion.getResponseCode();
        if (codigoRespuesta != 200 && codigoRespuesta != 204)
            throw new Exception("Error DELETE: HTTP " + codigoRespuesta);
    }

    // ── Utilidades privadas ────────────────────────────────────────

    private String leerRespuesta(HttpURLConnection conexion) throws IOException {
        InputStream flujo = (conexion.getResponseCode() < 400)
                ? conexion.getInputStream() : conexion.getErrorStream();
        BufferedReader lector = new BufferedReader(new InputStreamReader(flujo, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String linea;
        while ((linea = lector.readLine()) != null) sb.append(linea);
        lector.close();
        return sb.toString();
    }

    private String aJson(Videojuego v) {
        return String.format(
            "{\"nombre\":\"%s\",\"plataforma\":\"%s\",\"genero\":\"%s\",\"lanzamiento\":\"%s\"}",
            escapar(v.getNombre()), escapar(v.getPlataforma()),
            escapar(v.getGenero()), escapar(v.getLanzamiento())
        );
    }

    private String escapar(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private List<Videojuego> parsearLista(String json) {
        List<Videojuego> lista = new ArrayList<>();
        json = json.trim();
        if (json.equals("[]") || json.isEmpty()) return lista;
        json = json.substring(1, json.length() - 1).trim();
        for (String objeto : dividirObjetos(json)) {
            lista.add(parsearUno(objeto));
        }
        return lista;
    }

    private List<String> dividirObjetos(String json) {
        List<String> resultado = new ArrayList<>();
        int profundidad = 0, inicio = 0;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') profundidad++;
            else if (c == '}') {
                profundidad--;
                if (profundidad == 0) {
                    resultado.add(json.substring(inicio, i + 1).trim());
                    inicio = i + 2;
                }
            }
        }
        return resultado;
    }

    public Videojuego parsearUno(String json) {
        Videojuego v = new Videojuego();
        v.setId(convertirInt(extraerValor(json, "id")));
        v.setNombre(extraerValor(json, "nombre"));
        v.setPlataforma(extraerValor(json, "plataforma"));
        v.setGenero(extraerValor(json, "genero"));
        v.setLanzamiento(extraerValor(json, "lanzamiento"));
        return v;
    }

    private String extraerValor(String json, String clave) {
        String busqueda = "\"" + clave + "\"";
        int indice = json.indexOf(busqueda);
        if (indice < 0) return "";
        int dospuntos = json.indexOf(":", indice + busqueda.length());
        if (dospuntos < 0) return "";
        int inicio = dospuntos + 1;
        while (inicio < json.length() && json.charAt(inicio) == ' ') inicio++;
        if (inicio >= json.length()) return "";
        char primero = json.charAt(inicio);
        if (primero == '"') {
            int fin = inicio + 1;
            while (fin < json.length() && !(json.charAt(fin) == '"' && json.charAt(fin - 1) != '\\')) fin++;
            return json.substring(inicio + 1, fin);
        } else {
            int fin = inicio;
            while (fin < json.length() && json.charAt(fin) != ',' && json.charAt(fin) != '}') fin++;
            return json.substring(inicio, fin).trim();
        }
    }

    private int convertirInt(String texto) {
        try { return Integer.parseInt(texto.trim()); } catch (Exception e) { return 0; }
    }
}
