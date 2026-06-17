package Model;

import java.util.List;
import java.util.ArrayList;

public class Player extends Person{
    private int level;
    private List<Hero> ownedHeroList;
    private Team belongTeam;
    private double winRate;
    private String userRole="PLAYER";

    public Player(){}
    public Player(int id,String name,int level){
        super(id,name);
        this.level = level;
        ownedHeroList = new ArrayList<>();
    }

    public Player(int id,String name,int level,double winRate){
        super(id,name);
        this.level = level;
        this.winRate = winRate;
        ownedHeroList = new ArrayList<>();
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    // 胜率getter、setter
    public double getWinRate() {
        return winRate;
    }

    public void setWinRate(double winRate) {
        this.winRate = winRate;
    }
    
    public List<Hero> getOwnedHeroList() {
        return ownedHeroList;
    }

    public void addHero(Hero hero){
        ownedHeroList.add(hero);
    }

    public boolean removeHero(Hero targetHero){
        return ownedHeroList.remove(targetHero);
    }

    public Team getBelongTeam() {
        return belongTeam;
    }

    public void setBelongTeam(Team belongTeam) {
        this.belongTeam = belongTeam;
    }
    
    public String getUserRole() {
        return userRole;
    }
    @Override
    public void showInfo() {
        System.out.println("player："+getName()+"，level："+level);
    }

}
