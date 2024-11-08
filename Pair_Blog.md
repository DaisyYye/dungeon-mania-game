# Assignment II Pair Blog

## Task 1: Code Analysis and Refactoring ⛏️

### (a) From DRY to Design Patterns

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/2

> i. Look inside src/main/java/dungeonmania/entities/enemies. Where can you notice an instance of repeated code? Note down the particular offending lines/methods/fields.

The case "invisible" in Mercenary’s move method (line 31) repeats with the case "random" in ZombieToast’s move method (line 91).
Similarly, "invincible" in Mercenary’s move method (line 112) repeats with the case "runAway" in ZombieToast’s move method (line 43).

> ii. What Design Pattern could be used to improve the quality of the code and avoid repetition? Justify your choice by relating the scenario to the key characteristics of your chosen Design Pattern.

Strategy Pattern can greatly reduce the amount of repeated code between the class Mercenary and ZombieToast. Firstly, by defining multiple algorithms in seperate classes, the movement logic can be encapsulated into separate strategy classes to reduce repetition. Secondly, the Strategy pattern enables strategies to be used interchangeably, which is a perfect fit for the changing moving states Mercenary and ZombieToast have during runtime. Finally, this behavioural design pattern increases code quality by replacing the original switch statements and follows Open/Close Principle, where the entities are now more open for extension - New movement behaviours can be added easily by creating new strategy classes without modifying the existing enemy classes.


> iii. Using your chosen Design Pattern, refactor the code to remove the repetition.

I extracted the movement's logic and put them into separated classes including random, hostile, allied etc. I then stored the movement attribute in Enemy class, and used setters to set the movement types for Mercenary and ZombieToast.

### (b) Pattern Analysis

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/27

> i. Identify one place where the State Pattern is present in the codebase. Do you think this is an appropriate use of the State Pattern?

State Pattern is used for player state, where the three child states of base, invincible and invisible implements the abstract class PlayerState. It is not an appropriate use of the State Pattern. First, there are a lot of empty methods that do nothing, especially there is an empty method in BaseState’s transition(), indicating the inheritance is not effective. Secondly, the states invincible and invisible do not transition into each other, making it unnecessary to use state pattern. Thirdly, the player class already handles the transition of “states”, making the state pattern unnecessary.


> ii. (Option 1) If you answered that it was an appropriate use of the State Pattern, justify how the implementation relates to the key characteristics of the State Pattern.

> (Option 2) If you answered that it was not an appropriate use of the State Pattern, refactor the code to improve the implementation. You may choose to improve the usage of the pattern, switch to a different design pattern, or remove the pattern entirely.

 I replaced the state pattern with two boolean flags in the Player class to enable the functionality of state transfer and behaviour while making the design simpler.

[Answer or brief explanation of your code]

### (c) Inheritance Design

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/7
https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/22

> i. List one design principle that is violated by collectable objects based on the description above. Briefly justify your answer.

The Liskov Substitution Principle (LSP) in OOP states that objects of a superclass should be able to be replaced with objects of a subclass without affecting the correctness of the program.
Items like Wood and Treasure violate LSP as they inherited durability and ability buff methods from InventoryItem when they were not used and methods like applyBuff() and getDurability() don’t make sense for the intended purpose. This problem further extended to Key, Bomb and Arrow.

> ii. Refactor the inheritance structure of the code, and in the process remove the design principle violation you identified.

We these methods were only used when the player was in battle and only a few inventory items (Sword, Bow, Shield and Potion) made use of these methods. To fix this, the logic from InventoryItem is moved into a new BattleItems interface. All items used in battle such as Sword, Bow, Shield and Potion implement this interface to inherit the durability and ability buff methods. Now, only the InventoryItems that use applyBuff() and getDurability() inherit it separately from the other InventoryItems, removing the LSP violation of the inheritance design. 

### (d) More Code Smells

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/3

> i. What code smell is present in the above snippet?

Message Chains occur when  there is a series of calls resembling $a->b()->c()->d(). In this case, the nested loops shows the message chain of bomb.getPosition().getRadius(), indicating that the design is highly dependent on navigation along the class structure.

> ii. Refactor the code to resolve the smell and underlying problem causing it.

The responsibility of bomb activation and destruction is moved into the Bomb class.


### (e) Open-Closed Goals

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/8#192ede8fa70600d7746928a9264f9f8fef1398eb

> i. Do you think the design is of good quality here? Do you think it complies with the open-closed principle? Do you think the design should be changed?

The quality is poor due to the code smell from a large number of switch statements on the type field to determine which goal logic to use. This violates the Open-Closed Principle (OCP) because adding new goal types (e.g., "killEnemies" or "collectArtifacts") requires finding all switch code and then modifying them, which is against the OOP principle that software should be open for extension but closed for modification. Instead, the long class of Goal should be extracted into separate concrete logic classes with the factory method.

