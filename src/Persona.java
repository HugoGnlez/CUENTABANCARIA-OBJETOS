import java.util.Scanner;

public class Persona {
    Scanner sc = new Scanner(System.in);
    private String nombre;
    private String apellido;
    private int edad;
    private int id;
    private int saldo;

    public Persona(String nombre, String apellido, int edad, int id, int saldo) { // Constructor
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.id = id;
        this.saldo = saldo;
    }

    public void Pantalla() {
        System.out.print("Bienvenido al banco " + nombre + " " + apellido + " ¿Tienes " + edad + " años y tu id del banco es " + id + "? ");
        String decidir = sc.next();

        if (decidir.equalsIgnoreCase("si")) {

            boolean menu = true;
            while (menu) {

                System.out.print("¿Que acción quieres realizar? 1. Ver saldo | 2. Ingresar dinero | 3. Retirar dinero | 4.Salir: ");
                int opcion = sc.nextInt();

                if (opcion == 1) {
                    System.out.println("Tu saldo actualmente es: " + saldo + "€. ");
                    System.out.println("");

                } else if (opcion == 2) {
                    System.out.print("¿Cuánto dinero quieres ingresar? ");
                    int ingreso = sc.nextInt();
                    saldo += ingreso;
                    System.out.println("Has ingresado " + ingreso + ". Tu saldo actual es: " + saldo + "€.");
                    System.out.println("");

                } else if (opcion == 3) {
                    boolean retiro = true;
                    while (retiro) {
                        System.out.print("¿Cuánto dinero quieres retirar? ");
                        int retirar = sc.nextInt();

                        if (retirar > saldo) {
                            System.out.println("No tienes tanto dinero.");

                        } else if (retirar < saldo && retirar > 10000) {
                            System.out.println("Lo sentimos. No permitimos retirar tanto dinero.");

                        } else {
                            saldo -= retirar;
                            System.out.println("Has retirado " + retirar + "€. Tu saldo actual es: " + saldo + "€.");
                            System.out.println("");
                            retiro = false;
                        }
                    }

                } else {
                    System.out.println("Gracias por confiar en nosotros. Saliendo...");
                    menu = false;
                }
            }
        }
    }
}

class Main {
    public static void main(String[] args) {

        Persona p1 = new Persona("Hugo", "González", 18, 0301, 200);
        p1.Pantalla();
    }
}