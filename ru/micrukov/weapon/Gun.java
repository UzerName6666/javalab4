package ru.micrukov.weapon;

import ru.micrukov.interfaces.CusComparable;

public class Gun extends Weapon implements CusComparable<Gun>{

    @Override
    public int compare(Gun other){
        int thispow = this.magasine * this.ammo + this.ammo;
        int otherpow = other.ammo * other.ammo + this.ammo;
        if(thispow == otherpow){
            return 0;
        }
        if(thispow > otherpow){
            return 1;
        }
        return -1;
    }

    private int magasine;
    public Gun() {
        this.magasine = 5;
        super(5);
    }

    public Gun(int bullet){
        if(bullet < 0){
            bullet = 0;
        }
        this.magasine = bullet;
        super(bullet);
    }

    public Gun(int bullet, int magasine){
        if(magasine < 0){
            this.magasine = 0;
            magasine = 0;
        }
        else{
            this.magasine = magasine;
        }
        if(bullet < 0){
            bullet = 0;
        }
        else if(bullet > magasine){
            bullet = magasine;
        }
        super(bullet);
    }

    public int reload(int bullets) throws Throwable{
        if (bullets < 0){
            throw new Throwable("Out of range");
        }
        bullets += ammo;
        int overflow = bullets - this.magasine;
        if(overflow <= 0){
            ammo += bullets;
            return 0;
        }
        ammo = magasine;
        return overflow;
    }

    public boolean isLoaded(){
        return ammo != 0;
    }

    public int unload(){
        int curAmmo = ammo;
        ammo = 0;
        return curAmmo;
    }

    public String toString() {
        return ammo + "\\" + this.magasine;
    }

    @Override
    public void shoot(){
        super.getAmmo();
    }

    public String fire(){
        if(ammo > 0){
            super.getAmmo();
            return "Бах!";
        }
        return "Клац!";
    }
    
}
