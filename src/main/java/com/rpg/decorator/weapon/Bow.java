// src/main/java/com/rpg/decorator/weapon/Bow.java
package com.rpg.decorator.weapon;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class Bow extends EquipmentDecorator {

    public Bow(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return wrapped.getAttack() + 10;
    }

    @Override
    public int getSpeed() {
        return wrapped.getSpeed() + 4;  // más ágil a distancia
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Arco [ATK +10, SPD +4]";
    }
}