package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("       CHARACTER MANAGER");
        System.out.println("==================================");

        // Membuat 3 karakter
        Character character1 = new Character(
            "Arthas", CharacterType.WARRIOR, 5
        );

        Character character2 = new Character(
            "Gandalf", CharacterType.MAGE, 8
        );

        Character character3 = new Character(
            "Legolas", CharacterType.ARCHER, 6
        );

        // Menampilkan 3 karakter
        System.out.println("\nDAFTAR KARAKTER:");

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);

        // Demo Level Up
        System.out.println("\nDEMO LEVEL UP:");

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

        // Mini-Challenge
        System.out.println("\nDEMO MINI-CHALLENGE:");

        Character character4 = new Character(
            "Elena", CharacterType.HEALER, 3
        );

        character4.setMana(150);

        System.out.println("Karakter baru:");
        System.out.println(character4);

        System.out.println(
            "Mana Elena: " + character4.getMana()
        );

        System.out.println(
            "Apakah Elena masih hidup? " +
            character4.isAlive()
        );

        // Demo validasi mana
        System.out.println("\nDEMO VALIDASI MANA:");

        try {
            character4.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println(
                "Validasi berhasil: " + e.getMessage()
            );
        }

        System.out.println("\n==================================");
        System.out.println("       PROGRAM SELESAI");
        System.out.println("==================================");
    }
}