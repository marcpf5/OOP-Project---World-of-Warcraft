package edu.uoc.pac4;

public abstract class Mage extends Alliance implements Spell{
    //Attribute
    private int mana;

    //Methods
    public Mage(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        setMana(mana);
        setAttackPower();
    }

    public int getMana(){
        return mana;
    }

    public void setMana(int mana){
        this.mana = mana;
    }

    public int calculateMaxMana(){
        return 5*this.getLevel();
    }

    public void setMana(){
        this.mana = calculateMaxMana();
    }

    public void attack(Character target) throws CharacterException{
        if (!canAttack(this, target)){
            throw new CharacterException(MSG_ERR_NOT_ATTACK);
        }else if (this.getMana()<this.spentMana()){
            throw new CharacterException(MSG_ERR_NOT_MANA);
        }else{
            target.decHealth(this.getAttackPower());
            this.decMana(this.spentMana());
        }
    }

    public void setAttackPower(){
        attackPower = 4*mana;
    }

    @Override
    public void eat(Food food) throws CharacterException{
        if (food.getType()==FoodType.WATER){
            this.incMana(100);
        }else{
            super.eat(food);
        }
    }



}
