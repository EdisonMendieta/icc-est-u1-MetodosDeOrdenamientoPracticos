public class SortInsercion {

    public SortInsercion() {
        }

    public void sortInsercion(int[] numeros,int orden,int pasos) {
        View menu = new View();
        int comparaciones = 0;
        int cambios = 0;

        for(int i = 1; i < numeros.length; i++) {
            int j = i-1;
            int aux = numeros[i];
            if (pasos == 1){
                System.out.println("i: "+ i + ", j: " + j + " aux: " + aux);
            }
            boolean condicion = (orden == 1) 
                ? j >= 0 && numeros[j] > aux       // Ascendente
                : j >= 0 && numeros[j] < aux;      // Descendente1

            while(condicion){
                if (pasos ==1){
                System.out.println("compara aux: "+ aux + ", con numeros[ " + j + " ] : " + numeros[j]);
                }
                numeros[j+1] = numeros[j];

                j--;
                if (pasos == 1){
                System.out.println("mueve numeros [" + (j+1) + " ] " + " ] a numeros [ " + (j+2) +"]");
                }
                cambios++;
                comparaciones++;

                condicion = (orden == 1) 
                ? j >= 0 && numeros[j] > aux       // Ascendente
                : j >= 0 && numeros[j] < aux;      // Descendente
            }
            if( j>= 0 && !condicion){
                comparaciones++;
            }
            numeros[j+1] = aux;
        }
    
        System.out.println("\n-----FIN DEL METODO------");
        System.out.println("Areglo Ordenado: ");
        menu.printArray(numeros);
        System.out.println("Comparaciones totales -> " + comparaciones);
        System.out.println("Cambios totales -> " + cambios); 
    }

}
