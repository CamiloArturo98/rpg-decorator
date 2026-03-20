// src/main/java/com/rpg/core/BaseHero.java
package com.rpg.core;

public class BaseHero implements Hero {

    private final String name;
    private final int attack;
    private final int defense;
    private final int speed;
    private final int health;

    public BaseHero(String name) {
        this.name  = name;
        this.attack  = 10;
        this.defense = 5;
        this.speed   = 8;
        this.health  = 100;
    }

    @Override public String getName()        { return name; }
    @Override public int    getAttack()      { return attack; }
    @Override public int    getDefense()     { return defense; }
    @Override public int    getSpeed()       { return speed; }
    @Override public int    getHealth()      { return health; }

    @Override
    public String getDescription() {
        return "Héroe base [" + name + "]";
    }
}   