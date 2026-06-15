package edu.uoc.pac4;

import java.util.Objects;

public interface Melee extends Attacker{
    int getStrength();
    void setStrength();

    @Override
    default boolean canAttack(Character attacker, Character target) {
        if (!attacker.isDead() && !target.isDead()) {
            if (Objects.equals(attacker.getMainCity(), "Orgrimar")){
                return !Objects.equals(target.getMainCity(), "Orgrimar");
            }else if (!Objects.equals(attacker.getMainCity(), "Orgrimar")){
                return Objects.equals(target.getMainCity(), "Orgrimar");
            }
        }
        return false;
    }
}
