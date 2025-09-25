/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matematikaaa;

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class Matematikaaa {

     public int pertambahan(int a, int b) {
        return a + b;
    }
    public int pengurangan(int a, int b) {
        return a - b;
    }
    public int perkalian(int a, int b) {
        return a * b;
    }
    public int pembagian(int a, int b) {
        if (b != 0) return a / b;
        else {
            System.out.println("Error: pembagi 0");
            return 0;
        }
    }
}
