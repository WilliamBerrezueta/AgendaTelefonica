/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.AgendaTelefonica.clases;

/**
 *
 * @author USER
 */
public class OperadoraTelefonica {
    
    private int code;
    private String nombre;

    public OperadoraTelefonica(int code, String nombre) {
        this.code = code;
        this.nombre = nombre;
    }
    public OperadoraTelefonica(){
        
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "OperadoraTelefonica{" + "code=" + code + ", nombre=" + nombre + '}';
    }

}

