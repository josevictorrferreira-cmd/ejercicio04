package ejercicio04;

public class TestEstudiante {
    public static void main (String[] args){
        try {
            Estudiante alumno1 = new Estudiante("Victor" , 24 , 0);
            alumno1.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------");
        try {
            Estudiante alumno2 = new Estudiante("Juan" , 18 , 10);
            alumno2.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------");
        try {
            Estudiante alumno3 = new Estudiante("Raul" , 25 , 10.5);
            alumno3.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------");
        try {
            Estudiante alumno4 = new Estudiante("Pedro" , 24 , -1);
            alumno4.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("-----------------------");
        try {
            Estudiante alumno5 = new Estudiante("Luis" , 30 , 5);
            alumno5.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Total Estudiantes: " + Estudiante.getTotalEstudiantes());
    }
}
