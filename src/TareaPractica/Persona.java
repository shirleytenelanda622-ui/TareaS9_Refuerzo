package TareaPractica;

public class Persona {
    private String nombre;
    private String correo;
    private int edad;

    public Persona(String nombre, String correo, int edad) {
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        validarCorreo();
        validarEdad();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    @Override
    public String toString(){
        return "Nombre: " + nombre + " | Correo: " + correo + " | Edad: " + edad;
    }
    public String validarCorreo(){
        if(!correo.contains("@")){
            throw new IllegalArgumentException("Correo invalido");
        }
        return correo;
    }
    public int validarEdad(){
        if(edad < 18 || edad > 60){
            throw new IllegalArgumentException("Edad invalido");
        }
        return edad;
    }
}
