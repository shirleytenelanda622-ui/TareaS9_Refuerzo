package TareaPractica;

import java.util.Objects;

public class Cliente extends Persona{
    private int codigoCliente;
    private String tipoMembresia;

    public Cliente(String nombre, String correo, int edad, int codigoCliente, String tipoMembresia) {
        super(nombre, correo, edad);
        this.codigoCliente = codigoCliente;
        setTipoMembresia(tipoMembresia);
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public void setCodigoCliente(int codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public void setTipoMembresia(String tipoMembresia) {
        if(!tipoMembresia.equalsIgnoreCase("Gold") && !tipoMembresia.equalsIgnoreCase("Silver") && !tipoMembresia.equalsIgnoreCase("Premium")){
            throw new IllegalArgumentException("Tipo de membresia inválido");
        }
        this.tipoMembresia = tipoMembresia;
    }
    @Override
    public String toString(){
        return super.toString() + " | Codigo cliente: " + codigoCliente + " | Tipo de membresia: " + tipoMembresia;
    }
    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || getClass() != o.getClass()){
            return false;
        }
        Cliente cliente = (Cliente) o;
        return codigoCliente == cliente.codigoCliente;
    }
    @Override
    public int hashCode(){
        return Objects.hash(codigoCliente);
    }
}
