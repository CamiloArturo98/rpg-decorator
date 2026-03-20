// src/main/java/com/rpg/decorator/armor/IronArmor.java
package com.rpg.decorator.armour;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class IronArmor extends EquipmentDecorator {

    public IronArmor(Hero hero) {
        super(hero);
    }

    @Override
    public int getDefense() {
        return wrapped.getDefense() + 20;
    }

    @Override
    public int getSpeed() {
        return wrapped.getSpeed() - 3;   // penalización por peso
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Armadura de Hierro [DEF +20, SPD -3]";
    }
}