# Project Development Plan (plan.md)
## 1. Project Overview
Project Name: HonorKingsIMS — Honor of Kings Information Management System
Development Environment: VS Code + OpenJDK 17 + Git & GitHub
Core Functions: Manage data of players, administrators, heroes, equipment, teams and match records. Support information query, data CRUD for admins and ranking statistics.

## 2. Required Java Class Design
1. Person: Abstract superclass, contains basic attributes id & name; inherited by Player and Admin.
2. Player: Subclass for common users, only allowed to check personal information.
3. Admin: Subclass for manager, has full access to create, delete, update and search all data.
4. Hero: Entity class storing hero information.
5. Equipment: Entity class for game equipment.
6. Team: Entity class which aggregates multiple Player objects.
7. MatchRecord: Entity class to save historical match data.

## 3. Development Schedule
1. Phase1: Build project folder structure & complete preliminary documents
2. Phase2: Code all model entity classes with encapsulation and inheritance
3. Phase3: Implement business logic: login, data search, CRUD and ranking function
4. Phase4: Develop main console menu and exception handling
5. Phase5: Complete test cases and fix existing bugs
6. Phase6: Finish three AI-related documents, final check & project packaging

## 4. AI Role Division
- AI-Architect: Responsible for overall class structure and UML design
- AI-Implementation: Assist coding for single methods
- AI-Review: Code inspection and test case design

## 5. Initial Test Data Preparation
Predefined data: 3 teams, 10 players, 15 heroes, 20 equipment pieces and 10 match records.