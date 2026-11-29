
package com.unpri.model;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    public Character(String name, CharacterType type, int level) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Character name cannot be empty."
            );
        }

        if (type == null) {
            throw new IllegalArgumentException(
                "Character type cannot be null."
            );
        }

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                "Level must be between 1 and 99."
            );
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
        this.hitPoints = 100 + (level * 10);
        this.attackPower = 10 + (level * 5);
        this.mana = 100;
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
}
