package com.unpri.charactermanager.model;

public class Character {

    // Atribut private (Encapsulation)
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor pertama: tanpa parameter
    public Character() {
        this("Unknown", CharacterType.WARRIOR, 1);
    }

    // Constructor kedua: dengan parameter
    public Character(String name, CharacterType type, int level) {
        setName(name);
        setType(type);
        setLevel(level);
        this.mana = 0;
    }

    // Getter dan Setter Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama tidak boleh kosong!"
            );
        }
        this.name = name;
    }

    // Getter dan Setter Type
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                "Tipe karakter tidak boleh null!"
            );
        }
        this.type = type;
    }

    // Getter dan Setter Level
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1) {
            throw new IllegalArgumentException(
                "Level minimal adalah 1!"
            );
        }

        this.level = level;

        // HP dan attack dihitung ulang berdasarkan level
        this.hitPoints = 100 + (level - 1) * 10;
        this.attack = 10 + (level - 1) * 5;
    }

    // Getter dan Setter HitPoints
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        if (hitPoints < 0) {
            throw new IllegalArgumentException(
                "HitPoints tidak boleh negatif!"
            );
        }
        this.hitPoints = hitPoints;
    }

    // Getter dan Setter Attack
    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        if (attack < 0) {
            throw new IllegalArgumentException(
                "Attack tidak boleh negatif!"
            );
        }
        this.attack = attack;
    }

    // Mini-Challenge: Getter Mana
    public int getMana() {
        return mana;
    }

    // Mini-Challenge: Setter Mana dengan validasi
    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh negatif!"
            );
        }
        this.mana = mana;
    }

    // Method Level Up
    public void levelUp() {
        setLevel(this.level + 1);
    }

    // Mini-Challenge: Mengecek apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Menampilkan informasi karakter
    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attack=" + attack +
                ", mana=" + mana +
                '}';
    }
}