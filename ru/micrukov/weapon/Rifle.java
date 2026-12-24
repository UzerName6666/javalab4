package ru.micrukov.weapon;
public class Rifle extends Gun {
    private int firerate;

    @Override
    public String toString(){
        String out = super.toString();
        out += ", Firerate: " + firerate;
        return out;
    }

    @Override
    public String fire(){
        String out = "";
        for (int i = 0; i < firerate; i++){
            out += super.fire();
        }
        return out;
    }

    public String fire(int time){
        String out = "";
        for(int i = 0; i < time; i++){
            for (int j = 0; j < firerate; j++){
                out += super.fire() + " ";
            }
            out += "\n";
        }
        return out;
    }

    public Rifle() {
        super(30, 30);
        this.firerate = 30;
    }

    public Rifle(int bullet){
        super(bullet, bullet);
        this.firerate = bullet / 2;
    }

    public Rifle(int bullet, int magasine){
        super(bullet, magasine);
        this.firerate = magasine / 2;
    }

    public Rifle(int bullet, int magasine, int firerate){
        super(bullet, magasine);
        this.firerate = firerate;
    }

    
}
