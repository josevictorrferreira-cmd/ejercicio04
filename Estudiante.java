package ejercicio04;

public class Estudiante {
    private String nombre;
    private int edad;
    private double nota;
    static private int totalEstudiantes;

    public Estudiante(String nombre, int edad, double nota) {
        setNombre(nombre);
        setEdad(edad);
        setNota(nota);
        totalEstudiantes++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getNota() {
        return nota;
    }

    public void setNombre(String nombre) {
        if(nombre==null||nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede ser nulo o estar vacio");
        }
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if(edad < 0){
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.edad = edad;
    }

    public void setNota(double nota) {
        if(nota < 0 || nota > 10){
            throw new IllegalArgumentException("La nota debe de estar entre 0 y 10");
        }
        this.nota = nota;
    }

    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nota: " + nota);
    }

    public static int getTotalEstudiantes(){
        return totalEstudiantes;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", nota=" + nota +
                '}';
    }
}
