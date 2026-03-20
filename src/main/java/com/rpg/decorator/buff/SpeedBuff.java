// src/main/java/com/rpg/decorator/buff/SpeedBuff.java
package com.rpg.decorator.buff;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class SpeedBuff extends EquipmentDecorator {

    public SpeedBuff(Hero hero) {
        super(hero);
    }

    @Override
    public int getSpeed() {
        return (int) (wrapped.getSpeed() * 2.0);  // velocidad x2
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Buff Velocidad [SPD x2]";
    }
}