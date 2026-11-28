
package com.unpri.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    public boolean isNameTaken(String name) {
        return characters.stream()
                .anyMatch(character ->
                        character.getName().equalsIgnoreCase(name));
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }

        return characters.stream()
                .mapToInt(Character::getLevel)
                .average()
                .orElse(0);
    }
}
