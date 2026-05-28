/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author hp
 */
public class Saludo {

    //a)DECLARAR ATRIBUTOS: 1) DATOS PRIMITIVOS 2) DATOS COMPLEJOS O COMPUESTOS(OBJETOS A+M)
    //VARIABLES GLOBALES
    public String idioma;
    public String mensaje;
    public Autor autor;
    public String destinatario;

    //b) MÉTODOS 1)CONSTRUCTORES 2)ENCAPSULAMIENTO GET Y SET 3) LÓGICA DE NEGOCIO
    //MÉTODOS PUEDEN SER DE RETORNO (TIPO DE DATO PRIMITIVO O COMPLEJO Y DENTRO DEL BLOQUE DE CÓDIGO RETURN)ES DECIR ALMACENAN INFORMACIÓN EN MEMORIA RAM Y
    public String saludarRetorno() {

        return "Mensaje:" + mensaje + "\n" + "Autor:" + autor + "\n"
                + "este mensaje es para:" + destinatario;

    }

    //DE NO RETORNO (VOID)->QUE NO SE ALMACENAN EN LA MEMORIA RAM
    public static void main(String[] args) {
        
        
        Saludo o1 = new Saludo();
        o1.idioma = "Español";
        o1.mensaje = "Hola hoy es jueves";
        //FORMA 1 PERSONALIZACIÓN DE ATRIBUTOS DE UN DATO COMPLEJO
        o1.autor.apellidos="Pérez";
        o1.autor.nombre="Pepito";
        o1.autor.nacionalidad="Ecuatoriano";
        o1.destinatario = "Estudiantes de POO de la Carrera TSDS";
        System.out.println(o1.saludarRetorno());

        //o2
        //FORMA 2 DE PERSONALIZAR DATO COMPLEJO
        Autor a1=new Autor();
        a1.nombre="Poositos";
        Saludo o2 = new Saludo();
        o2.mensaje = "Pimpon es un muneco";
        o2.idioma = "Espanol";
        o2.autor=a1;
        JOptionPane.showMessageDialog(null, o2.saludarRetorno());

    }

}
