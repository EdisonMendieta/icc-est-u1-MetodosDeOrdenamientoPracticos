public class SortSelection{

    public SortSelection(){

    }

    public void sortSelection(int[] numeros,int orden, int pasos){
        View menu = new View();
        int comparaciones = 0;
        int cambios = 0;
        String cond;
        if (orden == 1){
            cond = "minimo";
        }else{
            cond = "maximo";
        }

        for (int i = 0; i < numeros.length; i++) {
            int i_menor = i;
            //hallamos la ubicacion del menor
            for (int j = i+1; j < numeros.length; j++) {
                comparaciones++;

                boolean condicion = (orden == 1) 
                    ? numeros[j] < numeros[i_menor]       // Ascendente
                    : numeros[j] > numeros[i_menor];      // Descendente
            
                if (condicion){
                    i_menor = j;
                }
            }
            if (pasos == 1 && numeros[i] != numeros[i_menor]){
                        System.out.println("\nComparacion " + (i+1) 
                        + ": valor "+ cond + " encontrado " + numeros[i_menor] + " en posición " + i_menor);
                    }
            

            //si la ubicacion es diferente a la posion anclada, hacemos un cambio
            if (i != i_menor){
                int aux = numeros[i];
                numeros[i] = numeros[i_menor];
                numeros[i_menor] = aux;
                cambios++; 
                if (pasos == 1){
                    System.out.println("Intercambio " + numeros[i]+ " <=> " + numeros[i_menor] );
                    System.out.print("Estado Actual:");
                    menu.printArray(numeros);
                }
            }  
        }
        System.out.println("\n-----FIN DEL METODO------");
        System.out.println("Areglo Ordenado: ");
        menu.printArray(numeros);
        System.out.println("Comparaciones totales -> " + comparaciones);
        System.out.println("Cambios totales -> " + cambios);  
    }
}