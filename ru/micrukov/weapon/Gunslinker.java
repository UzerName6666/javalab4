package ru.micrukov.weapon;
public class Gunslinker {
    String name;
    Gun weapon;

    public Gunslinker(String name, Gun weapon) {
        this.name = name;
        this.weapon = weapon;
    }

    public Gunslinker(String name) {
        this.name = name;
    }
    
    public String shoot(){
        if(weapon == null){
            return "не могу участвовать в перестрелке";
        }
        else{
            return weapon.fire();
        }
    }

    public String toString(){
        if(weapon == null){
            return name;
        }
        return name + ", оружие: " + weapon.toString();
    }
}
