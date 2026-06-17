## Test 01: Admin Info Print
Input:
Create Admin object and call showInfo()

Expected:
Output admin name and permission details

Actual:
Admin information printed fully

Result:
Pass

## Test 02: Player Info Print
Input:
Create Player object and call showInfo()

Expected:
Output player name and level

Actual:
Player information printed fully

Result:
Pass

## Test 03: Add Equipment to Hero
Input:
Add multiple Equipment instances to one Hero

Expected:
Equipment stored in hero equipment list

Actual:
Equipment added successfully

Result:
Pass

## Test 04: Add Player to Team
Input:
Add Player object into a Team

Expected:
Player exists in team member list

Actual:
Player added successfully

Result:
Pass

## Test 05: Check Dataset Quantity
Input:
Run Main to count all entities

Expected:
Meet required quantity limits

Actual:
All quantity rules satisfied

Result:
Pass

## Test 06: Delete Player From Team
Input:
Call removePlayer() to delete the first player inside Team Alpha

Expected:
Team member count decreases by 1, target player is removed from team member list

Actual:
Original members: 5, Members after deletion: 4, deletion executed normally

Result:
Pass

## Test 07: Remove Owned Hero From Player
Input:
Call removeHero() to delete the first hero owned by the selected player

Expected:
Method returns true, player's hero list size reduces by one

Actual:
Remove hero success: true, owned hero quantity updated correctly

Result:
Pass

## Test 08: Uninstall Equipment From Hero
Input:
Call removeEquipment() to delete the first equipment bound to a hero

Expected:
Method returns true, hero's equipment list size decreases by one

Actual:
Uninstall equipment success: true, equipment list updated normally

Result:
Pass

## Test 09: Look Up Player By ID
Input:
Invoke findPlayerById() with target player ID = 3, then print full 
player details

Expected:
Output player ID, name, affiliated team, level, win rate, owned heroes and each hero's equipped items completely

Actual:
All required information is printed completely without missing content

Result:
Pass

## Test 10: Look Up Player By Name
Input:
Invoke findPlayerByName() with target name "Player_4", then print full player details

Expected:
Matched player's full information displays completely

Actual:
Target player full data outputs correctly

Result:
Pass

## Test 11: Look Up Non-Existent Player (Abnormal Test)
Input:
Search player with non-existing ID 999

Expected:
Prompt text "No matching player found." appears

Actual:
Correct prompt is printed on console

Result:
Pass
## Test 12: Match Record Output Check
Input:
Call showRecord() on the first MatchRecord object

Expected:
Match date, participating teams and match result display normally

Actual:
Complete match record information outputs successfully

Result:
Pass

## Test 13: Team Match Statistics Calculation
Input:
Calculate total match count and win rate for Team_Alpha
Expected:
Valid non-negative integer match quantity and normal decimal win rate
Actual:
Match counting logic referenced wrong getter method at first, teamA/teamB access error, statistics value failed to compute
Result:
Fail

## Test 14: Team Overview Full Display
Input:
Call printTeamOverview() to print full stats of Team_Beta
Expected:
Team name, member list, average level, match count, win rate and top player all printed
Actual:
Average level calculation division by empty member list triggered exception, top player info missing
Result:
Fail

## Test 15: Hero Lookup By Exact Name
Input:
Search hero named "Hero_3" and output hero details
Expected:
Hero base stats, equipped equipment and owning players fully displayed
Actual:
Typo in hero name parameter input, cannot locate target hero, detail content not printed
Result:
Fail

## Test 16: Hero Details Full Content Verify
Input:
Locate valid hero and trigger detail print function
Expected:
HP, attack value, equipment list, owner players and recommended equipment placeholder all show up
Actual:
Owning player traversal loop logic error, no player data displayed; remaining content normal
Result:
Fail

## Test 17: Fix Team Statistics & Retest
Input:
Revise team getter calling code, correct team ID comparison logic and re-run statistics
Expected:
Match count and win rate compute accurately
Actual:
Total matches and team win rate output correct numerical values
Result:
Pass

## Test 18: Retest Team Overview Print
Input:
Add empty member list judgment protection, re-execute team overview print
Expected:
All six blocks of team overview information output completely
Actual:
Every required module displays correctly without exceptions
Result:
Pass

## Test 19: Hero Name Lookup Retest
Input:
Correct hero name string to exact match "Hero_3" and call lookup method again
Expected:
Target hero successfully matched and detail panel printed
Actual:
Hero found normally, detail page fully rendered
Result:
Pass

## Test 20: Equipment Usage Ranking
Input:
Sort all equipment by the number of equipped heroes in descending order
Expected:
Complete ranking table with rank number, equipment name and usage count printed neatly
Actual:
Ranking sorted correctly, statistics count accurate, table layout intact
Result:
Pass

## Test 21: Team Recent Match History Output
Input:
Call printTeamRecentMatches() to query the latest 4 matches of Team_Alpha
Expected:
A formatted table showing match date, rival team name and match result for each record
Actual:
Complete match history table printed with accurate sorted records and neat layout
Result:
Pass

