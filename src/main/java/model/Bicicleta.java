package model;

public class Bicicleta {
    private Integer id;
    private String nombre;
    private String marca;
    private String tipo;
    private String color;
    private Double precio; 
    private Integer estado;

    public Bicicleta(Integer id, String nombre, String marca, String tipo, String color, Double precio, Integer estado) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.tipo = tipo;
        this.color = color;
        this.precio = precio;
        this.estado = estado;
    }

    public Bicicleta(String nombre, String marca, String tipo, String color, Double precio, Integer estado) {
        this.nombre = nombre;
        this.marca = marca;
        this.tipo = tipo;
        this.color = color;
        this.precio = precio;
        this.estado = estado;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public String getTipo() {
        return tipo;
    }

    public String getColor() {
        return color;
    }

    public Double getPrecio() {
        return precio;
    }

    public Integer getEstado() {
        return estado;
    }
}
