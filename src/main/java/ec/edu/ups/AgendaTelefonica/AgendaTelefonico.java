/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.AgendaTelefonica;
import ec.edu.ups.AgendaTelefonica.clases.OperadoraTelefonica;
import ec.edu.ups.AgendaTelefonica.clases.Persona;
import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class AgendaTelefonico {

    public static void main (String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<Persona> personas = new ArrayList<>();
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList<>();
        
        int opcion;
        
        do{
            System.out.println("MENU PRINCIPAL");
            System.out.println("1. registrar contactos");
            System.out.println("2. registrar operadoras");
            System.out.println("3. registrar telefonos(no implementado)");
            System.out.println("4. salir");
            System.out.println("seleccione una opcion del 1 al 4: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            if (opcion == 1){
                registrarPersona(scanner, personas);
            }else if (opcion == 2){
                registarOperadora(scanner, operadoras);
            }else if (opcion == 3){
                System.out.println("Aun no implementaddo");
            }else if (opcion == 4){
                System.out.println("saliendo...");
            }else {
                System.out.println("opcion no valida");
            }
        }while (opcion != 4);
      }
    
        public static void registrarPersona(Scanner scanner, ArrayList<Persona>lista){
            System.out.print("Cedula: ");
            String cedula = scanner.nextLine();
            
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Año de nacimiento: ");
            int year = scanner.nextInt();
            
            System.out.print("Mes de nacimiento: ");
            int mes = scanner.nextInt();
            
            System.out.print("dia de nacimiento: ");
            int dia = scanner.nextInt();
            scanner.nextLine();
            
            Date fecha = new Date(year - 1900,mes -1, dia);
            
            Persona persona = new Persona(cedula,nombre,fecha);
            lista.add(persona);
            
            System.out.println("Persona registrada");
       }
        
        public static void registarOperadora(Scanner scanner, ArrayList<OperadoraTelefonica> lista){
            
            System.out.println("Codigo: ");
            int code = scanner.nextInt();
            scanner.nextLine();
            
            System.out.println("Nombre: ");
            String nombre = scanner.nextLine();
            
            OperadoraTelefonica operadora = new OperadoraTelefonica(code,nombre);
            lista.add(operadora);
            
            System.out.println("Operadora registrada");
        }

   
    }
    
     
        
/*
        Date fechaDeNacimientoUno = new Date(2000 , 0, 15);
        Persona personaUno = new Persona("010101", "Pepito Perez", fechaDeNacimientoUno);
        
        //creo un objeto operadoraTelefonica
        OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1, "claro");
        
        //creo un objeto telefono que contiene el objeto persona y el objeto operadora
        Telefono telefonoUno = new Telefono(99999999, "movil", personaUno, operadoraUno);
        System.out.println("Datos del telefonoUno: " + telefonoUno);
        /*
        System.out.println("Datos del telefono");
        System.out.println("numero telefonico: " + telefonoUno.getNumero());
        System.out.println("De tipo: " + telefonoUno.getTipo());
        System.out.println("Datos de la persona");
        System.out.println("cedula: " + personaUno.getCedula());
        System.out.println("Nombre: " + personaUno.getNombre());
        System.out.println("fecha de nacimiento: " + personaUno.getFechaNacimiento());
        System.out.println("datos de la operadora");
        System.out.println("Codigo: " + operadoraUno.getCode());
        System.out.println("Nombre de la operadora: " + operadoraUno.getNombre());
    
    
        
        //manejo de listas en java
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
        Scanner entrada = new Scanner(System.in);
        String continuar = "N";
        
        do{
            System.out.println("Ingresa el codigo de la operadora");
            int codigo = entrada.nextInt();
            System.out.println("Ingrese el nombre de la operadora");
            String nombre = entrada.next();
            
            OperadoraTelefonica operadora = new OperadoraTelefonica();
            operadora.setCode(codigo);
            operadora.setNombre(nombre);
            operadoras.add(operadora);
            
            System.out.println("desea ingresar otra operadora? (S/N)");
            continuar = entrada.next();
            
        }while(continuar.equalsIgnoreCase("S"));
        
        for(OperadoraTelefonica operadorita : operadoras){
            System.out.println(operadorita);
            
        }
        //Menu
        // 1. Registar contactos (implementar)
        //2. Registrar Operadoras (implemetar)
        //3. Registrar Telefonos (no implementar)
        //4. Salir
        
        //Subir a github (enlace publicado en teams)
    
    }
    
}*/
