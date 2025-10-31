public class SortBubble{
    
    public void sortBubble(int[] numeros,int orden, int pasos){
        boolean swapped;
        View menu = new View();
        int comparaciones = 0;
        int cambios = 0;
        
        for (int i = 0; i < numeros.length -1; i++) {
            swapped = false;
            for (int j = 0; j < numeros.length - 1; j++) {
                comparaciones++;

                boolean condicion = (orden == 1) 
                    ? numeros[j] > numeros[j + 1]       // Ascendente
                    : numeros[j] < numeros[j + 1];      // Descendente

                if (pasos == 1){
                    System.out.println("Se comparan " + numeros[j] + " y " + numeros[j + 1] );

                }
                if (condicion){
                    if (pasos == 1){
                        System.out.println("Cumple la condicion");
                        System.out.println("Se intecambian " + numeros[j] + " y " + numeros[j + 1] );
                    }
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                    cambios++;
                    swapped = true;

                }        
            }
            if (!swapped) {
                if (pasos == 1){
                    System.out.println("la lista ya esta ordenada "  );
                }
                break;
            }
        }
        System.out.println("\n-----FIN DEL METODO------");
        System.out.println("Areglo Ordenado: ");
        menu.printArray(numeros);
        System.out.println("Comparaciones totales -> " + comparaciones);
        System.out.println("Cambios totales -> " + cambios); 
    }
} 