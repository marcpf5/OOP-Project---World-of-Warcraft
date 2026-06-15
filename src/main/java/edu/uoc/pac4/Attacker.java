package edu.uoc.pac4;



public interface Attacker {
    void attack(Character target) throws CharacterException;
    boolean canAttack(Character attacker, Character target);

}
