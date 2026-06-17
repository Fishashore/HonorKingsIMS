@startuml Game Model UML
package Model {
    abstract class Person {
        - id : int
        - name : String
        + Person()
        + Person(id:int,name:String)
        + getId() : int
        + setId(id:int) : void
        + getName() : String
        + setName(name:String) : void
        + abstract showInfo() : void
    }

    class Admin extends Person{
        - role : String
        - userRole : String = "ADMIN"
        + Admin()
        + Admin(id:int,name:String,role:String)
        + getRole() : String
        + setRole(role:String) : void
        + getUserRole() : String
        + showInfo() : void
    }

    class Player extends Person{
        - level : int
        - winRate : double
        - userRole : String = "PLAYER"
        - ownedHeroList : List<Hero>
        - belongTeam : Team
        + Player()
        + Player(id:int,name:String,level:int)
        + Player(id:int,name:String,level:int,winRate:double)
        + getLevel() : int
        + setLevel(level:int) : void
        + getWinRate() : double
        + setWinRate(winRate:double) : void
        + getOwnedHeroList() : List<Hero>
        + addHero(hero:Hero) : void
        + removeHero(targetHero:Hero) : boolean
        + getBelongTeam() : Team
        + setBelongTeam(belongTeam:Team) : void
        + getUserRole() : String
        + showInfo() : void
    }

    class Team{
        - teamId : int
        - teamName : String
        - coach : String
        - memberList : List<Player>
        + Team()
        + Team(teamId:int,teamName:String,coach:String)
        + getTeamId() : int
        + setTeamId(teamId:int) : void
        + getTeamName() : String
        + setTeamName(teamName:String) : void
        + getCoach() : String
        + setCoach(coach:String) : void
        + getMemberList() : List<Player>
        + addMember(player:Player) : void
        + addPlayer(player:Player) : void
        + removePlayer(targetPlayer:Player) : boolean
    }

    class Hero{
        - id : int
        - name : String
        - hp : double
        - attack : double
        - equipmentList : List<Equipment>
        + Hero()
        + Hero(id:int,name:String,hp:double,attack:double)
        + getId() : int
        + setId(id:int) : void
        + getName() : String
        + setName(name:String) : void
        + getHp() : double
        + setHp(hp:double) : void
        + getAttack() : double
        + setAttack(attack:double) : void
        + getEquipmentList() : List<Equipment>
        + addEquipment(equipment:Equipment) : void
        + removeEquipment(eq:Equipment) : boolean
        + showInfo() : void
    }

    class Equipment{
        - eqId : int
        - eqName : String
        - addAttack : int
        + Equipment()
        + Equipment(eqId:int,eqName:String,addAttack:int)
        + getEqId() : int
        + setEqId(eqId:int) : void
        + getEqName() : String
        + setEqName(eqName:String) : void
        + getAddAttack() : int
        + setAddAttack(addAttack:int) : void
    }

    enum MatchResult{
        WIN
        LOSE
        DRAW
    }

    class MatchRecord{
        - recordId : int
        - matchDate : String
        - matchResult : String
        - teamA : Team
        - teamB : Team
        + MatchRecord()
        + MatchRecord(recordId:int,matchDate:String,teamA:Team,teamB:Team,matchResult:String)
        + getRecordId() : int
        + setRecordId(recordId:int) : void
        + getMatchDate() : String
        + setMatchDate(matchDate:String) : void
        + getTeamA() : Team
        + setTeamA(teamA:Team) : void
        + getTeamB() : Team
        + setTeamB(teamB:Team) : void
        + getMatchResult() : String
        + setMatchResult(matchResult:String) : void
        + showRecord() : void
    }
}

Person <|-- Admin
Person <|-- Player

Team "1" o-- "*" Player : contains
Player "1" o-- "*" Hero : owns
Hero "1" o-- "*" Equipment : equips
MatchRecord "*" -- "2" Team : teamA / teamB
MatchRecord --> MatchResult : reference
Player --> Team : belongTeam
@enduml