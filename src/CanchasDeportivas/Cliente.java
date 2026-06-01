package CanchasDeportivas;

import java.util.Objects;

public class Cliente {
    private String nombre;
    private String cedula;
    private int edad;
    private String telefono;
    private int horas;

    public Cliente(String nombre, String cedula, int edad, String telefono, int horas) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.telefono = telefono;
        this.horas = horas;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public int getEdad() {
        return edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getHoras() {
        return horas;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCedula(String cedula) {
        if(cedula.length() >= 10){
            this.cedula = cedula;
        }
    }

    public void setEdad(int edad) {
        if(edad < 15 && edad > 60){
            this.edad = edad;
        }
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    @Override
    public String toString(){
        return "Cliente {cedula : " + cedula + ", nombre : " + nombre + ", edad: " + edad + ", telefono: " + telefono + "}";
    }
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if( o == null || getClass() != o.getClass()){
            return false;
        }
        Cliente cliente = (Cliente) o;
        return cedula == cliente.cedula;
    }
    @Override
    public int hashCode(){
        return Objects.hash(cedula);
    }
}
