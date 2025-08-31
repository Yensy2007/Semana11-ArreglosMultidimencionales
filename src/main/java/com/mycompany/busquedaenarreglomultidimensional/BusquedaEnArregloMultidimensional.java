/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.busquedaenarreglomultidimensional;


import java.util.Scanner; 
/**
 *
 * @author USER
 */
public class BusquedaEnArregloMultidimensional {
    
    // Función que busca un valor en la matriz.
    // Devuelve {fila, columna} si lo encuentra; {-1, -1} si no.
    public static int[] buscar(int[][] matriz, int objetivo) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == objetivo) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }

    public static void main(String[] args) {
        // 1) Crea una matriz 3x3 con valores numéricos
        int[][] matriz = {
            { 4,  8, 15 },
            { 16, 23, 42 },
            { 7,  9, 11 }
        };

        // Mostrar la matriz (opcional)
        System.out.println("Matriz 3x3:");
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.printf("%3d ", valor);
            }
            System.out.println();
        }

        // 2) Pedir el valor a buscar
        Scanner sc = new Scanner(System.in);
        System.out.print("\nIngresa el valor a buscar: ");
        int objetivo = sc.nextInt();

        // 3) Llamar a la función de búsqueda
        int[] posicion = buscar(matriz, objetivo);

        // 4) Mostrar resultado (posiciones mostradas en base 1 para el usuario)
        if (posicion[0] != -1) {
            System.out.printf("Valor %d encontrado en fila %d, columna %d.%n",
                    objetivo, posicion[0] + 1, posicion[1] + 1);
        } else {
            System.out.printf("Valor %d NO se encontro en la matriz.%n", objetivo);
        }

        sc.close();
    }
}

    

