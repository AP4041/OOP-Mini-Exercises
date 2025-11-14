package com.example;

import java.util.ArrayList;

class GameCharacter {
    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int attackPower;
    private int defense;
    private int experience;
    private ArrayList<String> inventory;
    
    public GameCharacter(String name) {
        this.name = name;
        this.level = 1;
        this.health = 100;
        this.maxHealth = 100;
        this.attackPower = 15;
        this.defense = 5;
        this.experience = 0;
        this.inventory = new ArrayList<>();
    }
    
    public void attack(GameCharacter target) {
        if (!this.isAlive() || !target.isAlive()) {
            System.out.println("Cannot attack - character is dead");
            return;
        }
        
        int damage = this.attackPower - target.defense;
        if (damage < 1) {
            damage = 1;
        }
        
        System.out.println(this.name + " attacks " + target.name + " for " + damage + " damage!");
        target.takeDamage(damage);
        
        if (!target.isAlive()) {
            this.gainExperience(target.level * 25);
        }
    }
    
    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.health < 0) {
            this.health = 0;
        }
        System.out.println(this.name + " takes " + amount + " damage. Health: " + this.health + "/" + this.maxHealth);
    }
    
    public void heal(int amount) {
        this.health += amount;
        if (this.health > this.maxHealth) {
            this.health = this.maxHealth;
        }
        System.out.println(this.name + " heals " + amount + " health. Health: " + this.health + "/" + this.maxHealth);
    }
    
    public void levelUp() {
        if (this.experience >= getRequiredExperience()) {
            this.level++;
            this.experience -= getRequiredExperience();
            this.maxHealth += 20;
            this.health = this.maxHealth;
            this.attackPower += 5;
            this.defense += 2;
            
            System.out.println("⭐ " + this.name + " leveled up to level " + this.level + "!");
            System.out.println("Max Health: +20, Attack: +5, Defense: +2");
        }
    }
    
    public void gainExperience(int xp) {
        this.experience += xp;
        System.out.println(this.name + " gains " + xp + " experience!");
        
        while (this.experience >= getRequiredExperience()) {
            levelUp();
        }
    }
    
    public void addItem(String item) {
        inventory.add(item);
        System.out.println(this.name + " obtained: " + item);
    }
    
    public void useItem(String item) {
        if (inventory.contains(item)) {
            inventory.remove(item);
            
            switch (item.toLowerCase()) {
                case "health potion":
                    heal(30);
                    break;
                case "attack boost":
                    this.attackPower += 10;
                    System.out.println(this.name + "'s attack increased by 10!");
                    break;
                default:
                    System.out.println(this.name + " used: " + item);
            }
        } else {
            System.out.println("Item not found in inventory: " + item);
        }
    }
    
    public int getRequiredExperience() {
        return this.level * 100;
    }
    
    public boolean isAlive() {
        return this.health > 0;
    }
    
    public double getHealthPercentage() {
        return ((double) this.health / this.maxHealth) * 100;
    }
    
    public String getCharacterInfo() {
        return String.format(
            "Name: %s | Level: %d | Health: %d/%d (%.1f%%) | Attack: %d | Defense: %d | XP: %d/%d | Inventory: %s",
            name, level, health, maxHealth, getHealthPercentage(), attackPower, defense, 
            experience, getRequiredExperience(), inventory.toString()
        );
    }
    
    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttackPower() { return attackPower; }
    public int getDefense() { return defense; }
    public int getExperience() { return experience; }
    public ArrayList<String> getInventory() { return new ArrayList<>(inventory); }
}

public class GameCharacterSystem {
    public static void main(String[] args) {
        System.out.println("Game Character System Demo");
        System.out.println("==========================");
        
        GameCharacter hero = new GameCharacter("Aragon");
        GameCharacter enemy = new GameCharacter("Goblin");
        
        System.out.println(hero.getCharacterInfo());
        System.out.println(enemy.getCharacterInfo());
        System.out.println();
        
        hero.addItem("Health Potion");
        hero.addItem("Attack Boost");
        System.out.println();
        
        hero.attack(enemy);
        enemy.attack(hero);
        System.out.println();
        
        hero.useItem("Health Potion");
        hero.useItem("Attack Boost");
        System.out.println();
        
        hero.attack(enemy);
        hero.attack(enemy);
        System.out.println();
        
        hero.gainExperience(150);
        System.out.println();
        
        System.out.println("Final Stats:");
        System.out.println(hero.getCharacterInfo());
        System.out.println(enemy.getCharacterInfo());
    }
}