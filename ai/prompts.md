# prompts.md

## Prompt 01

Time：2026-06-03 21：48
Tool/Model:Doubao
Agent Role:AI-Architect
Related Commit:deb4e36

### MY prompt

Prompt: I have finalized the overall framework of the Java project by myself, please assist me to polish the plan.md according to my structural arrangement.

### AI Response Summary

AI optimized the wording and layout of plan.md, sorted development phases and class classification following my original outline without changing core ideas.

### MY decision
Adopted AI’s format and wording optimization; reserved all my self-defined project structure, class list and development schedule.

## Prompt 02

Time：2026-06-04 16:07
Tool/Model:ChatGPT
Agent Role:AI-Architect
Related Commit:623c1e3

### My prompt

Prompt:I independently designed the complete OOP class structure and inheritance for all 7 model classes. Please draft the Java code based on my design. 

### AI Response Summary

AI-Architect drafted standard OOP class structure and Java code according to my full design.

### My decision
Select the suitable class and use them in the Model Package

## Prompt 03

Time：2026-06-11 20:48
Tool/Model:ChatGPT
Agent Role:AI-Archtect
Related Commit:4bc5eca

### My prompt

Prompt:Please review my 7 core Java classes in Model package against OOP requirements. Check inheritance, aggregation, association, collection usage and code standard. Point out existing problems and provide modification solutions and complete revised code

### AI Response Summary

AI fully checked all classes and listed problems: unreasonable inheritance of Hero, missing class association and ArrayList collection, no Enum applied, poor code format and incomplete data relation in MatchRecord. Meanwhile, it gave detailed revision plans and optimized code for all classes.

### My decision

Accepted all problem analysis and optimization suggestions. Revised inheritance logic, added collections, class association methods and Enum class, and fixed code format issues.

## Prompt 04

Time：2026-06-11 21:24
Tool/Model:ChatGPT
Agent Role:AI-implementation
Related Commit:bbd2e0a

### My prompt

Prompt:Please generate a complete Main startup class for my Java project, initialize all objects and build inter-class relationships, adopt English variable names and satisfy the specified dataset quantity requirements.

### AI Response Summary

AI generated the full Main class code directly. However, part of the object allocation logic, team assignment rules and collection calling details did not match my existing Model class design and present project rules. There were also mismatches between constructor parameters and entity definitions.

### My decision

I manually revised the inconsistent parameter parts, adjusted the team and player distribution logic, fixed the object association binding errors line by line, checked import statements, and repeatedly debugged the program. After multiple modifications, the code finally ran normally and passed the dataset quantity inspection.

## Prompt 05
Time：2026-06-12 15:30
Tool/Model: Doubao
Agent Role: AI-Implementation
Related Commit: 6a4e04f

### My prompt
Implement player lookup feature: support searching player by ID or name, then print player ID, name, affiliated team, level, win rate, owned heroes and each hero's equipped equipment following coursework requirements.

### AI Response Summary
AI provided two lookup static methods (by ID and by name) and full formatted player information print method covering all required output items. 

### My decision
I integrated the lookup and print methods into my own Main class directly.

## Prompt 06
Time：2026-06-12
Tool/Model: Doubao
Agent Role: AI-Review
Related Commit:505de8a

### My prompt
Please review my complete Main code, fix compile errors and logic problems.

### AI Response Summary
The review found getter method name mismatch error and uninitialized player win rate; provided fully corrected full Main code, added test invocation for player lookup feature.

### My decision
According to the suggestions, I find the error in the code and revise them successful

## Prompt 08
Time：2026-06-14
Tool/Model: Doubao
Agent Role: AI-Architect
Related Commit: 875b39e

### My prompt
Design the Team Overview module structure: implement team search by ID/name, calculate and print team name, member list, average level, total matches, win rate and top-level player. Split independent methods and define calculation rules, compatible with existing entity classes.

### AI Response Summary
Designed two team lookup methods and four statistical calculation sub-methods, plus a unified overview print method. 

### My decision
I confirmed the overall module architecture, approved the method division and statistical logic rules. I will follow this design to complete subsequent code implementation.

## Prompt 09
Time：2026-06-14
Tool/Model: Doubao
Agent Role: AI-Review
Related Commit: 3b10ad2

### My prompt
Check the team match statistics code, there exists method name mismatch 

### AI Response Summary
Provided fully corrected count total matches and win rate calculation methods, adjusted team judgment variables to isTeamA/isTeamB, kept original win/lose judgment rule unchanged.

### My decision
I replaced the two statistical methods in Main class with the corrected code, checked every getter name and team ID comparison logic line by line, recompiled and ran the program. The team total match count and win rate calculate normally now, all team overview display items output completely as required.

## Prompt 10
Time：2026-06-14
Tool/Model: Testing Agent
Related Commit: 0c380b0

### My prompt
Verify all modules after code reformatting and comment adding: entity initialization, delete operations, player lookup, team overview statistics, check every function output is consistent with before optimization, no new bugs introduced.

### AI Response Summary
List all test points one by one, check initialization quantity, deletion result, player full info display, team average level, match count, win rate and top player output. Confirm code layout adjustment only changes format and comments, business logic stays unchanged.

### My decision
I executed the whole program repeatedly, checked all console output content and numerical results are exactly the same as before reformatting. Every test item passes, formatting and comment adding did not bring any functional error.

## Prompt 11
Time：2026-06-14
Tool/Model: Implement Agent
Related Commit: 0c635a1

### My prompt
Write hero lookup-by-name and detail print methods. My Hero class has no type field; implement base stats, equipped equipment, owning players, plus reserved recommended equipment slot, add null check and test call code.

### AI Response Summary
Built name lookup and detail print static methods, removed hero type output to match entity structure, added boundary checks, implemented all required display items and supplied test code.

### My decision
I manually used methods into the Main class and checked each getter method matches my own entity classes. I manually ran the program and triggered the hero lookup test myself, confirmed all hero detail contents printed completely and stably with no runtime exceptions.

## Prompts 12
Time: 2026-06-17
Tool/Model: Test/Reeview Agent
Related Commit: 50939e4

### My prompt
You act as Test-Agent to inspect my complete Main.java source code, find compile errors and hidden runtime bugs, refactor the full code completely without removing any original test logic, output a fully runnable corrected Main class.

### AI Response Summary
Identified two core hidden defects: local list shadow static global collection, duplicate Admin variable declaration;
Clean all invalid bugs: parameter labels in constructor and method parameters.

### My decision
I manually overwrite the whole Main.java file with the repaired complete code provided by Test-Agent.

## Prompts 13
Time: 2026-06-17
Tool/Model:Ghatgpt
Related Commit:ac51380

### My prompt
Act as AI-Review to audit Main.java code, find why the newly added equipment ranking and match history modules have no valid data output, locate the core error, provide minimal fix code and explain the bug principle.

### AI Response Summary
full code scanning, identified the variable shadowing issue between local collection variables and static global lists, explained how this scope conflict isolated program data.

### My decision
I analyzed the review conclusion from AI-Review, manually modified the collection initialization code in main function.
