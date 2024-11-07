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

[Links to your merge requests](/put/links/here)

> i. Identify one place where the State Pattern is present in the codebase. Do you think this is an appropriate use of the State Pattern?

[Answer]

> ii. (Option 1) If you answered that it was an appropriate use of the State Pattern, justify how the implementation relates to the key characteristics of the State Pattern.

> (Option 2) If you answered that it was not an appropriate use of the State Pattern, refactor the code to improve the implementation. You may choose to improve the usage of the pattern, switch to a different design pattern, or remove the pattern entirely.

[Answer or brief explanation of your code]

### (c) Inheritance Design

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/7

> i. List one design principle that is violated by collectable objects based on the description above. Briefly justify your answer.

The Liskov Substitution Principle (LSP) in OOP states that objects of a superclass should be able to be replaced with objects of a subclass without affecting the correctness of the program.
Items like Wood and Treasure violate LSP as they inherited durability and ability buff methods from InventoryItem when they were not used and methods like applyBuff() and getDurability() don’t make sense for the intended purpose.

> ii. Refactor the inheritance structure of the code, and in the process remove the design principle violation you identified.

To fix this, the logic from InventoryItem is moved into a new BattleItems interface. All items used in battle such as Sword, Bow, Shield and Potion implement this interface to inherit the durability and ability buff methods.

### (d) More Code Smells

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/3

> i. What code smell is present in the above snippet?

Message Chains occur when  there is a series of calls resembling $a->b()->c()->d(). In this case, the nested loops shows the message chain of bomb.getPosition().getRadius(), indicating that the design is highly dependent on navigation along the class structure.

> ii. Refactor the code to resolve the smell and underlying problem causing it.

The responsibility of bomb activation and destruction is moved into the Bomb class.


### (e) Open-Closed Goals

https://nw-syd-gitlab.cseunsw.tech/COMP2511/24T3/teams/W15A_IBIS/assignment-ii/-/merge_requests/8#192ede8fa70600d7746928a9264f9f8fef1398eb

> i. Do you think the design is of good quality here? Do you think it complies with the open-closed principle? Do you think the design should be changed?

The quality is poor due to the code smell from a large number of switch statements on the type field to determine which goal logic to use. This violates the Open-Closed Principle (OCP) because adding new goal types (e.g., "killEnemies" or "collectArtifacts") requires finding all switch code and then modifying them, which is against the OOP principle that software should be open for extension but closed for modification. Instead, the long class of Goal should be extracted into separate logic classes with the factory method.

> ii. If you think the design is sufficient as it is, justify your decision. If you think the answer is no, pick a suitable Design Pattern that would improve the quality of the code and refactor the code accordingly.
“As a rule of thumb, when you see switch you should think of polymorphism to refactor it.”
Factory Pattern is used to refactor GoalFactory and Goal in /goals. /goals/concreteGoals is also added. Concrete classes for the different types of Goals to be created in are built, extending off of Goal.java. The factory pattern in GoalFactory.java is also refactored to create the new goals and return them.


### (f) Open Refactoring

[Merge Request 1](/put/links/here)

[Briefly explain what you did]

[Merge Request 2](/put/links/here)

[Briefly explain what you did]

[Merge Request 3](/put/links/here)

[Briefly explain what you did]

[Merge Request 4](/put/links/here)

[Briefly explain what you did]

[Merge Request 5](/put/links/here)

[Briefly explain what you did]

[Merge Request 6](/put/links/here)

[Briefly explain what you did]

[Merge Request 7](/put/links/here)

[Briefly explain what you did]


## Task (2) Evolution of Requirements 👽

### (a) Microevolution - Enemy Goal

[Links to your merge requests](/put/links/here)

**Assumptions**

[Any assumptions made]

**Design**

[Design]

**Changes after review**

[Design review/Changes made]

**Test list**

[Test List]

**Other notes**

[Any other notes]

### Choice 1 (Insert choice)

[Links to your merge requests](/put/links/here)

**Assumptions**

[Any assumptions made]

**Design**

[Design]

**Changes after review**

[Design review/Changes made]

**Test list**

[Test List]

**Other notes**

[Any other notes]

### Choice 2 (Insert choice)

[Links to your merge requests](/put/links/here)

**Assumptions**

[Any assumptions made]

**Design**

[Design]

**Changes after review**

[Design review/Changes made]

**Test list**

[Test List]

**Other notes**

[Any other notes]

### Choice 3 (Insert choice) (If you have a 3rd member)

[Links to your merge requests](/put/links/here)

**Assumptions**

[Any assumptions made]

**Design**

[Design]

**Changes after review**

[Design review/Changes made]

**Test list**

[Test List]

**Other notes**

[Any other notes]

## Task 3) Investigation Task ⁉️

[Merge Request 1](/put/links/here)

[Briefly explain what you did]

[Merge Request 2](/put/links/here)

[Briefly explain what you did]

Add all other changes you made in the same format here:
