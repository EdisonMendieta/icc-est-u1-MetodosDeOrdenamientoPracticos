public class App {
    public static void main(String[] args) throws Exception {
        SortBubble bubble = new SortBubble();
        SortSelection selection = new SortSelection();
        SortInsercion insercion = new SortInsercion();
        int [] numeros = {1,2,3,4,7,4,2};
        View menu = new View();

        while (true){
            menu.showMenu();
            int opcion = menu.inputOpcion(4);
            menu.showOrder();
            int orden = menu.inputOpcion(2); //1.Ascendente 2.Descendente
            menu.showPasos();
            int pasos = menu.inputOpcion(2); //1.true 2.false
            

            switch (opcion) {
                case 1:
                    System.out.println("\n------Metodo selection------ \n Areglo Original");
                    menu.printArray(numeros);
                    selection.sortSelection(numeros, orden, pasos);
                    break;
                case 2:
                    System.out.println("\n------Metodo Isercion------ \n Areglo Original");
                    menu.printArray(numeros);
                    insercion.sortInsercion(numeros, orden, pasos);
                    break;
                case 3:
                    System.out.println("\n------Metodo Burbuja------ \n Areglo Original ");
                    menu.printArray(numeros);
                    bubble.sortBubble(numeros,orden,pasos);
                    break;
                case 4:
                    System.out.println("\nAdios");
                    System.exit(0);
                    break;
                default:
                    break;
            }

        }

    }
}
