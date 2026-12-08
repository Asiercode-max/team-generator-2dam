
package caai.teamgenerator;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static String[] miembros = {"Aaron","Asier","Iker","Cesar"};

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {

            System.out.println("===============================");
            System.out.println("       TEAM GENERATOR");
            System.out.println("===============================");
            System.out.println("Equipo: CAAI");
            System.out.println("1. Ver miembros");
            System.out.println("2. Ver tecnologías");
            System.out.println("3. Ver información del proyecto");
            System.out.println("4. Ver asignaturas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
    
            opcion = leerOpcion(teclado);
            switch (opcion) {
                case 1:
                    listarMiembros();
                    break;

                case 2:
                    verTecnologias();
                    break;

                case 3:
                    verInformacion();
                    break;

                case 4:
                    verAsignaturas();
                    break;

                case 5:
                    verEstadisticas();
                    break;
                
                case 0:
                    break;

                default:
                    System.out.println("Opcion no valida. Elige entre 0 y 3.");
                    break;
            }
            System.out.println();
            teclado.close();
        }
    }


    public static void listarMiembros() {
        System.out.println("-------------------------------------");
        System.out.println("       LISTADO MIEMBROS");
        System.out.println("---------------------------------------");
        Arrays.stream(miembros).forEach(System.out::println);
    }

    public static void verInformacion() {
        System.out.println("-------------------------------------");
        System.out.println("       INFORMACION DEL PROYECTO");
        System.out.println("---------------------------------------");

        System.out.println("Nombre: CAAI");
        System.out.println("Proyecto: Team Generator");
        System.out.println("Version 2.0");
        System.out.println("Curso: 2º DAM - Proyecto Intermodular");
        System.out.println("Objetivo: Crear una aplicacion Java");
        System.out.println("Herramientas: Java, Maven, Git y GitHub");
        System.out.println("Integrantes: " + String.join(", ", miembros));

        System.out.println("--------------------------------");
        System.out.println("Desarrollado por el equipo CAAI");
        System.out.println("--------------------------------");
    }
    public static void verTecnologias() {

        System.out.println("-----------------------");
        System.out.println("    TECNOLOGIAS");
        System.out.println("-----------------------");

        System.out.println("Asier: Java, Kotlin, Python, C#, SQL");
        System.out.println("Aaron: Java, Kotlin, Python, C#, SQL");
        System.out.println("Cesar: Java, Kotlin, Python, C#, SQL");
        System.out.println("Iker: Java, Kotlin, Python, C#, SQL");



        public static void verEstadisticas() {
            System.out.println("-------------------------------------");
            System.out.println("       ESTADISTICAS DEL EQUIPO");
            System.out.println("-------------------------------------");
            if (miembros!=null||miembros.length > 0) {
                System.out.println("No hay datos de miembros registrados");
                return;
            }
            System.out.println("Total miembros: "+ miembros.length);
            int recuento = 0;
            for (int i = 0; i < miembros.length; i++) {
                if(miembros[i].startsWith("A")){
                    recuento++;
                }
            }
            if(recuento>0){
                System.out.println("Total miembros con letra A: "+ recuento);
            }
        }
}

    public static int leerOpcion(Scanner teclado) {
        while (true) {
            String entrada = teclado.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Introduce un número: ");
            }
        }
    }
    
    public static void verAsignaturas() {

        System.out.println("-------------------------------------");
        System.out.println("       ASIGNATURAS DE 2º DAM");
        System.out.println("-------------------------------------");
        String[] asignaturas = {
            "Acceso a Datos",
            "Desarrollo de Interfaces",
            "Programación Multimedia y Dispositivos Móviles",
            "Programación de Servicios y Procesos",
            "Sistemas de Gestión Empresarial",
            "Proyecto Intermodular"
        };

        for (int i = 0; i < asignaturas.length; i++) {
            System.out.println(asignaturas[i]);
        }

    }    

}
