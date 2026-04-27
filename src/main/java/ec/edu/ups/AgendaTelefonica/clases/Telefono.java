    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.AgendaTelefonica.clases;

/**
 *
 * @author USER
 */
public class Telefono {
    private int numero;
    private String tipo;
    private Persona unaPersona;
    private OperadoraTelefonica unaOperadora;

    public Telefono(int numero, String tipo, Persona unaPersona, OperadoraTelefonica unaOperadora) {
        this.numero = numero;
        this.tipo = tipo;
        this.unaPersona = unaPersona;
        this.unaOperadora = unaOperadora;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Persona getUnaPersona() {
        return unaPersona;
    }

    public void setUnaPersona(Persona unaPersona) {
        this.unaPersona = unaPersona;
    }

    public OperadoraTelefonica getUnaOperadora() {
        return unaOperadora;
    }

    public void setUnaOperadora(OperadoraTelefonica unaOperadora) {
        this.unaOperadora = unaOperadora;
    }
    
    @Override
    public String toString(){
        String resultado = "Datos del telefono: \n";
        resultado += "numero de telefono: " + numero + "\n";
        resultado += "Tipo de telefono: " + tipo + "\n";
        resultado += "Nombre de la persona: " + unaPersona.getNombre() + "\n";
        resultado += "Nombre de la Operadora: " + unaOperadora.getNombre() + "\n";
        
        return resultado;
    }
    
    
    
}
