package Model;

import java.util.List;
import java.util.ArrayList;

public class Team {
    private int teamId;
    private String teamName;
    private String coach;

    private List<Player> memberList;

    public Team(){}
    public Team(int teamId, String teamName, String coach){
        this.teamId = teamId;
        this.teamName = teamName;
        this.coach = coach;
        memberList = new ArrayList<>();
    }
    
    public int getTeamId() {
        return teamId;
    }
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    public String getTeamName() {
        return teamName;
    }
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    public String getCoach() {
        return coach;
    }
    public void setCoach(String coach) {
        this.coach = coach;
    }
    
    public List<Player> getMemberList() {
        return memberList;
    }

    public void addMember(Player player){
        memberList.add(player);
    }

    public void addPlayer(Player player){
        memberList.add(player);
    }

    public boolean removePlayer(Player targetPlayer){
        return memberList.remove(targetPlayer);
    }
}
