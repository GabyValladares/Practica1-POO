/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 *
 * @author hp
 */
public class HolaMundo {
    //MÉTODO MAIN: EJECUTAR O LLAMAR AL INTERPRETE psvm+Tab
    public static void main(String[] args) {
        //sout+Tab Imprimir en consola
//        System.out.println("HOLA MUNDO ");
//        Component parentComponent=null;
        //ABRIR UNA VENTANA EMERGENTE
       // JOptionPane.showMessageDialog(parentComponent, "---------------");
        
        //CREAR OBJETOS(INSTANCIA/COPIA FIEL  DE LA CLASE)
        Saludo o1=new Saludo();
        o1.idioma="Español";
        o1.mensaje="Hola hoy es jueves";
        //o1.autor="Pepito Pérez";
        o1.destinatario="Estudiantes de POO de la Carrera TSDS";
        System.out.println( o1.saludarRetorno());
        
        
    }
    
}
