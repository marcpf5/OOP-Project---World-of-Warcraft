package edu.uoc.pac4;

public class Food {
    //Attributes
    private String name;
    private int level;
    private int energy;
    private FoodType type;

    //Methods
    public Food(){
        this.name = "water";
        this.level = 10;
        this.type = FoodType.WATER;
        this.energy = level*200;
    }

    public Food(String name, int level, FoodType type) throws IllegalArgumentException{

        if (level<10 || level>60){
            throw new IllegalArgumentException("[ERROR] Food's level must be in range [10,60]");
        }else{
            String upName = name.toUpperCase();
            this.level = level;
            if (upName.charAt(0) == ' '){
                upName = upName.substring(1,upName.length()-1);
            }
            if (upName.charAt(upName.length()-1) == ' '){
                upName = upName.substring(0,upName.length()-2);
            }
            upName= upName.replaceAll(" ","_");
            this.name = upName;
            this.energy = level*200;
            this.type = type;
        }
    }

    public String getName(){
        return name.toUpperCase();
    }

    public int getLevel(){
        return level;
    }

    public int getEnergy(){
        return energy;
    }

    public FoodType getType(){
        return type;
    }

    public String toString(){
        String T, N, E, result;
        T = String.valueOf(this.getType());
        N = this.getName();
        E = String.valueOf(this.getEnergy());
        result = "(" + T + ") " + N+"="+E;
        return result;
    }
}
