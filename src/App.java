public class App {
    public static void main(String[] args) throws Exception {
        
        View menu = new View();
        menu.showMenu();
        menu.inputOpcion(4);

        while (true){
            menu.showMenu();
            int opcion = menu.inputOpcion(5);

            switch (opcion) {
                case 1:
                    System.out.println("Metodo selection");
                    //menu.showOrder();
                    //int orden = menu.inputOpcion(2);
                

                    break;
                case 2:
                    System.out.println("Metodo inserción");
                    break;
                case 3:
                    System.out.println("Metodo Burbuja");
                    break;
                case 4:
                    System.out.println("Adios");
                    System.exit(opcion);
                    break;
                default:
                    break;
            }
        }

    }
}
