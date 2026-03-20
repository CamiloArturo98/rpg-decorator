// src/main/java/com/rpg/decorator/weapon/Sword.java
package com.rpg.decorator.weapon;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class Sword extends EquipmentDecorator {

    public Sword(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return wrapped.getAttack() + 15;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Espada [ATK +15]";
    }
}