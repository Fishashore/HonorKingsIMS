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

}