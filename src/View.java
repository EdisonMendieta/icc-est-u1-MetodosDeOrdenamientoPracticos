
import java.util.Scanner;

public class View {   
    private Scanner scanner;

    public View() {
        scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n-- Menú --");
        System.out.println("1 -> Selection");
        System.out.println("2 -> Insertion");
        System.out.println("3 -> Bubble");
        System.out.println("4 -> Salir");
        System.out.print("Seleccione la opción: ");
    }

    public int inputOpcion(int max) {
        int opcion = -1;
        while (true) {
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                if (opcion >= 1 && opcion <= max)
                    break;
            } else {
                scanner.next();
            }
            System.out.println("Opción inválida, intente de nuevo:");
        }
        return opcion;
    }

    public void showOrder(){
        System.out.println("\n--Seleccione el orden  --");
        System.out.println("1 -> Ascendente ");
        System.out.println("2 -> Descendente ");
        System.out.println("Selecccione la opción: ");

    }

    public void showPasos(){
        System.out.println("\n--quiere mostrar los pasos  --");
        System.out.println("1 -> Si ");
        System.out.println("2 -> No ");
        System.out.println("Selecccione la opción: ");

    }
    
    public  void printArray(int[] numeros) {
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {

            if (i == numeros.length - 1) {
                System.out.print(numeros[i]);
            } else {
                System.out.print(numeros[i]+ ", ");
            }
            
            
        }
        System.out.println("]");
    }

}
