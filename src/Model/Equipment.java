package Model;

public class Equipment {
    private int eqId;
    private String eqName;
    private int addAttack;

    public Equipment(){}
    public Equipment(int eqId, String eqName, int addAttack){
        this.eqId = eqId;
        this.eqName = eqName;
        this.addAttack = addAttack;
    }

    public int getEqId() {
        return eqId;
    }
    public void setEqId(int eqId) {
        this.eqId = eqId;
    }
    public String getEqName() {
        return eqName;
    }
    public void setEqName(String eqName) {
        this.eqName = eqName;
    }
    public int getAddAttack() {
        return addAttack;
    }
    public void setAddAttack(int addAttack) {
        this.addAttack = addAttack;
    }
}
