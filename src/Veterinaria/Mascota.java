package Veterinaria;

import java.util.Objects;

public class Mascota {
    private String codigo;
    private int edad;
    private String tipo;
    private String nombre;

    public Mascota(String tipo, String nombre, int edad , String codigo) {
        this.codigo = codigo;
        this.edad = edad;
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getEdad() {
        return edad;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setCodigo(String codigo) {
        if(!codigo.isEmpty()) {
            this.codigo = codigo;
        }
    }

    public void setEdad(int edad) {
        if(edad < 0 || edad > 20) {
            this.edad = edad;
        }
    }

    public void setTipo(String tipo) {
        if(tipo.equals("Perro") || tipo.equals("Gato") || tipo.equals("Conjeo") || tipo.equals("Otro")) {
            this.tipo = tipo;
        }
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || getClass() != o.getClass()){
            return false;
        }
        Mascota mascota = (Mascota) o;
        return codigo == mascota.codigo;
    }
    @Override
    public int hashCode(){
        return Objects.hash(codigo);
    }
    @Override
    public String toString(){
        return "Tipo: " + tipo + " | Nombre: " + nombre + " | Edad: " + edad + " | Codigo: " + codigo;
    }
}
