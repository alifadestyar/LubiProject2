/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lubiproject1;

/**
 *
 * @author ASUS
 */
public class tampilkanMatriks {
    public static void main(String[] args){
        int[][] matriks = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Isi Matriks: ");
        
        for (int i=0; i< matriks.length; i++){
            for(int j=0; j< matriks[0].length; j++){
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println();    
        }
    }
}
