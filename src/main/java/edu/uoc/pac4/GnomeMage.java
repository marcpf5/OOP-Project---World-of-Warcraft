package edu.uoc.pac4;

public class GnomeMage extends Mage{
    public GnomeMage(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        setMana();
        setAttackPower();
    }

    @Override
    public String getMainCity(){
        return "Gnomeran";
    }



    @Override
    public int spentMana() {
        double result;
        result = PERCENTAGE_MANA_SPENT_GNOME*this.calculateMaxMana()/100;
        return (int)Math.floor(result);
    }



    @Override
    public String toString(){
        return "I'm a gnome mage, " + super.toString();
    }
}
