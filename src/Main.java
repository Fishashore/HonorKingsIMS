import Model.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
   
        List<Equipment> equipmentList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            Equipment equipment = new Equipment(i, "Equipment_" + i, 10 + i);
            equipmentList.add(equipment);
        }

        List<Hero> heroList = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            Hero hero = new Hero(i, "Hero_" + i, 2800.0 + i * 10, 180.0 + i);
            hero.addEquipment(equipmentList.get(i % 20));
            hero.addEquipment(equipmentList.get((i + 3) % 20));
            heroList.add(hero);
        }

        Team teamAlpha = new Team(1, "Team_Alpha", "Coach_A");
        Team teamBeta = new Team(2, "Team_Beta", "Coach_B");
        Team teamGamma = new Team(3, "Team_Gamma", "Coach_C");
        List<Team> teamList = new ArrayList<>();
        teamList.add(teamAlpha);
        teamList.add(teamBeta);
        teamList.add(teamGamma);

        List<Player> playerList = new ArrayList<>();
        // Assign players to Team Alpha (5 players)
        for (int i = 1; i <= 5; i++) {
            // 修复：传入胜率，调用4参数构造
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamAlpha.addPlayer(player);
            player.setBelongTeam(teamAlpha);
            playerList.add(player);
        }

        // Assign players to Team Beta (5 players, total 10 players)
        for (int i = 6; i <= 10; i++) {
            // 修复：传入胜率
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamBeta.addPlayer(player);
            player.setBelongTeam(teamBeta);
            playerList.add(player);
        }

        // Assign players to Team Gamma (5 players, each team >=5 members)
        for (int i = 11; i <= 15; i++) {
            // 修复：传入胜率
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamGamma.addPlayer(player);
            player.setBelongTeam(teamGamma);
            playerList.add(player);
        }

        List<MatchRecord> matchRecordList = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            String result = (i % 2 == 0) ? MatchResult.WIN.name() : MatchResult.LOSE.name();
            MatchRecord match = new MatchRecord(
                    i,
                    "2026-06-" + (10 + i),
                    teamList.get(i % 3),
                    teamList.get((i + 1) % 3),
                    result
            );
            matchRecordList.add(match);
        }

        System.out.println("===== Administrator Info =====");
        Admin systemAdmin = new Admin(999, "SystemAdmin", "Full_Access");
        systemAdmin.showInfo();

        System.out.println("\n===== Selected Player & Owned Heroes =====");
        Player testPlayer = playerList.get(0);
        testPlayer.showInfo();
        System.out.println("Number of owned heroes: " + testPlayer.getOwnedHeroList().size());

        System.out.println("\n===== Hero & Equipped Equipment =====");
        Hero testHero = testPlayer.getOwnedHeroList().get(0);
        testHero.showInfo();
        System.out.println("Number of equipped equipment: " + testHero.getEquipmentList().size());

        System.out.println("\n===== Team Member Count =====");
        System.out.println(teamAlpha.getTeamName() + " member count: " + teamAlpha.getMemberList().size());

        System.out.println("\n===== First Match Record =====");
        matchRecordList.get(0).showRecord();

        System.out.println("\n Dataset initialization completed! All quantity requirements satisfied.");
        System.out.println("Total Teams: " + teamList.size());
        System.out.println("Total Players: " + playerList.size());
        System.out.println("Total Heroes: " + heroList.size());
        System.out.println("Total Equipment: " + equipmentList.size());
        System.out.println("Total Match Records: " + matchRecordList.size());

        System.out.println("\n===== Delete Player From Team =====");
        int originalMemberNum = teamAlpha.getMemberList().size();
        Player removeP = teamAlpha.getMemberList().get(0);
        teamAlpha.removePlayer(removeP);
        playerList.remove(removeP);
        System.out.println("Original members: " + originalMemberNum);
        System.out.println("Members after deletion: " + teamAlpha.getMemberList().size());

        System.out.println("\n===== Remove Hero From Player =====");
        Hero removeH = testPlayer.getOwnedHeroList().get(0);
        boolean removeHeroResult = testPlayer.removeHero(removeH);
        System.out.println("Remove hero success: " + removeHeroResult);
        System.out.println("Player hero count now: " + testPlayer.getOwnedHeroList().size());

        System.out.println("\n===== Uninstall Equipment From Hero =====");
        Equipment removeEq = testHero.getEquipmentList().get(0);
        boolean removeEqResult = testHero.removeEquipment(removeEq);
        System.out.println("Uninstall equipment success: " + removeEqResult);
        System.out.println("Hero equipment count now: " + testHero.getEquipmentList().size());

        // 新增：调用查找功能，运行就能看到完整玩家信息
        System.out.println("\n===== Player Lookup Test =====");
        // 按ID查找
        Player pById = findPlayerById(playerList, 3);
        printFullPlayerInfo(pById);
        // 按姓名查找
        Player pByName = findPlayerByName(playerList, "Player_4");
        printFullPlayerInfo(pByName);
    }


    public static Player findPlayerById(List<Player> playerList, int targetId) {
        for (Player p : playerList) {
            if(p.getId() == targetId){
                return p;
            }
        }
        return null;
    }

    public static Player findPlayerByName(List<Player> playerList, String targetName) {
        for (Player p : playerList) {
            if(p.getName().equals(targetName)){
                return p;
            }
        }
        return null;
    }

    public static void printFullPlayerInfo(Player targetPlayer) {
        if(targetPlayer == null){
            System.out.println("No matching player found.");
            return;
        }

        System.out.println("\n===== Complete Player Information =====");
        System.out.println("Player ID: " + targetPlayer.getId());
        System.out.println("Player Name: " + targetPlayer.getName());

        if(targetPlayer.getBelongTeam() != null){
            System.out.println("Affiliated Team: " + targetPlayer.getBelongTeam().getTeamName());
        }else{
            System.out.println("Affiliated Team: Unassigned");
        }

        System.out.println("Player Level: " + targetPlayer.getLevel());
        System.out.printf("Win Rate: %.2f%%%n", targetPlayer.getWinRate() * 100);

        System.out.println("\nOwned Heroes List:");
        for(Hero hero : targetPlayer.getOwnedHeroList()){
            System.out.println("  - Hero: " + hero.getName());
            System.out.println("    Equipped Equipment:");
            List<Equipment> eqList = hero.getEquipmentList();
            if(eqList.isEmpty())
            {
                System.out.println("      None");
            }
            else{
                // 修复getEqName() → 标准getName()
                for(Equipment eq : eqList){
                    System.out.println("      * " + eq.getEqName());
                }
            }
        }
        System.out.println("=======================================\n");
    }

    // 根据队伍ID查找队伍
    public static Team findTeamById(List<Team> teamList, int targetTeamId) {
        for(Team t : teamList){
            if(t.getTeamId() == targetTeamId){
                return t;
            }
        }
        return null;
    }

    // 根据队伍名称查找队伍
    public static Team findTeamByName(List<Team> teamList, String targetTeamName) {
        for(Team t : teamList){
            if(t.getTeamName().equals(targetTeamName)){
                return t;
            }
        }
        return null;
    }

    // 计算队伍队员平均等级
    public static double calcAvgLevel(Team targetTeam) {
        List<Player> memberList = targetTeam.getMemberList();
        if(memberList.isEmpty()) return 0.0;
        int sum = 0;
        for(Player p : memberList){
            sum += p.getLevel();
        }
        return (double) sum / memberList.size();
    }

    // 统计队伍总参赛场次
    public static int countTeamTotalMatches(Team targetTeam, List<MatchRecord> matchRecordList){
    int total = 0;
    for(MatchRecord record : matchRecordList){
        // 改用 getTeamA() / getTeamB() + getTeamId()
        if(record.getTeamA().getTeamId() == targetTeam.getTeamId()
                || record.getTeamB().getTeamId() == targetTeam.getTeamId()){
            total++;
        }
    }
    return total;
    }

    // 计算队伍胜率
    public static double calcTeamWinRate(Team targetTeam, List<MatchRecord> matchRecordList) {
    int total = 0;
    int winCnt = 0;
    for(MatchRecord record : matchRecordList){
        boolean isTeamA = record.getTeamA().getTeamId() == targetTeam.getTeamId();
        boolean isTeamB = record.getTeamB().getTeamId() == targetTeam.getTeamId();

        if(!isTeamA && !isTeamB) continue;

        total++;
        String res = record.getMatchResult();
        // 约定：matchResult为WIN代表A队获胜，LOSE代表B队获胜
        if( (isTeamA && res.equals(MatchResult.WIN.name()))
                || (isTeamB && res.equals(MatchResult.LOSE.name())) ){
            winCnt++;
        }
    }
    if(total == 0) return 0.0;
    return (double) winCnt / total;
    }

    // 获取队内等级最高队员（top player）
    public static Player getTopPlayer(Team targetTeam) {
        List<Player> memberList = targetTeam.getMemberList();
        if(memberList.isEmpty()) return null;
        Player top = memberList.get(0);
        for(Player p : memberList){
            if(p.getLevel() > top.getLevel()){
                top = p;
            }
        }
        return top;
    }

    public static void printTeamOverview(Team targetTeam, List<MatchRecord> matchRecordList) {
        if(targetTeam == null){
            System.out.println("Target team not found.");
            return;
        }
        System.out.println("\n===== Team Overview Details =====");
        // 1.team name
        System.out.println("Team Name: " + targetTeam.getTeamName());

        // 2.all members
        System.out.println("\nAll Team Members:");
        List<Player> members = targetTeam.getMemberList();
        if(members.isEmpty()){
            System.out.println("No players in this team");
        }else{
            for(Player p : members){
                System.out.println(" - Player ID:"+p.getId()+" | Name:"+p.getName()+" | Level:"+p.getLevel());
            }
        }

        // 3.average level
        double avgLv = calcAvgLevel(targetTeam);
        System.out.printf("\nAverage Player Level: %.2f%n", avgLv);

        // 4.total matches
        int totalMatch = countTeamTotalMatches(targetTeam, matchRecordList);
        System.out.println("Total Participated Matches: " + totalMatch);

        // 5.win rate
        double winRate = calcTeamWinRate(targetTeam, matchRecordList);
        System.out.printf("Team Win Rate: %.2f%%%n", winRate * 100);

        // 6.top player
        Player topP = getTopPlayer(targetTeam);
        if(topP != null){
            System.out.println("\nTop Player(Highest Level):");
            System.out.println(" ID:"+topP.getId()+" | Name:"+topP.getName()+" | Level:"+topP.getLevel());
        }
        System.out.println("===================================\n");
    }
}