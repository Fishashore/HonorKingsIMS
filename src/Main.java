import Model.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 程序入口主类，负责实体初始化、功能调用、全部业务方法封装
 */
public class Main {
    public static List<Equipment> equipmentList;
    public static List<Hero> heroList;
    public static List<Team> teamList;
    public static List<Player> playerList;
    public static List<MatchRecord> matchRecordList;
    public static void main(String[] args) {
        // ========== 1. 装备列表初始化 ==========
        equipmentList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            Equipment equipment = new Equipment(i, "Equipment_" + i, 10 + i);
            equipmentList.add(equipment);
        }

        // ========== 2. 英雄列表初始化 ==========
        heroList = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            Hero hero = new Hero(i, "Hero_" + i, 2800.0 + i * 10, 180.0 + i);
            hero.addEquipment(equipmentList.get(i % 20));
            hero.addEquipment(equipmentList.get((i + 3) % 20));
            heroList.add(hero);
        }

        // ========== 3. 三支队伍创建并装入集合 ==========
        Team teamAlpha = new Team(1, "Team_Alpha", "Coach_A");
        Team teamBeta = new Team(2, "Team_Beta", "Coach_B");
        Team teamGamma = new Team(3, "Team_Gamma", "Coach_C");
        teamList = new ArrayList<>();
        teamList.add(teamAlpha);
        teamList.add(teamBeta);
        teamList.add(teamGamma);

        // ========== 4. 玩家批量创建并分配至对应队伍 ==========
        playerList = new ArrayList<>();

        // Alpha队伍 5名玩家
        for (int i = 1; i <= 5; i++) {
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamAlpha.addPlayer(player);
            player.setBelongTeam(teamAlpha);
            playerList.add(player);
        }

        // Beta队伍 5名玩家
        for (int i = 6; i <= 10; i++) {
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamBeta.addPlayer(player);
            player.setBelongTeam(teamBeta);
            playerList.add(player);
        }

        // Gamma队伍 5名玩家
        for (int i = 11; i <= 15; i++) {
            Player player = new Player(i, "Player_" + i, 10 + i, 0.40 + i * 0.015);
            player.addHero(heroList.get(i % 15));
            player.addHero(heroList.get((i + 1) % 15));
            player.addHero(heroList.get((i + 2) % 15));
            teamGamma.addPlayer(player);
            player.setBelongTeam(teamGamma);
            playerList.add(player);
        }

        // ========== 5. 比赛记录初始化 ==========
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

        // ========== 6. 基础信息打印测试 ==========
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

        System.out.println("\nDataset initialization completed! All quantity requirements satisfied.");
        System.out.println("Total Teams: " + teamList.size());
        System.out.println("Total Players: " + playerList.size());
        System.out.println("Total Heroes: " + heroList.size());
        System.out.println("Total Equipment: " + equipmentList.size());
        System.out.println("Total Match Records: " + matchRecordList.size());

        // ========== 7. 删除功能测试 ==========
        // 从队伍移除玩家
        System.out.println("\n===== Delete Player From Team =====");
        int originalMemberNum = teamAlpha.getMemberList().size();
        Player removeP = teamAlpha.getMemberList().get(0);
        teamAlpha.removePlayer(removeP);
        playerList.remove(removeP);
        System.out.println("Original members: " + originalMemberNum);
        System.out.println("Members after deletion: " + teamAlpha.getMemberList().size());

        // 玩家移除英雄
        System.out.println("\n===== Remove Hero From Player =====");
        Hero removeH = testPlayer.getOwnedHeroList().get(0);
        boolean removeHeroResult = testPlayer.removeHero(removeH);
        System.out.println("Remove hero success: " + removeHeroResult);
        System.out.println("Player hero count now: " + testPlayer.getOwnedHeroList().size());

        // 英雄卸下装备
        System.out.println("\n===== Uninstall Equipment From Hero =====");
        Equipment removeEq = testHero.getEquipmentList().get(0);
        boolean removeEqResult = testHero.removeEquipment(removeEq);
        System.out.println("Uninstall equipment success: " + removeEqResult);
        System.out.println("Hero equipment count now: " + testHero.getEquipmentList().size());

        // ========== 8. 玩家查找功能测试 ==========
        System.out.println("\n===== Player Lookup Test =====");
        Player pById = findPlayerById(playerList, 3);
        printFullPlayerInfo(pById);

        Player pByName = findPlayerByName(playerList, "Player_4");
        printFullPlayerInfo(pByName);

        // ========== 9. 队伍总览功能测试 ==========
        System.out.println("\n===== Team Overview Test =====");
        Team t1 = findTeamById(teamList, 1);
        printTeamOverview(t1, matchRecordList);

        Team t2 = findTeamByName(teamList, "Team_Beta");
        printTeamOverview(t2, matchRecordList);

        //  ========== 10.英雄详情查询 ============
        System.out.println("\n===== Hero Detail Lookup Test =====");
        Hero targetHero = findHeroByName(heroList, "Hero_3");
        printHeroDetails(targetHero, playerList);

        // 排行榜：取前8名，按胜率排序
        printPlayerLeaderboard(playerList, 8, 1);
        // 排行榜：取前10名，按等级排序
        printPlayerLeaderboard(playerList, 10, 2);

        // ========== 11.权限管理功能测试 ==========
        // 管理员新增玩家测试
        Player newTestPlayer = new Player(16, "Player_16", 13, 0.48);
        adminOperate(systemAdmin, "add", newTestPlayer);

        // 普通玩家查看自身信息
        Player loginPlayer = playerList.get(1);
        playerOperate(loginPlayer, "viewSelfInfo");

        // 普通玩家尝试执行删除操作（无权限拦截）
        playerOperate(loginPlayer, "delete");

        // ========== 12 装备使用量排名测试 ==========
        printEquipmentUsageRanking();

        // ========== 13 队伍最近N场对局记录测试（查询Team_Alpha最近4场） ==========
        Team queryTeam = findTeamById(teamList, 1);
        printTeamRecentMatches(queryTeam, 4);
    }
       
    // ====================== 玩家查找相关方法 ======================
    /**
     * 根据玩家ID查找指定玩家
     * @param playerList 全部玩家集合
     * @param targetId 目标玩家ID
     * @return 找到返回玩家对象，找不到返回null
     */
    public static Player findPlayerById(List<Player> playerList, int targetId) {
        for (Player p : playerList) {
            if (p.getId() == targetId) {
                return p;
            }
        }
        return null;
    }

    /**
     * 根据玩家姓名查找指定玩家
     * @param playerList 全部玩家集合
     * @param targetName 目标玩家名称
     * @return 找到返回玩家对象，找不到返回null
     */
    public static Player findPlayerByName(List<Player> playerList, String targetName) {
        for (Player p : playerList) {
            if (p.getName().equals(targetName)) {
                return p;
            }
        }
        return null;
    }

    /**
     * 打印玩家完整详细信息
     * @param targetPlayer 待打印玩家对象
     */
    public static void printFullPlayerInfo(Player targetPlayer) {
        if (targetPlayer == null) {
            System.out.println("No matching player found.");
            return;
        }

        System.out.println("\n===== Complete Player Information =====");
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
            if (eqList.isEmpty()) {
                System.out.println("      None");
            } else {
                for (Equipment eq : eqList) {
                    System.out.println("      * " + eq.getEqName());
                }
            }
        }
        System.out.println("=======================================\n");
    }

    // ====================== 队伍查找 & 统计计算方法 ======================
    /**
     * 根据队伍ID查找队伍
     * @param teamList 全部队伍集合
     * @param targetTeamId 目标队伍ID
     * @return 找到返回队伍对象，找不到返回null
     */
    public static Team findTeamById(List<Team> teamList, int targetTeamId) {
        for (Team t : teamList) {
            if (t.getTeamId() == targetTeamId) {
                return t;
            }
        }
        return null;
    }

    /**
     * 根据队伍名称查找队伍
     * @param teamList 全部队伍集合
     * @param targetTeamName 目标队伍名称
     * @return 找到返回队伍对象，找不到返回null
     */
    public static Team findTeamByName(List<Team> teamList, String targetTeamName) {
        for (Team t : teamList) {
            if (t.getTeamName().equals(targetTeamName)) {
                return t;
            }
        }
        return null;
    }

    /**
     * 计算队伍内玩家平均等级
     * @param targetTeam 目标队伍
     * @return 平均等级数值
     */
    public static double calcAvgLevel(Team targetTeam) {
        List<Player> memberList = targetTeam.getMemberList();
        if (memberList.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Player p : memberList) {
            sum += p.getLevel();
        }
        return (double) sum / memberList.size();
    }

    /**
     * 统计该队伍总共参赛场次
     * @param targetTeam 目标队伍
     * @param matchRecordList 全部比赛记录
     * @return 参赛总场次数
     */
    public static int countTeamTotalMatches(Team targetTeam, List<MatchRecord> matchRecordList) {
        int total = 0;
        for (MatchRecord record : matchRecordList) {
            // 通过队伍唯一ID比对，规避对象地址不等问题
            if (record.getTeamA().getTeamId() == targetTeam.getTeamId()
                    || record.getTeamB().getTeamId() == targetTeam.getTeamId()) {
                total++;
            }
        }
        return total;
    }

    /**
     * 计算队伍胜率
     * @param targetTeam 目标队伍
     * @param matchRecordList 全部比赛记录
     * @return 胜率小数（0~1）
     */
    public static double calcTeamWinRate(Team targetTeam, List<MatchRecord> matchRecordList) {
        int total = 0;
        int winCnt = 0;
        for (MatchRecord record : matchRecordList) {
            boolean isTeamA = record.getTeamA().getTeamId() == targetTeam.getTeamId();
            boolean isTeamB = record.getTeamB().getTeamId() == targetTeam.getTeamId();

            // 本场不含该队伍，跳过
            if (!isTeamA && !isTeamB) {
                continue;
            }

            total++;
            String res = record.getMatchResult();
            // A队WIN则主队获胜，B队LOSE则客队获胜
            if ((isTeamA && res.equals(MatchResult.WIN.name()))
                    || (isTeamB && res.equals(MatchResult.LOSE.name()))) {
                winCnt++;
            }
        }
        // 无参赛场次，胜率记0
        if (total == 0) {
            return 0.0;
        }
        return (double) winCnt / total;
    }

    /**
     * 获取队内等级最高的玩家（核心队员）
     * @param targetTeam 目标队伍
     * @return 等级最高Player对象
     */
    public static Player getTopPlayer(Team targetTeam) {
        List<Player> memberList = targetTeam.getMemberList();
        if (memberList.isEmpty()) {
            return null;
        }
        Player top = memberList.get(0);
        for (Player p : memberList) {
            if (p.getLevel() > top.getLevel()) {
                top = p;
            }
        }
        return top;
    }
    /**
     * 完整打印队伍总览全部信息
     * @param targetTeam 目标队伍
     * @param matchRecordList 全部比赛记录集合
     */
    public static void printTeamOverview(Team targetTeam, List<MatchRecord> matchRecordList) {
        if (targetTeam == null) {
            System.out.println("Target team not found.");
            return;
        }
        System.out.println("\n===== Team Overview Details =====");
        // 1.队伍名称
        System.out.println("Team Name: " + targetTeam.getTeamName());

        // 2.全部队员列表
        System.out.println("\nAll Team Members:");
        List<Player> members = targetTeam.getMemberList();
        if (members.isEmpty()) {
            System.out.println("No players in this team");
        } else {
            for (Player p : members) {
                System.out.println(" - Player ID:" + p.getId() + " | Name:" + p.getName() + " | Level:" + p.getLevel());
            }
        }
        // 3.队员平均等级
        double avgLv = calcAvgLevel(targetTeam);
        System.out.printf("\nAverage Player Level: %.2f%n", avgLv);

        // 4.总参赛场次
        int totalMatch = countTeamTotalMatches(targetTeam, matchRecordList);
        System.out.println("Total Participated Matches: " + totalMatch);

        // 5.队伍胜率
        double winRate = calcTeamWinRate(targetTeam, matchRecordList);
        System.out.printf("Team Win Rate: %.2f%%%n", winRate * 100);

        // 6.队内等级最高队员
        Player topP = getTopPlayer(targetTeam);
        if (topP != null) {
            System.out.println("\nTop Player(Highest Level):");
            System.out.println(" ID:" + topP.getId() + " | Name:" + topP.getName() + " | Level:" + topP.getLevel());
        }
        System.out.println("===================================\n");
    }
        /**
     * 根据英雄名称精确查找英雄
     * @param heroList 全局英雄集合
     * @param heroName 目标英雄完整名称
     * @return 匹配成功返回Hero对象，无匹配返回null
     */
    public static Hero findHeroByName(List<Hero> heroList, String heroName) {
        for (Hero hero : heroList) {
            if (hero.getName().equals(heroName)) {
                return hero;
            }
        }
        return null;
    }

    /**
     * 打印完整英雄详情
     * @param targetHero 待展示英雄对象
     * @param playerList 全局玩家集合，筛选持有该英雄的玩家
     */
    public static void printHeroDetails(Hero targetHero, List<Player> playerList) {
        if (targetHero == null) {
            System.out.println("Target hero not found.");
            return;
        }

        System.out.println("\n===== Hero Full Details =====");
        // 1.英雄名称
        System.out.println("Hero Name: " + targetHero.getName());

        // 2.基础属性 HP、攻击力
        System.out.println("\nBase Stats:");
        System.out.printf("HP: %.2f | Attack: %.2f%n", targetHero.getHp(), targetHero.getAttack());

        // 3.已穿戴装备列表
        List<Equipment> equipList = targetHero.getEquipmentList();
        System.out.println("\nEquipped Compatible Equipment:");
        if (equipList.isEmpty()) {
            System.out.println("  No equipment equipped");
        } else {
            for (Equipment eq : equipList) {
                System.out.println("  - " + eq.getEqName());
            }
        }

        // 4.拥有该英雄的全部玩家
        System.out.println("\nPlayers who own this hero:");
        boolean hasOwner = false;
        for (Player p : playerList) {
            if (p.getOwnedHeroList().contains(targetHero)) {
                System.out.println("  Player ID:" + p.getId() + " | Name:" + p.getName());
                hasOwner = true;
            }
        }
        if (!hasOwner) {
            System.out.println("  No player owns this hero currently");
        }

        // 5.推荐出装预留扩展位
        System.out.println("\nRecommended Equipment Build:");
        System.out.println("  [Function reserved for future expansion]");

        System.out.println("========================================\n");
    }
        /**
     * 玩家排行榜通用打印入口
     * @param playerList 全局玩家集合
     * @param topN 展示前N名
     * @param sortType 排序标识：1胜率 2等级 3自定义评分
     */
    public static void printPlayerLeaderboard(List<Player> playerList, int topN, int sortType) {
        // 复制一份新列表，不修改原集合
        List<Player> playerCopy = new ArrayList<>(playerList);

        // 多分支排序
        switch (sortType) {
            case 1:
                // 胜率降序，同分按ID升序
                playerCopy.sort((p1, p2) -> {
                    if (Double.compare(p2.getWinRate(), p1.getWinRate()) != 0) {
                        return Double.compare(p2.getWinRate(), p1.getWinRate());
                    } else {
                        return Integer.compare(p1.getId(), p2.getId());
                    }
                });
                break;
            case 2:
                // 等级降序，同分按ID升序
                playerCopy.sort((p1, p2) -> {
                    if (Integer.compare(p2.getLevel(), p1.getLevel()) != 0) {
                        return Integer.compare(p2.getLevel(), p1.getLevel());
                    } else {
                        return Integer.compare(p1.getId(), p2.getId());
                    }
                });
                break;
            case 3:
                // 自定义评分降序
                playerCopy.sort((p1, p2) -> {
                    double score1 = p1.getLevel() * 100 + p1.getWinRate() * 500;
                    double score2 = p2.getLevel() * 100 + p2.getWinRate() * 500;
                    if (Double.compare(score2, score1) != 0) {
                        return Double.compare(score2, score1);
                    } else {
                        return Integer.compare(p1.getId(), p2.getId());
                    }
                });
                break;
            default:
                System.out.println("Invalid sort type");
                return;
        }

        // 限制最多输出topN条
        int showCount = Math.min(topN, playerCopy.size());

        System.out.println("\n===== Player Leaderboard (Top " + showCount + ") =====");
        System.out.printf("%-5s | %-6s | %-8s | %-10s%n", "Rank", "ID", "Name", "Sort Value");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < showCount; i++) {
            Player p = playerCopy.get(i);
            String valText;
            if (sortType == 1) valText = String.format("%.2f%%", p.getWinRate()*100);
            else if (sortType == 2) valText = p.getLevel()+"";
            else valText = String.format("%.1f", p.getLevel()*100 + p.getWinRate()*500);

            System.out.printf("%-5d | %-6d | %-8s | %-10s%n",
                    i+1, p.getId(), p.getName(), valText);
        }
        System.out.println("========================================================\n");
    }
        // ====================== 权限管理模块：管理员/普通玩家权限分发 ======================
    /**
     * 管理员操作入口：新增、删除、编辑全部实体
     * @param admin 管理员对象
     * @param opType 操作类型 add / delete / edit
     * @param targetObj 待操作实体对象
     */
    public static void adminOperate(Admin admin, String opType, Object targetObj) {
        if (!"ADMIN".equals(admin.getUserRole())) {
            System.out.println("Permission denied: Not administrator account");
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
                System.out.println("Unknown operation type");
        }
    }

    /**
     * 普通玩家受限操作入口
     * @param player 当前登录玩家
     * @param opType 操作标识
     */
    public static void playerOperate(Player player, String opType) {
        if (!"PLAYER".equals(player.getUserRole())) {
            System.out.println("Permission denied: Not normal player account");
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
                System.out.println("Permission denied, unsupported operation");
        }
    }

    /**
     * 管理员通用新增实体
     */
    private static void addEntity(Object obj) {
        if (obj instanceof Player) {
            playerList.add((Player) obj);
        } else if (obj instanceof Hero) {
            heroList.add((Hero) obj);
        } else if (obj instanceof Equipment) {
            equipmentList.add((Equipment) obj);
        } else if (obj instanceof Team) {
            teamList.add((Team) obj);
        } else if (obj instanceof MatchRecord) {
            matchRecordList.add((MatchRecord) obj);
        } else {
            System.out.println("Unsupported entity type");
            return;
        }
        System.out.println("Add entity success");
    }

    /**
     * 管理员通用删除实体
     */
    private static void deleteEntity(Object obj) {
        boolean delSuccess = false;
        if (obj instanceof Player) {
            delSuccess = playerList.remove((Player) obj);
        } else if (obj instanceof Hero) {
            delSuccess = heroList.remove((Hero) obj);
        } else if (obj instanceof Equipment) {
            delSuccess = equipmentList.remove((Equipment) obj);
        } else if (obj instanceof Team) {
            delSuccess = teamList.remove((Team) obj);
        } else if (obj instanceof MatchRecord) {
            delSuccess = matchRecordList.remove((MatchRecord) obj);
        } else {
            System.out.println("Unsupported entity type");
            return;
        }
        System.out.println(delSuccess ? "Delete entity success" : "Target entity not exists");
    }

   
    private static void editEntity(Object obj) {
        System.out.println("Entity edit logic executed");
    }

    // ========== 玩家权限对应具体实现方法 ==========
    private static void viewOwnInfo(Player player) {
        System.out.println("\n===== Personal Self Info =====");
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
        // 可在这里调用排行榜、队伍列表等公开接口
    }
    // ====================== Equipment Statistics: Rank by hero usage count ======================
    /**
     * Count how many heroes use each equipment, sort equipment descending by usage quantity
     * Ranking Formula: Sort key = total number of heroes that equipped this equipment
     */
    public static void printEquipmentUsageRanking() {
    Map<Equipment, Integer> equipUsageCount = new HashMap<>();
    for (Equipment eq : equipmentList) {
        equipUsageCount.put(eq, 0);
    }
    // Count each hero's equipped equipment
    for (Hero hero : heroList) {
        List<Equipment> heroEquips = hero.getEquipmentList();
        for (Equipment eq : heroEquips) {
            equipUsageCount.put(eq, equipUsageCount.get(eq) + 1);
        }
    }
    // Sort equipment from highest usage to lowest
    List<Map.Entry<Equipment, Integer>> sortedEquipList = new ArrayList<>(equipUsageCount.entrySet());
    sortedEquipList.sort((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()));

    System.out.println("\n======== Equipment Usage Ranking (Metric: Number of heroes using it) =====");
    System.out.printf("%-4s | %-15s | Hero Usage Count%n", "Rank", "Equipment Name");
    System.out.println("------------------------------------------------------");
    int rank = 1;
    for (Map.Entry<Equipment, Integer> entry : sortedEquipList) {
        Equipment eq = entry.getKey();
        int count = entry.getValue();
        System.out.printf("%-4d | %-15s | %d%n", rank, eq.getEqName(), count);
        rank++;
    }
    System.out.println("======================================================================\n");
    }

    // ======================  Match History: Get last N matches of target team ======================
    /**
    * Query latest N match records of target team, print opponent, date, final result
     * @param targetTeam target team to query match history
     * @param limitN show latest N matches
     */
    public static void printTeamRecentMatches(Team targetTeam, int limitN) {
        List<MatchRecord> teamAllMatches = new ArrayList<>();
        // Filter all matches that this team participated
        for (MatchRecord record : matchRecordList) {
            boolean isTeamA = record.getTeamA().getTeamId() == targetTeam.getTeamId();
            boolean isTeamB = record.getTeamB().getTeamId() == targetTeam.getTeamId();
            if (isTeamA || isTeamB) {
                teamAllMatches.add(record);
            }
        }
        // Take latest N records (match list ordered by creation date ascending)
        int startIndex = Math.max(0, teamAllMatches.size() - limitN);
        List<MatchRecord> recentMatches = teamAllMatches.subList(startIndex, teamAllMatches.size());

        System.out.printf("\n=======  Last %d Match History of %s =====%n", limitN, targetTeam.getTeamName());
        System.out.printf("%-12s | Opponent Team | Match Result%n", "Match Date");
        System.out.println("------------------------------------------------------");
        for (MatchRecord match : recentMatches) {
            Team opponent;
            if (match.getTeamA().getTeamId() == targetTeam.getTeamId()) {
                opponent = match.getTeamB();
            } else {
                opponent = match.getTeamA();
            }
            String resultText;
            if ((match.getTeamA().getTeamId() == targetTeam.getTeamId() && MatchResult.WIN.name().equals(match.getMatchResult()))
                    || (match.getTeamB().getTeamId() == targetTeam.getTeamId() && MatchResult.LOSE.name().equals(match.getMatchResult()))) {
                resultText = "WIN";
            } else {
                resultText = "LOSE";
            }
            System.out.printf("%-12s | %-13s | %s%n", match.getMatchDate(), opponent.getTeamName(), resultText);
        }
        System.out.println("======================================================\n");
    }
}