public class RecursividadArr {

    //Imprimir arreglo usando recursividad y loops//
    public static void imprimir_arreglo(int[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);

        }
    }

    public static void imprimir_arreglo_recursividad(int[] arr){
        imprimir_arreglo_recursividad(arr, arr.length);
    }

    public static void imprimir_arreglo_recursividad(int[] arr, int i){
        if(i >= arr.length){
            return;
        } else{
            System.out.println(arr[i]);
            imprimir_arreglo_recursividad(arr, i + 1);
        }
    }

    //Sumar arreglo usando divide y venceras// 

    public static int sumar_arreglo(int[] arr){
        int suma = 0;
        for(int i = 0; i < arr.length; i++){
            suma += arr[i];
        }

        return suma;
    }

    public static int sumar_arreglo_recursividad(int[] arr){
        return sumar_arreglo_recursividad(arr, 0, 0);
    }

    public static int sumar_arreglo_recursividad(int[] arr, int i, int suma){
        if(i >= arr.length){
            return suma;
        } else{
            suma += arr[i];
            return sumar_arreglo_recursividad(arr, i + 1, suma);
        }
    }

    //Sumar los numeros de un arreglo usando divide y venceras//
    public static int suma_divide(int[] arr){
        return suma_divide(arr, 0, arr.length - 1);
    }

    public static int suma_divide(int[] arr, int inicio, int fin){
        if(inicio == fin){
            return arr[inicio];
        } else{
            int medio = (inicio + fin) / 2;
            int izq = suma_divide(arr, inicio, medio);
            int der = suma_divide(arr, medio + 1, fin);
            return izq + der;
        }
    }

    //Obtener numero mayor de un arreglo//
    public static int n_mayor_arreglo(int[] arr){
        int n_mayor = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(n_mayor < arr[i]){
                n_mayor = arr[i];
            }
        }

        return n_mayor;
    }

    public static int n_mayor_arreglo_recursividad(int[] arr){
        return n_mayor_arreglo_recursividad(arr, 0, 0);
    }

    public static int n_mayor_arreglo_recursividad(int[] arr, int i, int mayor){
        if(i == arr.length){
            return mayor;
        } else{
            if(mayor < arr[i]){
                mayor = arr[i];
            }
            return n_mayor_arreglo_recursividad(arr, i + 1, mayor);
        }
    }

    public static int n_mayor_arreglo_divide(int[] arr){
        return n_mayor_arreglo_divide(arr, 0, arr.length - 1);
    }

    public static int n_mayor_arreglo_divide(int[] arr, int inicio, int fin){
        if(inicio == fin){
            return arr[inicio];
        } else{
            int medio = (inicio + fin) / 2;
            int izq = n_mayor_arreglo_divide(arr, inicio, medio);
            int der = n_mayor_arreglo_divide(arr, medio + 1, fin);
            return Math.max(izq, der);
        }
    }
    public static void main(String[] args) {

        int[] arr = {27, 3, 7, 21, 47};
        System.out.println(n_mayor_arreglo_divide(arr));
        
    }


}