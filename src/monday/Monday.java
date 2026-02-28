/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package monday;

/**
 *
 * @author HP
 * 
 */import java.util.Scanner;
public class Monday {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] Matriz = new int[5][5];

        // Llenar matriz
    for (int i = 0; i < Matriz.length; i++) {
        for (int j = 0; j < Matriz[i].length; j++) {
            System.out.print("Introduce un número para la celda [" + i + "][" + j + "]: ");
            Matriz[i][j] = scanner.nextInt();
        }
    }

    // Mostrar matriz
    System.out.println("\nMatriz ingresada:");

    for (int i = 0; i < Matriz.length; i++) {
        for (int j = 0; j < Matriz[i].length; j++) {
            System.out.print(Matriz[i][j] + "\t");
        }
        System.out.println(); 
    }

    scanner.close();
}
}
    
                
