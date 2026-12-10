package com.example.listajavier;

public class Videojuego {

    private String titulo;
    private String plataforma;
    private String imagen;
    private int id;

    public Videojuego(int id, String titulo, String plataforma, String imagen) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.imagen = imagen;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getImagen() {
        return imagen;
    }

    public int getId() {
        return id;
    }
}