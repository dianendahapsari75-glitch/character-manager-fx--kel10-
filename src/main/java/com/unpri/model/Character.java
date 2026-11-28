
package com.unpri.model;

import java.util.Objects;

public class Character {

    private int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    private static int totalCharacterCreated = 0;

    // Constructor utama
    public Character(String name, CharacterType type, int level) {
        setName(name);
        setType(type);
        setLevel(level);

        this.id = ++totalCharacterCreated;
        this.mana = 0;
    }

    // Constructor dengan data lengkap
    public Character(int id, String name, CharacterType type,
                     int level, int hitPoints, int attackPower) {

        setName(name);
        setType(type);
        setLevel(level);
        setHitPoints(hitPoints);
        setAttackPower(attackPower);

        if (id <= 0) {
            throw new IllegalArgumentException("ID harus lebih dari 0");
        }

        this.id = id;
        this.mana = 0;
        totalCharacterCreated++;
    }

    // Menghitung HP dasar
    public int calculateBaseHP() {
        return 100 + (level * 10);
    }

    // Menghitung Attack dasar
    public int calculateBaseAttack() {
        return 10 + (level * 5);
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getMana() {
        return mana;
    }

    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }

    // Setter ID
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID harus lebih dari 0");
        }
        this.id = id;
    }

    // Setter nama
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        this.name = name.trim();
    }

    // Setter tipe karakter
    public void setType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException("Tipe karakter tidak boleh kosong");
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Karakter MAGE tidak boleh memiliki level di atas 60");
        }

        this.type = type;
    }

    // Setter level
    public void setLevel(int level) {
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus berada di antara 1 sampai 99");
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Karakter MAGE tidak boleh memiliki level di atas 60");
        }

        this.level = level;
        this.hitPoints = calculateBaseHP();
        this.attackPower = calculateBaseAttack();
    }

    // Setter HP
    public void setHitPoints(int hitPoints) {
        if (hitPoints < 0) {
            throw new IllegalArgumentException("HP tidak boleh negatif");
        }
        this.hitPoints = hitPoints;
    }

    // Setter Attack
    public void setAttackPower(int attackPower) {
        if (attackPower < 0) {
            throw new IllegalArgumentException("Attack tidak boleh negatif");
        }
        this.attackPower = attackPower;
    }

    // Setter Mana
    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Mana tidak boleh negatif");
        }
        this.mana = mana;
    }

    // Memeriksa apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    @Override
    public String toString() {
        return "Character{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attackPower=" + attackPower +
                ", mana=" + mana +
                '}';
    }

    // Membandingkan karakter berdasarkan nama
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Character)) return false;

        Character other = (Character) obj;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}
