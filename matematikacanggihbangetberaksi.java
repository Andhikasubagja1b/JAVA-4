package matematikaaa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ANDHIKA SUBAGJA
 */
public class matematikacanggihbangetberaksi extends matermatikacanggih {
    
  public static void main(String[] args) {
        matematikacanggihbanget mcb = new matematikacanggihbanget();

        int a = 10, b = 5, c = 3;

        System.out.println("Pertambahan: " + mcb.pertambahan(a, b));
        System.out.println("Perkalian: " + mcb.perkalian(a, b));
        System.out.println("Modulus: " + mcb.modulus(a, b));
        System.out.println("Pertambahan Tiga: " + mcb.pertambahanTiga(a, b, c));
    }
}