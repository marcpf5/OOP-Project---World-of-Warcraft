package edu.uoc.pac4;

import org.apache.commons.lang3.RandomStringUtils;

public abstract class Horde extends Character{
    //Attribute
    private boolean npc;

    //Methods
    public Horde() throws CharacterException{
        super(RandomStringUtils.random(6), 60, null);
        Gender gender;
        String num = RandomStringUtils.random(1, false, true);
        if (Integer.parseInt(num) == 0){
            gender= Gender.MALE;
        }else{
            gender= Gender.FEMALE;
        }
        super.setGender(gender);
        npc = true;

    }

    public Horde(String name, int level, Gender gender) throws CharacterException {
        super(name, level, gender);
        npc = false;
    }

    public boolean isNpc(){
        return this.npc;
    }

    private void setNpc(boolean npc){
        this.npc = npc;
    }

    @Override
    public String warsong(){
        return "For the Horde!!";
    }

    
    public String warsong(int n){
        int i;
        String result = "";
        if (n<1) {
            return "";
        }else{
            for (i = 0; i < n; i++) {
                result += "For the Horde!!";
            }
        }
        return result;
    }

    @Override
    public String getMainCity(){
        return "Orgrimar";
    }

    @Override
    public void eat(Food food) throws CharacterException{
        if (super.isDead()){
            throw new CharacterException(MSG_ERR_EAT_DEAD);
        }else if (food.getLevel()>super.getLevel()){
            throw new CharacterException(MSG_ERR_EAT);
        }else{
            if (food.getType()==FoodType.MEAT) {
                super.incHealth(food.getEnergy());
            }else{
                throw new CharacterException(MSG_ERR_EAT);
            }
        }
    }
    @Override
    public String toString(){
        String result = "I'm from the horde. ";
        return result + super.toString();
    }


}
