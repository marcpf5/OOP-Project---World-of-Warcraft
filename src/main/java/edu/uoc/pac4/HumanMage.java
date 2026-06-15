package edu.uoc.pac4;

public class HumanMage extends Mage{
    public HumanMage(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        setMana();
        setAttackPower();
    }

    @Override
    public int spentMana() {
        double result;
        result = PERCENTAGE_MANA_SPENT_HUMAN*calculateMaxMana()/100;
        return (int)Math.floor(result);
    }


    @Override
    public String toString(){
        return "I'm a human mage, " + super.toString();
    }

}
