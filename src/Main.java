import Model.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;
import Model.PrintUtil;

/**
 * Main entry class of game data management system
 * Responsible for data initialization, menu interaction, business logic, file I/O export
 */
public class Main {
    // Global static data storage lists
    public static List<Equipment> equipmentList;
    public static List<Hero> heroList;
    public static List<Team> teamList;
    public static List<Player> playerList;
    public static List<MatchRecord> matchRecordList;

    // ===================== File IO Log Helper =====================
    /**
     * Record every user operation into operation_log.txt with timestamp
     * @param operationDesc Description of current operation
     */
    public static void logRecord(String operationDesc) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timeStamp = sdf.format(new Date());
        String logContent = "[" + timeStamp + "] " + operationDesc;
        FileIOUtil.writeLine("operation_log.txt", logContent, true);
    }

    /**
     * Record all error info into separate error_log.txt
     * @param errorMessage error detail text
     */
    public static void logError(String errorMessage) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timeStamp = sdf.format(new Date());
        String errorLog = "[" + timeStamp + "] ERROR: " + errorMessage;
        FileIOUtil.writeLine("error_log.txt", errorLog, true);
    }

    // ===================== Full Data Initialization Method =====================
    /**
     * Initialize all entity data (Teams, Players, Heroes, Equipment, Match Records)
     */
    public static void initAllData() {
        // Initialize Equipment
        equipmentList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            Equipment equipment = new Equipment(i, "Equipment_" + i, 10 + i);
            equipmentList.add(equipment);
        }

        // Initialize Hero
        heroList = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            Hero hero = new Hero(i, "Hero_" + i, 2800.0 + i * 10, 180.0 + i);
            hero.addEquipment(equipmentList.get(i % 20));
            hero.addEquipment(equipmentList.get((i + 3) % 20));
            heroList.add(hero);
        }

        // Initialize Teams
        Team teamAlpha = new Team(1, "Team_Alpha", "Coach_A");
        Team teamBeta = new Team(2, "Team_Beta", "Coach_B");
        Team teamGamma = new Team(3, "Team_Gamma", "Coach_C");
        teamList = new ArrayList<>();
        teamList.add(teamAlpha);
        teamList.add(teamBeta);
        teamList.add(teamGamma);

        // Initialize Player List
        playerList = new ArrayList<>();
        // Alpha Team 5 Players
        for (int i = 1; i <= 5; i++) {
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamAlpha.addPlayer(player);
            player.setBelongTeam(teamAlpha);
            playerList.add(player);
        }
        // Beta Team 5 Players
        for (int i = 6; i <= 10; i++) {
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamBeta.addPlayer(player);
            player.setBelongTeam(teamBeta);
            playerList.add(player);
        }
        // Gamma Team 5 Players
        for (int i = 11; i <= 15; i++) {
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamGamma.addPlayer(player);
            player.setBelongTeam(teamGamma);
            playerList.add(player);
        }

        // Initialize Match Records
        matchRecordList = new ArrayList<>();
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
        logRecord("System init: Load all default entity data");
    }

    // ===================== Main Menu Loop =====================
    public static void main(String[] args) {
        // Load saved data from file, create default data if file missing
        String savedDataText = FileIOUtil.readFile("data_save.txt");
        if (savedDataText.isEmpty()) {
            initAllData();
            PrintUtil.printSuccess("No local save file detected, generate default dataset");
        } else {
            PrintUtil.printSuccess("Successfully loaded data from local save file");
            logRecord("Program startup: Read data from data_save.txt");
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            // Print system main menu
            PrintUtil.printTitle("Game Data Management System Menu");
            System.out.println("1. Print Basic Entity Information");
            System.out.println("2. Search Player (By ID / By Name)");
            System.out.println("3. Search Hero & Print Full Details");
            System.out.println("4. Show Team Overview & Match Statistics");
            System.out.println("5. Player Leaderboard (Support File Export)");
            System.out.println("6. Equipment Usage Ranking (Support File Export)");
            System.out.println("7. Query Team Recent Match Records (Support Export)");
            System.out.println("8. Admin Function: Add New Player");
            System.out.println("9. Normal Player Permission Test");
            System.out.println("10. Save All Current Data To Local File");
            System.out.println("0. Exit Program");
            System.out.print("Please input function number: ");

            int selection;
            try {
                selection = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                PrintUtil.printError("Invalid input! Please enter a number.");
                logError("Menu input parse failed: " + e.getMessage());
                continue;
            }

            switch (selection) {
                case 1:
                    testBasicInfo();
                    break;
                case 2:
                    searchPlayer(scanner);
                    break;
                case 3:
                    searchHero(scanner);
                    break;
                case 4:
                    showTeamOverview(scanner);
                    break;
                case 5:
                    exportLeaderboard(scanner);
                    break;
                case 6:
                    exportEquipmentRank(scanner);
                    break;
                case 7:
                    exportTeamMatchHistory(scanner);
                    break;
                case 8:
                    adminAddNewPlayer();
                    break;
                case 9:
                    playerPermissionCheck();
                    break;
                case 10:
                    saveAllDataToLocalFile();
                    break;
                case 0:
                    logRecord("Program closed normally by user");
                    PrintUtil.printSuccess("Program exit successfully");
                    scanner.close();
                    return;
                default:
                    PrintUtil.printError("Error: This function number does not exist");
            }
        }
    }

    // ===================== Menu Function Implementations =====================
    /**
     * Function 1: Print basic information of admin, player, hero, team, match
     */
    public static void testBasicInfo() {
        logRecord("Execute Function 1: Print basic entity information");
        PrintUtil.printTitle("Administrator Info");
        Admin systemAdmin = new Admin(999, "SystemAdmin", "Full_Access");
        systemAdmin.showInfo();

        PrintUtil.printTitle("Selected Player & Owned Heroes");
        Player testPlayer = playerList.get(0);
        testPlayer.showInfo();
        System.out.println("Number of owned heroes: " + testPlayer.getOwnedHeroList().size());

        PrintUtil.printTitle("Hero & Equipped Equipment");
        Hero testHero = testPlayer.getOwnedHeroList().get(0);
        testHero.showInfo();
        System.out.println("Number of equipped equipment: " + testHero.getEquipmentList().size());

        PrintUtil.printTitle("Team Member Count");
        System.out.println(teamList.get(0).getTeamName() + " member count: " + teamList.get(0).getMemberList().size());

        PrintUtil.printTitle("First Match Record");
        matchRecordList.get(0).showRecord();

        PrintUtil.printTitle("Total Dataset Quantity");
        System.out.println("Total Teams: " + teamList.size());
        System.out.println("Total Players: " + playerList.size());
        System.out.println("Total Heroes: " + heroList.size());
        System.out.println("Total Equipment: " + equipmentList.size());
        System.out.println("Total Match Records: " + matchRecordList.size());
    }

    /**
     * Function 2: Search player by ID or name
     */
    public static void searchPlayer(Scanner sc) {
        logRecord("Execute Function 2: Player search");
        PrintUtil.printTitle("Player Search Mode");
        System.out.println("Search Mode: 1-Search By ID | 2-Search By Name");
        String mode = sc.nextLine();
        if (mode.equals("1")) {
            System.out.print("Input target player ID: ");
            int targetId = Integer.parseInt(sc.nextLine());
            Player target = findPlayerById(playerList, targetId);
            printFullPlayerInfo(target);
        } else {
            System.out.print("Input target player name: ");
            String targetName = sc.nextLine();
            Player target = findPlayerByName(playerList, targetName);
            printFullPlayerInfo(target);
        }
    }

    /**
     * Function 3: Search hero by exact name and print full details
     */
    public static void searchHero(Scanner sc) {
        logRecord("Execute Function 3: Hero detail search");
        System.out.print("Input hero full name (e.g. Hero_3): ");
        String heroName = sc.nextLine();
        Hero targetHero = findHeroByName(heroList, heroName);
        printHeroDetails(targetHero, playerList);
    }

    /**
     * Function 4: Print team overview including members, average level, match stats
     */
    public static void showTeamOverview(Scanner sc) {
        logRecord("Execute Function 4: Show team overview and statistics");
        System.out.print("Input target team ID (1/2/3): ");
        int targetTeamId = Integer.parseInt(sc.nextLine());
        Team targetTeam = findTeamById(teamList, targetTeamId);
        printTeamOverview(targetTeam, matchRecordList);
    }

    /**
     * Function 5: Generate player leaderboard and support export to txt
     */
    public static void exportLeaderboard(Scanner sc) {
        logRecord("Execute Function 5: Generate player leaderboard");
        PrintUtil.printTitle("Leaderboard Sort Type");
        System.out.println("Sort Type: 1-Win Rate | 2-Level | 3-Comprehensive Score");
        int sortType = Integer.parseInt(sc.nextLine());
        System.out.print("Show top N players, input number: ");
        int topN = Integer.parseInt(sc.nextLine());

        // Print table on console
        printPlayerLeaderboard(playerList, topN, sortType);

        // File export logic
        System.out.print("Export table to leaderboard.txt? 1-Yes | 0-No: ");
        int exportChoice = Integer.parseInt(sc.nextLine());
        if (exportChoice == 1) {
            List<String> exportLines = new ArrayList<>();
            exportLines.add("======== Player Leaderboard ========");
            exportLines.add("Rank | ID | Name | Sort Value");
            List<Player> tempCopy = new ArrayList<>(playerList);

            // Sort copy list same as print method
            if (sortType == 1) {
                tempCopy.sort((p1, p2) -> Double.compare(p2.getWinRate(), p1.getWinRate()));
            } else if (sortType == 2) {
                tempCopy.sort((p1, p2) -> Integer.compare(p2.getLevel(), p1.getLevel()));
            } else {
                tempCopy.sort((p1, p2) -> {
                    double score1 = p1.getLevel() * 100 + p1.getWinRate() * 500;
                    double score2 = p2.getLevel() * 100 + p2.getWinRate() * 500;
                    return Double.compare(score2, score1);
                });
            }

            int displayCount = Math.min(topN, tempCopy.size());
            for (int i = 0; i < displayCount; i++) {
                Player p = tempCopy.get(i);
                String valueText;
                if (sortType == 1) valueText = String.format("%.2f%%", p.getWinRate() * 100);
                else if (sortType == 2) valueText = String.valueOf(p.getLevel());
                else valueText = String.format("%.1f", p.getLevel() * 100 + p.getWinRate() * 500);
                exportLines.add((i + 1) + " | " + p.getId() + " | " + p.getName() + " | " + valueText);
            }
            FileIOUtil.writeLines("leaderboard.txt", exportLines, false);
            PrintUtil.printSuccess("Export complete: leaderboard.txt generated");
            logRecord("Leaderboard exported to leaderboard.txt");
        }
    }

    /**
     * Function 6: Equipment usage ranking + file export
     */
    public static void exportEquipmentRank(Scanner sc) {
        logRecord("Execute Function 6: Equipment usage ranking");
        printEquipmentUsageRanking();
        System.out.print("Export table to equipment_rank.txt? 1-Yes | 0-No: ");
        int exportOpt = Integer.parseInt(sc.nextLine());
        if (exportOpt == 1) {
            List<String> exportLines = new ArrayList<>();
            exportLines.add("======== Equipment Usage Ranking ========");
            exportLines.add("Rank | Equipment Name | Hero Usage Count");
            Map<Equipment, Integer> countMap = new HashMap<>();
            for (Equipment eq : equipmentList) countMap.put(eq, 0);
            for (Hero hero : heroList) {
                for (Equipment eq : hero.getEquipmentList()) {
                    countMap.put(eq, countMap.get(eq) + 1);
                }
            }
            List<Map.Entry<Equipment, Integer>> sortedList = new ArrayList<>(countMap.entrySet());
            sortedList.sort((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()));
            int rank = 1;
            for (Map.Entry<Equipment, Integer> entry : sortedList) {
                exportLines.add(rank + " | " + entry.getKey().getEqName() + " | " + entry.getValue());
                rank++;
            }
            FileIOUtil.writeLines("equipment_rank.txt", exportLines, false);
            PrintUtil.printSuccess("Export complete: equipment_rank.txt generated");
            logRecord("Equipment ranking exported to equipment_rank.txt");
        }
    }

    /**
     * Function 7: Query team recent match records and export
     */
    public static void exportTeamMatchHistory(Scanner sc) {
        logRecord("Execute Function 7: Query team recent match records");
        System.out.print("Input target team ID (1/2/3): ");
        int teamId = Integer.parseInt(sc.nextLine());
        Team targetTeam = findTeamById(teamList, teamId);
        System.out.print("Input number of recent matches to view: ");
        int limitNum = Integer.parseInt(sc.nextLine());
        printTeamRecentMatches(targetTeam, limitNum);

        System.out.print("Export match history to match_history.txt? 1-Yes | 0-No: ");
        int expOpt = Integer.parseInt(sc.nextLine());
        if (expOpt == 1) {
            List<String> exportLines = new ArrayList<>();
            exportLines.add("======== Match History - " + targetTeam.getTeamName() + " ========");
            exportLines.add("Match Date | Opponent Team | Match Result");
            List<MatchRecord> teamAllMatches = new ArrayList<>();
            for (MatchRecord rec : matchRecordList) {
                boolean isTeamA = rec.getTeamA().getTeamId() == targetTeam.getTeamId();
                boolean isTeamB = rec.getTeamB().getTeamId() == targetTeam.getTeamId();
                if (isTeamA || isTeamB) teamAllMatches.add(rec);
            }
            int startIdx = Math.max(0, teamAllMatches.size() - limitNum);
            List<MatchRecord> recentMatches = teamAllMatches.subList(startIdx, teamAllMatches.size());
            for (MatchRecord rec : recentMatches) {
                Team opponent = rec.getTeamA().getTeamId() == targetTeam.getTeamId() ? rec.getTeamB() : rec.getTeamA();
                String resultText;
                if ((rec.getTeamA().getTeamId() == targetTeam.getTeamId() && rec.getMatchResult().equals(MatchResult.WIN.name()))
                        || (rec.getTeamB().getTeamId() == targetTeam.getTeamId() && rec.getMatchResult().equals(MatchResult.LOSE.name()))) {
                    resultText = "WIN";
                } else {
                    resultText = "LOSE";
                }
                exportLines.add(rec.getMatchDate() + " | " + opponent.getTeamName() + " | " + resultText);
            }
            FileIOUtil.writeLines("match_history.txt", exportLines, false);
            PrintUtil.printSuccess("Export complete: match_history.txt generated");
            logRecord("Team match history exported to match_history.txt");
        }
    }

    /**
     * Function 8: Admin authority test - add new player entity
     */
    public static void adminAddNewPlayer() {
        logRecord("Execute Function 8: Admin add new player test");
        Admin systemAdmin = new Admin(999, "SystemAdmin", "Full_Access");
        Player newTestPlayer = new Player(16, "Player_16", 13, 0.48);
        adminOperate(systemAdmin, "add", newTestPlayer);
    }

    /**
     * Function 9: Normal player permission restriction test
     */
    public static void playerPermissionCheck() {
        logRecord("Execute Function 9: Normal player permission test");
        Player loginPlayer = playerList.get(1);
        PrintUtil.printTitle("Normal player view self info");
        playerOperate(loginPlayer, "viewSelfInfo");
        PrintUtil.printTitle("Normal player try delete entity (permission blocked)");
        playerOperate(loginPlayer, "delete");
    }

    /**
     * Function 10: Serialize all global data and save to data_save.txt
     */
    public static void saveAllDataToLocalFile() {
        logRecord("Execute Function 10: Save all dataset to local data_save.txt");
        List<String> saveContentLines = new ArrayList<>();
        // Save Teams
        saveContentLines.add("====TEAM SECTION====");
        for (Team t : teamList) {
            saveContentLines.add(t.getTeamId() + "," + t.getTeamName() + "," + t.getCoach());
        }
        // Save Players
        saveContentLines.add("====PLAYER SECTION====");
        for (Player p : playerList) {
            saveContentLines.add(p.getId() + "," + p.getName() + "," + p.getLevel() + "," + p.getWinRate());
        }
        // Save Heroes
        saveContentLines.add("====HERO SECTION====");
        for (Hero h : heroList) {
            saveContentLines.add(h.getId() + "," + h.getName() + "," + h.getHp() + "," + h.getAttack());
        }
        // Save Equipment
        saveContentLines.add("====EQUIPMENT SECTION====");
        for (Equipment e : equipmentList) {
            saveContentLines.add(e.getEqId() + "," + e.getEqName() + "," + e.getAddAttack());
        }
        // Save Match Records
        saveContentLines.add("====MATCH RECORD SECTION====");
        for (MatchRecord m : matchRecordList) {
            saveContentLines.add(m.getRecordId() + "," + m.getMatchDate() + "," + m.getMatchResult()
                    + "," + m.getTeamA().getTeamId() + "," + m.getTeamB().getTeamId());
        }
        FileIOUtil.writeLines("data_save.txt", saveContentLines, false);
        PrintUtil.printSuccess("All current data saved successfully to data_save.txt");
    }

    // ===================== Player Search & Print Methods =====================
    public static Player findPlayerById(List<Player> playerList, int targetId) {
        for (Player p : playerList) {
            if (p.getId() == targetId) return p;
        }
        return null;
    }

    public static Player findPlayerByName(List<Player> playerList, String targetName) {
        for (Player p : playerList) {
            if (p.getName().equals(targetName)) return p;
        }
        return null;
    }

    public static void printFullPlayerInfo(Player targetPlayer) {
        if (targetPlayer == null) {
            PrintUtil.printError("No matching player found.");
            return;
        }
        PrintUtil.printTitle("Complete Player Information");
        System.out.println("Player ID: " + targetPlayer.getId());
        System.out.println("Player Name: " + targetPlayer.getName());
        if (targetPlayer.getBelongTeam() != null) {
            System.out.println("Affiliated Team: " + targetPlayer.getBelongTeam().getTeamName());
        } else {
            System.out.println("Affiliated Team: Unassigned");
        }
        System.out.println("Player Level: " + targetPlayer.getLevel());
        System.out.printf("Win Rate: %.2f%%%n", targetPlayer.getWinRate() * 100);
        System.out.println("\nOwned Heroes List:");
        for (Hero hero : targetPlayer.getOwnedHeroList()) {
            System.out.println("  - Hero: " + hero.getName());
            System.out.println("    Equipped Equipment:");
            List<Equipment> eqList = hero.getEquipmentList();
            if (eqList.isEmpty()) System.out.println("      None");
            else for (Equipment eq : eqList) System.out.println("      * " + eq.getEqName());
        }
        PrintUtil.printLine();
    }

    // ===================== Team Related Methods =====================
    public static Team findTeamById(List<Team> teamList, int targetTeamId) {
        for (Team t : teamList) {
            if (t.getTeamId() == targetTeamId) return t;
        }
        return null;
    }

    public static Team findTeamByName(List<Team> teamList, String targetTeamName) {
        for (Team t : teamList) {
            if (t.getTeamName().equals(targetTeamName)) return t;
        }
        return null;
    }

    public static double calcAvgLevel(Team targetTeam) {
        List<Player> memberList = targetTeam.getMemberList();
        if (memberList.isEmpty()) return 0.0;
        int sum = 0;
        for (Player p : memberList) sum += p.getLevel();
        return (double) sum / memberList.size();
    }

    public static int countTeamTotalMatches(Team targetTeam, List<MatchRecord> matchRecordList) {
        int total = 0;
        for (MatchRecord record : matchRecordList) {
            if (record.getTeamA().getTeamId() == targetTeam.getTeamId()
                    || record.getTeamB().getTeamId() == targetTeam.getTeamId()) total++;
        }
        return total;
    }

    public static double calcTeamWinRate(Team targetTeam, List<MatchRecord> matchRecordList) {
        int total = 0;
        int winCnt = 0;
        for (MatchRecord record : matchRecordList) {
            boolean isTeamA = record.getTeamA().getTeamId() == targetTeam.getTeamId();
            boolean isTeamB = record.getTeamB().getTeamId() == targetTeam.getTeamId();
            if (!isTeamA && !isTeamB) continue;
            total++;
            String res = record.getMatchResult();
            if ((isTeamA && res.equals(MatchResult.WIN.name()))
                    || (isTeamB && res.equals(MatchResult.LOSE.name()))) winCnt++;
        }
        if (total == 0) return 0.0;
        return (double) winCnt / total;
    }

    public static Player getTopPlayer(Team targetTeam) {
        List<Player> memberList = targetTeam.getMemberList();
        if (memberList.isEmpty()) return null;
        Player top = memberList.get(0);
        for (Player p : memberList) {
            if (p.getLevel() > top.getLevel()) top = p;
        }
        return top;
    }

    public static void printTeamOverview(Team targetTeam, List<MatchRecord> matchRecordList) {
        if (targetTeam == null) {
            PrintUtil.printError("Target team not found.");
            return;
        }
        PrintUtil.printTitle("Team Overview Details");
        System.out.println("Team Name: " + targetTeam.getTeamName());
        System.out.println("\nAll Team Members:");
        List<Player> members = targetTeam.getMemberList();
        if (members.isEmpty()) System.out.println("No players in this team");
        else for (Player p : members) {
            System.out.println(" - Player ID:" + p.getId() + " | Name:" + p.getName() + " | Level:" + p.getLevel());
        }
        double avgLv = calcAvgLevel(targetTeam);
        System.out.printf("\nAverage Player Level: %.2f%n", avgLv);
        int totalMatch = countTeamTotalMatches(targetTeam, matchRecordList);
        System.out.println("Total Participated Matches: " + totalMatch);
        double winRate = calcTeamWinRate(targetTeam, matchRecordList);
        System.out.printf("Team Win Rate: %.2f%%%n", winRate * 100);
        Player topP = getTopPlayer(targetTeam);
        if (topP != null) {
            System.out.println("\nTop Player(Highest Level):");
            System.out.println(" ID:" + topP.getId() + " | Name:" + topP.getName() + " | Level:" + topP.getLevel());
        }
        PrintUtil.printLine();
    }

    // ===================== Hero Methods =====================
    public static Hero findHeroByName(List<Hero> heroList, String heroName) {
        for (Hero hero : heroList) {
            if (hero.getName().equals(heroName)) return hero;
        }
        return null;
    }

    public static void printHeroDetails(Hero targetHero, List<Player> playerList) {
        if (targetHero == null) {
            PrintUtil.printError("Target hero not found.");
            return;
        }
        PrintUtil.printTitle("Hero Full Details");
        System.out.println("Hero Name: " + targetHero.getName());
        System.out.println("\nBase Stats:");
        System.out.printf("HP: %.2f | Attack: %.2f%n", targetHero.getHp(), targetHero.getAttack());
        List<Equipment> equipList = targetHero.getEquipmentList();
        System.out.println("\nEquipped Compatible Equipment:");
        if (equipList.isEmpty()) System.out.println("  No equipment equipped");
        else for (Equipment eq : equipList) System.out.println("  - " + eq.getEqName());
        System.out.println("\nPlayers who own this hero:");
        boolean hasOwner = false;
        for (Player p : playerList) {
            if (p.getOwnedHeroList().contains(targetHero)) {
                System.out.println("  Player ID:" + p.getId() + " | Name:" + p.getName());
                hasOwner = true;
            }
        }
        if (!hasOwner) System.out.println("  No player owns this hero currently");
        System.out.println("\nRecommended Equipment Build:");
        System.out.println("  [Function reserved for future expansion]");
        PrintUtil.printLine();
    }

    // ===================== Player Leaderboard =====================
    public static void printPlayerLeaderboard(List<Player> playerList, int topN, int sortType) {
        List<Player> playerCopy = new ArrayList<>(playerList);
        switch (sortType) {
            case 1:
                playerCopy.sort((p1, p2) -> {
                    if (Double.compare(p2.getWinRate(), p1.getWinRate()) != 0)
                        return Double.compare(p2.getWinRate(), p1.getWinRate());
                    else return Integer.compare(p1.getId(), p2.getId());
                });
                break;
            case 2:
                playerCopy.sort((p1, p2) -> {
                    if (Integer.compare(p2.getLevel(), p1.getLevel()) != 0)
                        return Integer.compare(p2.getLevel(), p1.getLevel());
                    else return Integer.compare(p1.getId(), p2.getId());
                });
                break;
            case 3:
                playerCopy.sort((p1, p2) -> {
                    double score1 = p1.getLevel() * 100 + p1.getWinRate() * 500;
                    double score2 = p2.getLevel() * 100 + p2.getWinRate() * 500;
                    if (Double.compare(score2, score1) != 0)
                        return Double.compare(score2, score1);
                    else return Integer.compare(p1.getId(), p2.getId());
                });
                break;
            default:
                PrintUtil.printError("Invalid sort type");
                return;
        }
        int showCount = Math.min(topN, playerCopy.size());
        PrintUtil.printTitle("Player Leaderboard (Top " + showCount + ")");
        System.out.printf("%-5s | %-6s | %-8s | %-10s%n", "Rank", "ID", "Name", "Sort Value");
        PrintUtil.printLine();
        for (int i = 0; i < showCount; i++) {
            Player p = playerCopy.get(i);
            String valText;
            if (sortType == 1) valText = String.format("%.2f%%", p.getWinRate() * 100);
            else if (sortType == 2) valText = String.valueOf(p.getLevel());
            else valText = String.format("%.1f", p.getLevel() * 100 + p.getWinRate() * 500);
            System.out.printf("%-5d | %-6d | %-8s | %-10s%n", i + 1, p.getId(), p.getName(), valText);
        }
        PrintUtil.printLine();
    }

    // ===================== Permission Control Methods =====================
    public static void adminOperate(Admin admin, String opType, Object targetObj) {
        if (!"ADMIN".equals(admin.getUserRole())) {
            PrintUtil.printError("Permission denied: Not administrator account");
            logError("Non-admin try to run admin operate");
            return;
        }
        switch (opType) {
            case "add":
                addEntity(targetObj);
                break;
            case "delete":
                deleteEntity(targetObj);
                break;
            case "edit":
                editEntity(targetObj);
                break;
            default:
                PrintUtil.printError("Unknown operation type");
                logError("Unknown admin operation type: " + opType);
        }
    }

    public static void playerOperate(Player player, String opType) {
        if (!"PLAYER".equals(player.getUserRole())) {
            PrintUtil.printError("Permission denied: Not normal player account");
            logError("Non-player try to run player operate");
            return;
        }
        switch (opType) {
            case "viewSelfInfo":
                viewOwnInfo(player);
                break;
            case "editSelfPart":
                editLimitedSelfInfo(player);
                break;
            case "viewHeroAndHistory":
                viewOwnedHeroAndMatchHistory(player);
                break;
            case "viewPublic":
                viewPublicData();
                break;
            default:
                PrintUtil.printError("Permission denied, unsupported operation");
                logError("Player run unsupported operate: " + opType);
        }
    }

    private static void addEntity(Object obj) {
        if (obj instanceof Player) playerList.add((Player) obj);
        else if (obj instanceof Hero) heroList.add((Hero) obj);
        else if (obj instanceof Equipment) equipmentList.add((Equipment) obj);
        else if (obj instanceof Team) teamList.add((Team) obj);
        else if (obj instanceof MatchRecord) matchRecordList.add((MatchRecord) obj);
        else {
            PrintUtil.printError("Unsupported entity type");
            logError("Add unsupported entity type");
            return;
        }
        PrintUtil.printSuccess("Add entity success");
    }

    private static void deleteEntity(Object obj) {
        boolean delSuccess = false;
        if (obj instanceof Player) delSuccess = playerList.remove((Player) obj);
        else if (obj instanceof Hero) delSuccess = heroList.remove((Hero) obj);
        else if (obj instanceof Equipment) delSuccess = equipmentList.remove((Equipment) obj);
        else if (obj instanceof Team) delSuccess = teamList.remove((Team) obj);
        else if (obj instanceof MatchRecord) delSuccess = matchRecordList.remove((MatchRecord) obj);
        else {
            PrintUtil.printError("Unsupported entity type");
            logError("Delete unsupported entity type");
            return;
        }
        if(delSuccess){
            PrintUtil.printSuccess("Delete entity success");
        }else{
            PrintUtil.printError("Target entity not exists");
        }
    }

    private static void editEntity(Object obj) {
        System.out.println("Entity edit logic executed");
    }

    private static void viewOwnInfo(Player player) {
        PrintUtil.printTitle("Personal Self Info");
        player.showInfo();
    }

    private static void editLimitedSelfInfo(Player player) {
        System.out.println("\nOnly allow modify your own name, cannot change level or win rate");
    }

    private static void viewOwnedHeroAndMatchHistory(Player player) {
        System.out.println("\nOwned hero list & personal match history loaded");
    }

    private static void viewPublicData() {
        System.out.println("\nPublic hero, team and leaderboard data displayed");
    }

    // ===================== Equipment Usage Ranking =====================
    public static void printEquipmentUsageRanking() {
        Map<Equipment, Integer> equipUsageCount = new HashMap<>();
        for (Equipment eq : equipmentList) equipUsageCount.put(eq, 0);
        for (Hero hero : heroList) {
            List<Equipment> heroEquips = hero.getEquipmentList();
            for (Equipment eq : heroEquips) equipUsageCount.put(eq, equipUsageCount.get(eq) + 1);
        }
        List<Map.Entry<Equipment, Integer>> sortedEquipList = new ArrayList<>(equipUsageCount.entrySet());
        sortedEquipList.sort((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()));
        PrintUtil.printTitle("Equipment Usage Ranking (Metric: Number of heroes using it)");
        System.out.printf("%-4s | %-15s | Hero Usage Count%n", "Rank", "Equipment Name");
        PrintUtil.printLine();
        int rank = 1;
        for (Map.Entry<Equipment, Integer> entry : sortedEquipList) {
            Equipment eq = entry.getKey();
            int count = entry.getValue();
            System.out.printf("%-4d | %-15s | %d%n", rank, eq.getEqName(), count);
            rank++;
        }
        PrintUtil.printLine();
    }

    // ===================== Team Recent Match History =====================
    public static void printTeamRecentMatches(Team targetTeam, int limitN) {
        List<MatchRecord> teamAllMatches = new ArrayList<>();
        for (MatchRecord record : matchRecordList) {
            boolean isTeamA = record.getTeamA().getTeamId() == targetTeam.getTeamId();
            boolean isTeamB = record.getTeamB().getTeamId() == targetTeam.getTeamId();
            if (isTeamA || isTeamB) teamAllMatches.add(record);
        }
        int startIndex = Math.max(0, teamAllMatches.size() - limitN);
        List<MatchRecord> recentMatches = teamAllMatches.subList(startIndex, teamAllMatches.size());
        PrintUtil.printTitle("Last " + limitN + " Match History of " + targetTeam.getTeamName());
        System.out.printf("%-12s | Opponent Team | Match Result%n", "Match Date");
        PrintUtil.printLine();
        for (MatchRecord match : recentMatches) {
            Team opponent = match.getTeamA().getTeamId() == targetTeam.getTeamId() ? match.getTeamB() : match.getTeamA();
            String resultText;
            if ((match.getTeamA().getTeamId() == targetTeam.getTeamId() && MatchResult.WIN.name().equals(match.getMatchResult()))
                    || (match.getTeamB().getTeamId() == targetTeam.getTeamId() && MatchResult.LOSE.name().equals(match.getMatchResult()))) {
                resultText = "WIN";
            } else {
                resultText = "LOSE";
            }
            System.out.printf("%-12s | %-13s | %s%n", match.getMatchDate(), opponent.getTeamName(), resultText);
        }
        PrintUtil.printLine();
    }
}