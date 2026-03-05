package sistema;

import estructuras.*;
import modelo.*;

public class SistemaClinico {

    public static void main(String[] args) {

        System.out.println("===== SISTEMA CLINICA VIDASPLUS =====");

        /*
        =================================
        MODULO A - COLA DE PACIENTES
        =================================
         */

        ColaPacientes cola = new ColaPacientes();

        cola.enqueue(new Paciente("101","Ana Lopez","01/03/2026",2,"Dolor abdominal"));
        cola.enqueue(new Paciente("102","Carlos Perez","01/03/2026",3,"Fiebre"));
        cola.enqueue(new Paciente("103","Laura Diaz","01/03/2026",1,"Accidente"));
        cola.enqueue(new Paciente("104","Pedro Ruiz","01/03/2026",4,"Gripe"));
        cola.enqueue(new Paciente("105","Maria Torres","01/03/2026",2,"Migraña"));
        cola.enqueue(new Paciente("106","Juan Castro","01/03/2026",5,"Dolor muscular"));

        System.out.println("\nAtendiendo pacientes...");

        System.out.println("Paciente atendido: " + cola.dequeue());
        System.out.println("Paciente atendido: " + cola.dequeue());
        System.out.println("Paciente atendido: " + cola.dequeue());

        cola.mostrarCola();


        /*
        =================================
        MODULO B - PILA HISTORIAL
        =================================
         */

        PilaHistorial historial = new PilaHistorial();

        historial.push(new Diagnostico("01/03/2026","Gripe","Acetaminofen","Dr Ramirez"));
        historial.push(new Diagnostico("02/03/2026","Faringitis","Ibuprofeno","Dr Lopez"));
        historial.push(new Diagnostico("03/03/2026","Migraña","Paracetamol","Dra Torres"));
        historial.push(new Diagnostico("04/03/2026","Infeccion","Amoxicilina","Dr Perez"));

        System.out.println("\nUltimo diagnostico registrado:");
        System.out.println(historial.peek());

        System.out.println("\nEliminando ultimo diagnostico...");
        historial.pop();

        System.out.println("\nHistorial actualizado:");
        historial.mostrarHistorial();


        /*
        =================================
        MODULO C - ARBOL DE MEDICOS
        =================================
         */

        BST_Medicos arbol = new BST_Medicos();

        arbol.insertar(new Medico(50,"Dr Ramirez","Medicina General","mañana",40));
        arbol.insertar(new Medico(30,"Dra Lopez","Pediatria","tarde",35));
        arbol.insertar(new Medico(70,"Dr Torres","Cardiologia","mañana",50));
        arbol.insertar(new Medico(20,"Dr Martinez","Traumatologia","noche",25));
        arbol.insertar(new Medico(40,"Dra Diaz","Neurologia","tarde",20));
        arbol.insertar(new Medico(60,"Dr Gomez","Cirugia","mañana",45));
        arbol.insertar(new Medico(80,"Dr Castro","Dermatologia","tarde",30));
        arbol.insertar(new Medico(10,"Dra Perez","Urgencias","noche",60));

        System.out.println("\nRecorrido INORDEN del arbol:");
        arbol.inOrden();

        System.out.println("\nAltura del arbol:");
        System.out.println(arbol.altura());

        System.out.println("\nBusqueda de medico codigo 40:");
        System.out.println(arbol.buscar(40));

        System.out.println("\nBusqueda de medico codigo 99:");
        System.out.println(arbol.buscar(99));
    }
}