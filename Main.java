
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("       CHARACTER MANAGER");
        System.out.println("==================================");

        CharacterManager manager = new CharacterManager();

        // BAGIAN 1: Membuat karakter
        Character character1 = new Character(
            "Arthas", CharacterType.WARRIOR, 5
        );

        Character character2 = new Character(
            "Gandalf", CharacterType.MAGE, 8
        );

        Character character3 = new Character(
            "Legolas", CharacterType.ARCHER, 6
        );

        Character character4 = new Character(
            "Elena", CharacterType.HEALER, 3
        );

        Character character5 = new Character(
            "Bima", CharacterType.WARRIOR, 10
        );

        // BAGIAN 2: Menambahkan karakter
        System.out.println("\n=== ADD CHARACTER ===");

        System.out.println(manager.addCharacter(character1));
        System.out.println(manager.addCharacter(character2));
        System.out.println(manager.addCharacter(character3));
        System.out.println(manager.addCharacter(character4));
        System.out.println(manager.addCharacter(character5));

        // BAGIAN 3: Menampilkan karakter
        System.out.println("\n=== DAFTAR KARAKTER ===");

        for (Character c : manager.getAllCharacters()) {
            System.out.println(c);
        }

        // BAGIAN 4: Menguji duplikat
        System.out.println("\n=== DUPLICATE TEST ===");

        Character duplicate = new Character(
            "Arthas", CharacterType.MAGE, 7
        );

        System.out.println(
            "Berhasil menambah duplikat: "
            + manager.addCharacter(duplicate)
        );

        // BAGIAN 5: Menguji equals
        System.out.println("\n=== EQUALS TEST ===");

        Character testCharacter = new Character(
            "arthas", CharacterType.WARRIOR, 5
        );

        System.out.println(
            "Arthas sama dengan arthas: "
            + character1.equals(testCharacter)
        );

        // BAGIAN 6: Mencari karakter
        System.out.println("\n=== FIND BY NAME ===");

        System.out.println(manager.findByName("Gandalf"));

        // BAGIAN 7: Total karakter
        System.out.println("\n=== TOTAL CHARACTERS ===");

        System.out.println(
            "Total karakter: " + manager.getTotalCharacters()
        );

        System.out.println(
            "Total objek Character dibuat: "
            + Character.getTotalCharacterCreated()
        );

        // BAGIAN 8: Average Level
        System.out.println("\n=== AVERAGE LEVEL ===");

        System.out.println(
            "Rata-rata level: " + manager.getAverageLevel()
        );

        // BAGIAN 9: Find By Type
        System.out.println("\n=== FIND BY TYPE: WARRIOR ===");

        ArrayList<Character> warriors =
            manager.findByType(CharacterType.WARRIOR);

        for (Character c : warriors) {
            System.out.println(c);
        }

        // BAGIAN 10: Fitur analitik sendiri
        System.out.println("\n=== COUNT BY TYPE ===");

        System.out.println(
            "Jumlah Warrior: "
            + manager.countByType(CharacterType.WARRIOR)
        );

        System.out.println(
            "Jumlah Mage: "
            + manager.countByType(CharacterType.MAGE)
        );

        // BAGIAN 11: Defensive Copy
        System.out.println("\n=== DEFENSIVE COPY TEST ===");

        ArrayList<Character> copy = manager.getAllCharacters();

        System.out.println(
            "Jumlah salinan sebelum clear: " + copy.size()
        );

        copy.clear();

        System.out.println(
            "Jumlah salinan setelah clear: " + copy.size()
        );

        System.out.println(
            "Jumlah karakter asli: " + manager.getTotalCharacters()
        );

        // BAGIAN 12: Level Up
        System.out.println("\n=== LEVEL UP ===");

        System.out.println(
            "Level Arthas sebelum: " + character1.getLevel()
        );

        character1.levelUp();

        System.out.println(
            "Level Arthas sesudah: " + character1.getLevel()
        );

        System.out.println(
            "HP Arthas sesudah: " + character1.getHitPoints()
        );

        // BAGIAN 13: Mana dan IsAlive
        System.out.println("\n=== MINI CHALLENGE LAMA ===");

        character4.setMana(150);

        System.out.println("Mana Elena: " + character4.getMana());

        System.out.println(
            "Apakah Elena masih hidup? " + character4.isAlive()
        );

        // BAGIAN 14: Validasi Mana
        System.out.println("\n=== VALIDASI MANA ===");

        try {
            character4.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println(
                "Validasi berhasil: " + e.getMessage()
            );
        }

        // BAGIAN 15: Remove Character
        System.out.println("\n=== REMOVE CHARACTER ===");

        System.out.println(
            "Gandalf berhasil dihapus: "
            + manager.removeCharacter("Gandalf")
        );

        System.out.println(
            "Total setelah penghapusan: "
            + manager.getTotalCharacters()
        );

        // BAGIAN 16: Average List Kosong
        System.out.println("\n=== EMPTY LIST TEST ===");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println(
            "Average level list kosong: "
            + emptyManager.getAverageLevel()
        );

        System.out.println("\n==================================");
        System.out.println("       PROGRAM SELESAI");
        System.out.println("==================================");
    }
}
