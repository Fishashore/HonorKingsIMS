package Model;

public class MatchRecord {
     private int recordId;
    private String matchDate;
    private Team teamA;         
    private Team teamB; 
    private String matchResult;

    public MatchRecord(){}
     public MatchRecord(int recordId, String matchDate, Team teamA, Team teamB, String matchResult){
        this.recordId = recordId;
        this.matchDate = matchDate;
        this.teamA = teamA;
        this.teamB = teamB;
        this.matchResult = matchResult;
    }
     public int getRecordId() {
        return recordId;
    }
    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }
    public String getMatchDate() {
        return matchDate;
    }
    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }
    public Team getTeamA() {
        return teamA;
    }
    public void setTeamA(Team teamA) {
        this.teamA = teamA;
    }
    public Team getTeamB() {
        return teamB;
    }
    public void setTeamB(Team teamB) {
        this.teamB = teamB;
    }
    public String getMatchResult() {
        return matchResult;
    }
    public void setMatchResult(String matchResult) {
        this.matchResult = matchResult;
    }

    // 展示对局信息
    public void showRecord(){
        System.out.println("Record id：" + recordId + " Date：" + matchDate);
        System.out.println("Match team：" + teamA.getTeamName() + " VS " + teamB.getTeamName() + " Match result：" + matchResult);
    }
}
