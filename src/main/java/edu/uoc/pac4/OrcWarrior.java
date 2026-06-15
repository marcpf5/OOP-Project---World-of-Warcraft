package edu.uoc.pac4;

public class OrcWarrior extends Horde implements Melee{
    //Attributes
    private int strength;

    //Methods
    public OrcWarrior() throws CharacterException {
        super();
        setStrength();
        setAttackPower();
    }

    public OrcWarrior(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        setStrength();
        setAttackPower();
    }

    @Override
    public void attack(Character target) throws CharacterException {
        if (!canAttack(this, target)){
            throw new CharacterException(MSG_ERR_NOT_ATTACK);
        }else{
            if (!this.isNpc()) {
                target.decHealth(this.getAttackPower());
            }else{
                target.decHealth(2*(this.getAttackPower()));
            }
        }
    }

    @Override
    public void setAttackPower() {
        attackPower = 6*strength;
    }

    @Override
    public int getStrength() {
        return strength;
    }

    @Override
    public void setStrength() {
        strength = this.getLevel()*5;
    }

    @Override
    public String toString(){
        String result = super.toString();
        return "I'm a orc warrior, " + result;
    }
}
