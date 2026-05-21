package edu.upc.eetac.dsa.db.orm.model;

public class User {

    private int id;
    private String nombre;
    private String password;
    private String mail;
    private int monedas = 500;
    private int nivel=1;
    private int ataque=10;
    private int defensa=5;
    private int resistencia=5;

    // 1. Constructor vacío (¡Obligatorio para que el ORM funcione!)
    public User() {
    }

    // 2. Constructor normal para tus pruebas
    public User(String nombre, String password, String correo) {
        this.nombre = nombre;
        this.password = password;
        this.mail = correo;
    }

    // 3. Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMonedas() { return monedas; }
    public void setMonedas(int monedas) { this.monedas = monedas; }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }
}