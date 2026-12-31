# Gym Membership Management System

A desktop app for managing gym members, built with Java Swing as first-year coursework.

## Features

- Add regular and premium members
- Activate and deactivate memberships, and mark attendance
- Upgrade a regular member's plan
- Calculate discounts and record payments for premium members
- Save and load form data from a file

## Structure

| File | Purpose |
|---|---|
| `GymMember.java` | Base class with the details every member shares |
| `RegularMember.java` | Regular member: plans, upgrades and attendance |
| `PremiumMember.java` | Premium member: payments and discounts |
| `GymGUI.java` | The Swing interface |

## Run it

```
javac *.java
java GymGUI
```

**Concepts:** inheritance, encapsulation, event-driven programming, file handling
