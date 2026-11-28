
package com.unpri.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    private static final int MAX_CHARACTERS = 20;

    // Memeriksa apakah nama sudah digunakan
    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }

        return characters.stream()
                .anyMatch(character ->
                        character.getName().equalsIgnoreCase(name.trim()));
    }

    // Menambahkan karakter
    public boolean addCharacter(Character character) {

        if (character == null) {
            return false;
        }

        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException(
                    "Daftar karakter sudah mencapai batas maksimal 20");
        }

        if (isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        return true;
    }

    // Mencari karakter berdasarkan nama
    public Character findByName(String name) {
        if (name == null) {
            return null;
        }

        return characters.stream()
                .filter(character ->
                        character.getName().equalsIgnoreCase(name.trim()))
                .findFirst()
                .orElse(null);
    }

    // Menghapus karakter berdasarkan nama
    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        return characters.remove(character);
    }

    // Mengambil seluruh karakter
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Menghitung total karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // Menghitung rata-rata level
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }

        return characters.stream()
                .mapToInt(Character::getLevel)
                .average()
                .orElse(0.0);
    }

    // Mencari karakter berdasarkan tipe
    public List<Character> findByType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Tipe karakter tidak boleh kosong");
        }

        List<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    // Menghitung jumlah karakter berdasarkan tipe
    public int countByType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Tipe karakter tidak boleh kosong");
        }

        return (int) characters.stream()
                .filter(character -> character.getType() == type)
                .count();
    }
}
