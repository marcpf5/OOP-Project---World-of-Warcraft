package edu.uoc.pac4;
import java.util.Objects;

public interface Spell extends Attacker{
    //Attributes
   double PERCENTAGE_MANA_SPENT_GNOME = 15.0;
   double PERCENTAGE_MANA_SPENT_HUMAN = 17.0;

   //Methods
    int getMana();
    void setMana(int mana);
    int calculateMaxMana();
    void setMana();
    int spentMana();

    default void incMana(int mana){
        int m = this.getMana()+mana;
        this.setMana(Math.min(m, this.calculateMaxMana()));
    }

    default void decMana(int mana){
        if (this.getMana()>mana) {
            int m = this.getMana()-mana;
            this.setMana(m);
        }else{
            this.setMana(0);
        }
    }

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