> ii. If you think the design is sufficient as it is, justify your decision. If you think the answer is no, pick a suitable Design Pattern that would improve the quality of the code and refactor the code accordingly.

“As a rule of thumb, when you see switch you should think of polymorphism to refactor it.”

Factory Pattern was used to refactor GoalFactory and Goal in /goals. All the switch statements in achieved(Game game) and toString(Game game) from Goal.java were removed and placed into seperate concrete classes in /goals/concreteGoals which extended from Goal.java and implemented those now abstract methods. All of the variables and constructors were moved to their respective concrete class. 

The factory pattern in GoalFactory.java is refactored to create the new goals calling their concrete class and return them.

This design now complies with the open-closed principle. If we wanted to add a new goal e.g. enemy_goal we would create a new concrete class and then append it to the factory pattern in GoalFactory.java. We can now extend the design if desired without modifying any existing concrete classes. 


### (f) Open Refactoring
[Merge Request 1]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/6

For Bomb Class, state pattern should be used instead of manual state transition between         SPAWNED, INVENTORY, PLACED. To avoid empty methods, I slightly changed the state pattern so that each subclass does not have to override unless they have related features, similar to a template pattern. 


[Merge Request 2] https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/4
The child class of buildable seems repetitive when they both implement a usable interface, so I moved the interface to the parent abstract class buildable. This also helps future Task 2 d) as the new buildables are also usable.

[Merge Request 3]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/5

I removed the 2 depreciated translate methods and replaced them by using setPosition.

[Merge Request 4] https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/11

To fix the code smell of Long Class and Switch Statements, I extracted the logics of building inventories using Factory Pattern.

[Merge Request 5]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/9

Refactored the factory pattern in EntityFactory.java. I created new build methods for sword, bomb, invisibility potion, etc, removed that code from the constructEntity switch statement and then called the respective build methods for simplicity and to abide by the open-closed principle.

[Merge Request 6] https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/10

Refactored a law of demeter violation on entityfactory.java and added necessary method in GameMap.java.

[Merge Request 7]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/12
https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/21

Refactored unused methods in Entity.Java and split logic into new abstract class MovableEntity and new interface Destroyable. The method onMovedAway is removed from the greater Entity classes and is only defined for switch because that is the only one it is used for.

[Merge Request 8]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/25

Refactor to have switch.java implement the Subject interface and bomb.java to use the Observer interface for simplicity and to adhere to open-closed principle.

[Merge Request 9]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/23

Refactored overlappable entity to be an interface rather than an abstract class since it only has a method and not any variables.

[Merge Request 10]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/22

Bomb.java never uses applyBattleStatistics or uses durability. As it doesn't use the interface BattleItems, it is best to remove it.

[Merge Request 11]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/15

Fixed code smell by the implemented interface.


## Task (2) Evolution of Requirements 👽

### (a) Microevolution - Enemy Goal

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/18

**Assumptions**
Enemygoal has a minimum target of 0 since zombie spawners aren't counted as an enemy and the player still has to destroy them, assuming that there will be enemies present / sufficient to defeat the goal. This is because otherwise the player can never complete the game.
If there are no zombie spawners, then that part of the requirement is automatically met
Enemies defeated is during a battle between the player and the enemy and it counts melee defeats (bomb related logics are undefined)

**Design**

Added Enemy Goals to the factory pattern in GoalFactory to create the goal.
Added functions in game.java and player.java getEnemiesDefeatedCount() which called getEnemiesDefeatedCount() in player and spawnersPresent() to determine if any spawners are present and count the amount of enemies that the player has defeated and return that information from game to EnemyGoal.java.
Factory Pattern and design of composite goals OR and AND naturally extended to use new Enemy Goal concrete class. 

**Changes after review**

Removed debugging messages from goalfactory.java
Removed unnecessary comments from implementation in /dungeonmania

**Test list**
Test achieving a basic enemy goal - spiders / no spawners
Test achieving a basic enemy goal - mercenary / no spawners
Test achieving a basic enemy goal - zombietoast / zombietoast spawners
Test achieving a basic enemy goal - 3 spiders / no spawners
Test achieving a basic enemy goal - 3 mercenary / no spawners
Test achieving a basic enemy goal - 3 zombietoast / zombietoast spawners
Test achieving a basic enemy goal - 1 spider + 1 mercenary + 1 zombietoast / no spawners
Testing that the exit goal must be achieved last in EXIT and ENEMY
Testing that the exit goal must be achieved last in EXIT and ENEMY and TREASURE
Testing that the exit goal must be achieved last in EXIT and ENEMY and BOULDER
Testing a map with 4 conjunction goal
Testing a map with 4 disjunction goal

