
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sanchezrosales_20250901;

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        matriz();
    }
    public static void matriz(){
    
        Scanner scanner  = new  Scanner(System.in);
        // se instancia la matriz de tipo integer
        int[][] matriz = new int [3][3];
        int suma = 0;//variable para suma de valores digitados
        int total_elementos = 0;//contador de elementos de la matriz
        double promedio = 0d;// calculo del promedio de edades digitadas
        
        //salida al usuario pára indicar que debe ingresar datos
        System.out.println("Ingrese los valores para una matriz 3 * 3");
        
        
        //se recorre primero las filas con una estructura de control iterativa de tipo POR
        for(int i=0; i<matriz.length; i++){
        
            //en cada iteracion se debera obtener la cantidad de elemntos que existe en el arregglo (cantidad de elemntos)
            total_elementos += matriz[i].length;
            //se recorre las columnas de la matriz con una estructura de control 
            //iterativa de tipo POR
            //debido a que deberemos ob tener el valor de cada celda (fila y columna)
            for(int j = 0; j < matriz[i].length; j++){
            //se vuelve un ARRAY------
            // se imprime la peticion al usuario para el ingresao de datos 
                System.out.println("Elemento ["+ i +"]["+ j +"]");
                //se hace lectura de teclado
                matriz[i][j] = scanner.nextInt();
            
            }//cierre el for para obtener columnas 
        
        }//cierre del for para obtener filas
        
        //salida de valores para el usuario
        System.out.println("matriz ingresada: ");
        //se recorrre las filas de la matriz
        for (int x=0; x<matriz.length; x++){
            
            //se recorre las columnas de la matriz
            for (int y= 0; y < matriz[x].length; y++){
            
                //se vuelve un ARRAY------
                //imprimimos el valor de cada celda de la matriz (fila, columna)
                // fila x columna y
                System.out.print(matriz[x][y]+" ");
                //se suman los valores digitados de cada  celda
                suma += matriz[x][y];
            }
            // se imprime un salto de linea
        System.out.println();
        }
    //calculo de los valores
    promedio = (double) suma/total_elementos;
    System.out.println(suma+ " es la sumatoria total de elementos, la cantidad de elementos digitados es de: "+total_elementos);
    System.out.println("El promedio de edad es de:  "+promedio);
    
    //cierra el uso de la clase scanner
    scanner.close();
    }
}
