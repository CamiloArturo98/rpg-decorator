// src/main/java/com/rpg/decorator/power/Fireball.java
package com.rpg.decorator.power;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class Fireball extends EquipmentDecorator {

    public Fireball(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return wrapped.getAttack() + 25;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Bola de Fuego [ATK +25]";
    }
}