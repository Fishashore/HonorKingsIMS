package Model;

public class Admin extends Person{
    private String role;
    private String userRole = "ADMIN";

    public Admin(){}
    public Admin(int id,String name,String role){
        super(id,name);
        this.role = role;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String getUserRole() {
        return userRole;
    }
    @Override
    public void showInfo() {
        System.out.println("Admin："+getName()+"，Permission："+role);
    }
}
