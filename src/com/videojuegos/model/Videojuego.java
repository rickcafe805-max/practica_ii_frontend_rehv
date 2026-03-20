package com.videojuegos.model;

public class Videojuego {
    private int id;
    private String nombre;
    private String plataforma;
    private String genero;
    private String lanzamiento;

    public Videojuego() {}

    public Videojuego(int id, String nombre, String plataforma, String genero, String lanzamiento) {
        this.id = id;
        this.nombre = nombre;
        this.plataforma = plataforma;
        this.genero = genero;
        this.lanzamiento = lanzamiento;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getLanzamiento() { return lanzamiento; }
    public void setLanzamiento(String lanzamiento) { this.lanzamiento = lanzamiento; }
}
