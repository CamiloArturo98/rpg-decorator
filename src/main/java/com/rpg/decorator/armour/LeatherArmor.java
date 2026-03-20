// src/main/java/com/rpg/decorator/armor/LeatherArmor.java
package com.rpg.decorator.armour;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class LeatherArmor extends EquipmentDecorator {

    public LeatherArmor(Hero hero) {
        super(hero);
    }

    @Override
    public int getDefense() {
        return wrapped.getDefense() + 8;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Armadura de Cuero [DEF +8]";
    }
}