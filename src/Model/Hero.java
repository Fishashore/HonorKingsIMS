package Model;

import java.util.ArrayList;
import java.util.List;


public class Hero{
    private int id;
    private String name;
    private double hp;
    private double attack;

    private List<Equipment> equipmentList;

    public Hero(){}
    public Hero(int id, String name, double hp, double attack){
        this.id = id;
        this.name = name;
        this.hp = hp;
        this.attack = attack;   
        equipmentList = new ArrayList<>();
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getHp() {
        return hp;
    }
    public void setHp(double hp) {
        this.hp = hp;
    }
    public double getAttack() {
        return attack;
    }
    public void setAttack(double attack) {
        this.attack = attack;
    }
    public List<Equipment> getEquipmentList() {
        return equipmentList;
    }
    public void addEquipment(Equipment equipment){
        equipmentList.add(equipment);
    }
    public boolean removeEquipment(Equipment eq){
        return equipmentList.remove(eq);
    }

    public void showInfo() {
        System.out.println("Hero:"+getName()+" HP:"+hp+" ATK:"+attack);
    }
}
