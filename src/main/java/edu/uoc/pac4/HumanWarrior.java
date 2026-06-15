package edu.uoc.pac4;

public class HumanWarrior extends Alliance implements Melee{
    //Attribute
    private int strength;

    //Methods
    @Override
    public int getStrength() {
        return strength;
    }

    @Override
    public void setStrength(){
        strength = this.getLevel()*4;
    }

    public HumanWarrior(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        setStrength();
        setAttackPower();
    }


    @Override
    public void setAttackPower(){
        attackPower = 4*strength;
    }

    @Override
    public void attack(Character target) throws CharacterException{
        if (!canAttack(this, target)){
            throw new CharacterException(MSG_ERR_NOT_ATTACK);
        }else{
            target.decHealth(this.getAttackPower());
        }
    }

    @Override
    public String toString(){
        return "I'm a human warrior, " + super.toString();
    }
}
