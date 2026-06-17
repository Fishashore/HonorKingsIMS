1. Which AI tools or models did you use?
Doubao and ChatGPT
2. Which prompt was the most useful? Why?
The most valuable prompt: Help me optimize the program interface and functions, provide multiple independent and reasonable optimization solutions. Only remodel step by step based on the functions I select, and offer easy-to-follow step-by-step operation guides.
The original program can run completely, yet its console output is messy, and file I/O logs lack classification. This prompt guided the AI to sort out all feasible optimization directions systematically without arbitrarily overturning my previously stabilized code. The AI split optimizations into multiple independent modules that would not interfere with each other, leaving the final screening and judgment to me.
I voluntarily discarded modules requiring massive and complicated revisions, and only picked two simple, easy-to-implement optimizations: a unified printing utility class, and separated operation logs & error logs. All revision content was fully decided by myself. After confirming the optimization items, the AI instructed me on code writing. Before copying each revised code snippet to run locally, I would fully understand its underlying logic to ensure proper application.
3. Which AI-generated suggestion was wrong, incomplete, or misleading?
The code provided by the AI contained underlying logical flaws and hidden risks of variable confusion, which could be misleading.
For one thing, this reconstruction plan demanded extensive rewriting of the already debugged access verification code with a huge volume of modifications. The AI only output full code blocks at once without breaking them down into easy-to-follow step-by-step revision guides, making it hard for me to quickly grasp the complete permission judgment logic. Direct copying would damage the mature existing admin/player access interception mechanism, easily triggering compilation errors and complete failure of add, delete, modify and query permission controls.
For another, the plan had multiple hidden risks of duplicate variable naming and variable mix-ups, leading to disordered object matching logic and incorrect output of core functions such as data queries and permission judgments.
4. How did you check whether AI-generated code was correct?
1.Step-by-step local testing: Copy the AI-generated utility classes and revised Main code into the project for full compilation and operation. Check if console outputs meet expectations, and troubleshoot issues including null pointers, blank exported files, and errors caused by invalid inputs.
2.Line-by-line logical verification: Every time I received a new piece of code, I asked the AI to explain the function of each line. I cross-checked whether all required functions were covered against the assignment grading rubric. If the code lacked null value fault tolerance or complete prompt texts, I submitted revision requests to the AI and carried out a second round of testing after the supplements were finished.
5. What bugs did you fix yourself instead of asking AI to fix?
1.Missing names of global static collection variables when copying AI code, resulting in unreadable datasets for player and hero query functions.
2.Conflicting local variable names in loops traversing Hero and Player objects, leading to blank console outputs.
3.Disorganized and ungrammatical menu prompt texts; adjusted wording to improve readability.
6. What Java concept did you understand better after using AI?
1.Inheritance: The AI designed an abstract parent class Person, with Admin and Player as its subclasses that inherit common attributes including ID and name while retaining exclusive role permissions respectively. Explanations from the AI helped me fully comprehend the underlying logic of the entire account and role system.
2.File Input/Output (File IO): The AI encapsulated a unified FileIOUtil utility class with functions including single-line writing, batch report export, layered logging and persistent data storage. By practicing reading and writing TXT files, I distinguished between append writing and overwrite writing, and mastered the full workflow of local text data storage.
7. What Java concept are you still unsure about?
1.Underlying principles of composite Lambda sorting: Lambda expressions are adopted for multi-condition ranking sorting, yet I have vague understanding of the underlying execution logic of multi-layer composite score sorting.
2.Custom layered business exceptions: I cannot independently create dedicated Exception classes to distinguish IO exceptions from data query exceptions, and remain unskilled at writing standardized layered exception handling logic.
3.Complete calling logic of static and non-static members: I sometimes confuse the boundaries where static methods access instance variables and instance methods call static variables, and lack a clear grasp of the lifecycle of static variables resident in memory.
4.Interfaces and polymorphism expansion: I struggle to understand the applicable scenarios of interfaces versus abstract classes.
8. Did AI make the project easier, harder, or both? Explain.
The AI brought prominent advantages:
1.It generated basic code frameworks, menu interactions, data query statistics and File IO utility classes, saving me from writing hundreds of lines of repetitive foundational code from scratch.
2.It built core functional modules, including leaderboards, equipment usage rate statistics, admin/player access verification, and local file report export.
3.It provided step-by-step reconstruction tutorials and complete test operation guides.
4.When bugs appeared in the program, I could ask the AI to locate problems and offer reference fixes, greatly cutting down debugging time.
There were minor drawbacks as well:
1.The AI occasionally produced complex expansion solutions requiring large-scale revisions, featuring lengthy code and high barriers to underlying logic comprehension, making it tough to fully understand at a glance.
2.When outputting thousands of lines of complete Main code in one go, hidden bugs such as mismatched class names and variables often appeared, requiring line-by-line inspection and manual revisions on my part.
9. Which parts of the final project were mainly written by you?
1.Complete test documents: all test cases, operation inputs, expected results and actual runtime phenomena.
2.Markdown document composition: prompts.md, agent-log.md, reflection.md, plan.md, program function descriptions and step-by-step test operation procedures.
3.Independent screening and trimming of AI optimization schemes: I voluntarily abandoned complex login modules and only finalized two lightweight optimizations for revision.
4.Manual fixing of bugs such as class name and variable spelling errors introduced by AI code; independent revision of all menu prompt texts.
5.Comprehensive item-by-item verification: running all menu functions one by one, checking locally generated TXT files, and cross-referencing the grading rubric item by item to fill functional gaps.
10. Which parts were mainly generated or heavily assisted by AI?
1.Core business code: full source code of the Main main class, FileIOUtil file utility class and PrintUtil printing utility class.
2.Architecture design of classes under the Model package: abstract class Person, Admin, Player, Team, Hero, Equipment, MatchRecord, and enumeration MatchResult.
3.Core business functional logic: bidirectional player retrieval, team data statistics, detailed hero information query, multi-dimensional leaderboard sorting, equipment usage rate statistics, team battle record query, and access interception verification for administrators and regular players.
4.Full implementation of File IO: persistent data archiving, statistical report export, and layered logging with timestamps.
5.Draft frameworks for code reconstruction and optimization solutions, as well as the Plan.md document.
6.Code reviews and test cases.

