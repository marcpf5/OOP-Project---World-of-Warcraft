package edu.uoc.pac4;

import java.util.Objects;
import java.util.UUID;


public abstract class Character extends CharacterException implements Comparable<Character>{
    //Attributes
    private UUID id;
    private String name;
    private int stamina;
    private int health;
    private int level;
    private Gender gender;
    protected int attackPower;

    //Methods
    public Character(String name, int level, Gender gender) throws CharacterException{
        setName(name);
        setLevel(level);
        setGender(gender);
        setId();
        setStamina();
        setHealth();
    }

    public UUID getId(){
        return id;
    }

    private void setId(){
        this.id = UUID.randomUUID();
    }

    public String getName(){
        return name;
    }

    public void setName(String name) throws CharacterException {
        if (name.length()>15) {
            throw new CharacterException(MSG_ERR_NAME_LENGTH);
        }else if (name.contains(".") || name.contains(" ") || name.contains("-")){
            throw new CharacterException(MSG_ERR_NAME_FORMAT);
        }else {
            this.name = name;
        }
    }

    public int getLevel(){
        return level;
    }

    public void setLevel(int level) throws CharacterException {
        if (level<10 || level>60){
            throw new CharacterException(MSG_ERR_LEVEL);
        }else{
            this.level = level;
            setStamina();
            setHealth();
        }
    }

    public int getStamina(){
        return stamina;
    }

    private void setStamina(){
        this.stamina = level*20;
    }

    private int calculateMaxHealth(){
        return 10*stamina;
    }

    public int getHealth(){
        return health;
    }

    private void setHealth(){
        this.health = calculateMaxHealth();
    }

    protected void incHealth(int health){
        int result;
        result = this.health + health;
        this.health = Math.min(result, calculateMaxHealth());
    }

    protected void decHealth(int health){
        int result;
        result = this.health - health;
        this.health = Math.max(result, 0);
    }

    public boolean isDead() {
        return health == 0;
    }

    public void resurrect(){
        if (this.isDead()){
            health = calculateMaxHealth()*15/100;
        }
    }

    public Gender getGender(){
        return gender;
    }

    public void setGender(Gender gender){
        this.gender = gender;
    }

    @Override
    public boolean equals(Object obj){
        if (obj==this) {
            return true;
        }else if(obj.getClass()==this.getClass()) {
            return Objects.equals(((Character) obj).getName(), this.getName()) && ((Character) obj).getLevel() == this.getLevel() && ((Character) obj).getStamina() == this.getStamina() && ((Character) obj).getHealth() == this.getHealth() && ((Character) obj).getGender() == this.getGender();
        }else{
            return false;
        }
    }

    @Override
    public String toString(){
        String N, L, S, H, result;
        N = "Name: ";
        N += this.getName();
        L = " - Level: ";
        L += this.getLevel();
        S = " - Stamina: ";
        S += this.getStamina();
        H = " - Health: ";
        H += this.getHealth();
        result = N+L+S+H;
        return result;
    }

    @Override
    public int compareTo(Character character) throws NullPointerException{
        if (character == null) {
            throw new NullPointerException();
        }else{
            int a = this.getName().compareTo(character.getName());
            if (this.getLevel() > character.getLevel()) {
                return  1;
            } else if (this.getLevel() < character.getLevel()) {
                return  -1;
            } else {
                return a;
            }
        }
    }

    public int getAttackPower(){
        return attackPower;
    }

    //Abstract methods
    public abstract String warsong();

    public abstract String getMainCity();

    public abstract void eat(Food food) throws CharacterException;

    public abstract void setAttackPower();
}
