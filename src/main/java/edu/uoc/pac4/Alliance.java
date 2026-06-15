package edu.uoc.pac4;

public abstract class Alliance extends Character{
    //Attribute
    private static int count=0;

    //Methods
    public Alliance(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        incCount();
    }

    public static int getCount(){
        return count;
    }

    public static void incCount(){
        count += 1;
    }

    @Override
    public String warsong(){
        return "For the Alliance!!";
    }
    @Override
    public String getMainCity(){
        return "Stormwind";
    }
    @Override
    public void eat(Food food) throws CharacterException {
        if (super.isDead()){
            throw new CharacterException(MSG_ERR_EAT_DEAD);
        }else if (food.getLevel()>super.getLevel()){
            throw new CharacterException(MSG_ERR_EAT);
        }else{
            super.incHealth(food.getEnergy());
        }
    }

    @Override
    public String toString(){
        String frase = "I'm from the alliance (" + count +"). ";
        return frase + super.toString();
    }
}
