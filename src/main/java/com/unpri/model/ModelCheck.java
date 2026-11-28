
package com.unpri.model;

public class ModelCheck {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        // Test 1: Menambahkan karakter
        Character c1 = new Character("Arthas", CharacterType.WARRIOR, 5);
        manager.addCharacter(c1);

        // Test 2: Menghitung total karakter
        System.out.println("Total: " + manager.getTotalCharacters());

        // Test 3: Mengambil nama karakter
        System.out.println("Nama: " + c1.getName());

        // Test 4: Menghitung HP
        System.out.println("HP: " + c1.getHitPoints());

        // Test 5: Mengecek nama duplikat
        System.out.println("Nama tersedia: " + !manager.isNameTaken("Arthas"));

        // Test 6: Menghitung rata-rata level
        System.out.println("Rata-rata level: " + manager.getAverageLevel());
    }
}
