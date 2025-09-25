package matematikaaa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class matermatikacanggih extends Matematikaaa {
    public int modulus(int a, int b) {
        if (b != 0) return a % b;
        else {
            System.out.println("Error: pembagi 0");
            return 0;
        }
    }
}