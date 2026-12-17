/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

/**
 *
 * @author YSER
 */
public class Estudiante {

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }
     String nombre;
    String apellido;
    int cedula;
    
    Estudiante (){
    }
    
    Estudiante (String nombre,String apellido){
    this.nombre = nombre;
    this.apellido = apellido;
    }
    
    Estudiante (String n, String a, int c){
        this.nombre=n;
        this.apellido=a; 
        this.cedula = c;
            }
    
    public void imprimir (){
        System.out.println("El nombre: " + nombre +"su apellido: "+ "su cédula"+ cedula);
    }
    
    public void imprimirCedula(){
        System.out.println("La cedula del estudiante es: " +cedula);
    }    
}
