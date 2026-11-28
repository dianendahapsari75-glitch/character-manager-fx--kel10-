
package com.unpri.model;

public class ModelCheck {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        System.out.println("=== PENGUJIAN MODEL CHARACTER MANAGER ===");

        // Test 1: Menambahkan karakter
        Character c1 = new Character("Arthas", CharacterType.WARRIOR, 5);
        System.out.println("Test 1 - Tambah karakter: "
                + manager.addCharacter(c1));

        // Test 2: Menghitung total karakter
        System.out.println("Test 2 - Total karakter: "
                + manager.getTotalCharacters());

        // Test 3: Mengambil nama karakter
        System.out.println("Test 3 - Nama karakter: "
                + c1.getName());

        // Test 4: Menghitung HP
        System.out.println("Test 4 - HP: "
                + c1.getHitPoints());

        // Test 5: Mengecek nama duplikat
        System.out.println("Test 5 - Nama tersedia: "
                + !manager.isNameTaken("Arthas"));

        // Test 6: Menghitung rata-rata level
        System.out.println("Test 6 - Rata-rata level: "
                + manager.getAverageLevel());

        // Test 7: Mencari karakter
        System.out.println("Test 7 - Karakter ditemukan: "
                + (manager.findByName("Arthas") != null));

        // Test 8: Menghitung karakter berdasarkan tipe
        System.out.println("Test 8 - Jumlah WARRIOR: "
                + manager.countByType(CharacterType.WARRIOR));

        // Test 9: Menambahkan karakter HEALER
        Character c2 = new Character("Luna", CharacterType.HEALER, 8);
        System.out.println("Test 9 - Tambah HEALER: "
                + manager.addCharacter(c2));

        // Test 10: Menghapus karakter
        System.out.println("Test 10 - Hapus Luna: "
                + manager.removeCharacter("Luna"));

        // Test 11: Memeriksa batas level MAGE
        try {
            new Character("Merlin", CharacterType.MAGE, 70);
            System.out.println("Test 11 - MAGE level 70: GAGAL");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 11 - MAGE level 70: DITOLAK");
        }

        System.out.println("=== PENGUJIAN SELESAI ===");
    }
}