**Other notes**


### (d) Sun Stone & More Buildables
https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/14
https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/20

**Assumptions**
Wood is consumed before Arrow. 
Treasure is consumed before Key.
There is no limitation on the number of Midnight Armour and Sceptre you can build.

**Design**
For SunStone as a collectable entity, I extended it from Treasure, which inherently made SunStone a Collectable. 
For the new buildables, I extended them from the buildable interface, overwriting the abstract method use to fit the different functionality of Midnight Armour and Sceptre
For the building logics of buildables, I extended from the Factory Pattern, creating two more factories and updated the Inventory class respectively. 

**Changes after review**
Moved typecheck outside of for loop

**Test list**
Test Midnight armour cannot be built with zombies
Test Midnight armour can be built
Test Midnight armour gives buffer instanly once built
Test Sceptre can be built by wood + key + sunstone
Test Sceptre can be built by 2 arrows + key + sunstone
Test Sceptre can be built by  1 wood + treasure + sunstone"
Test Sceptre can be built by  1 wood + 2 sunstone
Test Sceptre can mind control without distance limitation
Test Sceptre's mind control duration
Test Bribed Mercenary Remains Allied After Sceptre Duration Ends
Test SunStone is collectable
Test SunStone can open a door and remain retained
Test SunStone cannot be used to bribe
Testing that SunStone counts towards the treasure goal"
Test building a shield with a SunStone
Test building a shield with Treasuer preferred before sunstone

**Other notes**


### (f) Logic Switches

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/29
https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/30
https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/32

**Assumptions**

SwitchDoor cannot be opened by SunStone as logical entities only interact with logical entities or conductors.
SwitchBomb acts the same as a normal bomb when it explodes. 

**Design**
The observer pattern is used, where the conducting entities notifies their observer of logical entities. 
The Strategy Pattern for logical rules uses the LogicalRule interface, implemented by the child of OR, AND, XOR, COAND. Similarly, the logical entity interface is implemented by Light Bulb, Switch Door and Bomb while the conducting abstract class is extended by switch and wire. 

Multiple observers were used to update the activation signal. 
    Wires observes Switch (ObserverSubject) to get its activation updates and sends it down the path of cardinally adjacent conductors. 
    LightBulb, SwitchDoor and BombLogical observe all Conductors (both Wire and Switch implement the ObserverSubject interface) and checks the if the boolean condition is met every update. 

**Changes after review**

We noticed that our LogicEntity interface was empty and that all our logical entities implemented a common isActivated() function so we extracted it into the interface. We chose to not implement that into Conductor, even though it has that common method, Conductors have seperatly defined activation behaviour that we chose to leave seperate for simplicity.  

We also noticed an error in our Conductor updates -> wire was unintentionally powering itself so we used recursion to have a switch power a wire and have the activation signal travel through the wire.

**Test list**

[Test List]
Test basic logic of AND logical lightbulb
Test basic logic of XOR logical lightbulb
Test activate logic of COAND logical lightbulb
Test logic of COAND logical lightbulb
Test logic of an AND logical bomb
Test logic of an AND logical switch door
Test basic logic of current can be conducted through wires and activated switches
Test Light bulbs can be activated but do not transmit current
Test switch doors can be activated but do not transmit current
Test multiple switches powering a component - remain activated as long as there is a current
Test spiders can just able to walk over Switch Doors like normal Doors.
Test Light bulbs cannot be collected and is created as turned off
Test switch doors cannot be opened by key
Test wires cannot be collected and can be walked on
**Other notes**


## Task (3) Investigation Task ⁉️

[Merge Request 1]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/17
Refactored the codebase to meet specification requirements: "Player cannot be allowed to pick up a second key."
Previously, the player could pick up two keys - now a check is added in the codebase to ensure a player can only have one key in the inventory. 

[Merge Request 2]https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/16
Refactored the codebase to meet specification requirement: "The spawner will be destroyed immediately and the durability of the weapon will be decreased by 1."
Previously, the spawners were not destroyed and the tests accounted for this - testing that the count is equal to 1.

[Issue 3]
The spec states DungeonResponse tick(String itemUsedId) throws IllegalArgumentException first if itemUsed is not a bomb, invincibility_potion, or an invisibility_potion, and then throws InvalidActionException If itemUsed is not in the player's inventory. However, the codebase reversed the order, checking if itemUsed is null first then checking if itemUsed is not the acceptable type. While this fails to align with the spec, checking null before type check makes more sense, hence is retained. 
