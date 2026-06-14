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