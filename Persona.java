import java.util.Scanner;

public class Persona{
    //Atributos
    String nombre;
    String apellidoPaterno;
    String apellidoMaterno;
    int edad; 

    //metodos
    void mostrarPersona(){
        System.out.println("Nombre: " +nombre);
        System.out.println("Apellido Paterno: " +apellidoPaterno);
        System.out.println("Apellido Materno: " +apellidoMaterno);
        System.out.println("Edad: " +edad);
    }

    // void leerPersona(String _nombre, int _edad){
    //     Scanner entrada = new Scanner(System.in);
    //     System.out.println("Introduce tu nombre: ");
    //     _nombre = entrada.nextLine();
    //     System.out.println("Introduce tu edad: ");
    //     _edad = entrada.nextInt();
    // }

    public static void main(String[] args) {
        var persona1 = new Persona();
        persona1.nombre = "andrea";
        persona1.apellidoPaterno = "noguez";
        persona1.apellidoMaterno = "almaguer";
        persona1.edad = 28;
        persona1.mostrarPersona();
    }
}