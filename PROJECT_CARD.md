# Project card

## Team

Team name: Fix-It Desk

| Name | GitHub username |
|------|-----------------|
| Ilajda Xhindi | misantic |
| Vojsava Miraka | sav-umt |

Repository: https://github.com/misantic/java-repair-shop

## The idea

A small repair shop takes in broken phones, laptops and tablets, gives each one an estimate, and hands it to a technician. Staff use the program to track every job until the customer collects and pays for it.

It is used by the shop's front-desk staff, who want to know what is in the shop, who is fixing it, what it will cost, and which jobs are running late.

## Classes

| Class | Responsibility |
|-------|----------------|
| RepairShop | Keeps the jobs, customers and technicians, and decides which technician gets a new job |
| Customer | Keeps their contact details and the jobs they have brought in |
| Technician | Keeps their open jobs and refuses a new one when they already have five |
| RepairJob | Records the item, the customer, the urgency, the price and whether it is finished and paid |
| Item | Keeps the brand and the problem, and works out its own repair estimate |

## Relationships

- **Hierarchy:** abstract `Item`, with `Phone`, `Laptop` and `Tablet`. Each works out `estimate()` its own way: a phone charges more for a screen repair on a larger model, a laptop adds a data backup fee, and a tablet adds a fixed fee for opening and resealing its glued case.
- **Owns a list:** `RepairShop` holds the list of `RepairJob`s and is the only class that adds to it or removes from it. `Technician` holds its own open jobs, at most five.
- **Enum:** `Urgency`, with `NORMAL`, `EXPRESS` and `SAME_DAY`, each carrying a price factor and the number of days until the item is ready.

## Menu

1. Take in an item (create a job and give an estimate)
2. Assign or reassign a job to a technician
3. Mark a job as finished
4. Collect and pay
5. List jobs that are late
6. Show income by item type

## Sprint 2

Jobs get real drop-off and due dates, are saved to a file, an item cannot be handed back unless it is finished and paid, and staff see the jobs on a board in a window.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Ilajda Xhindi | `Item` and its three subclasses with `estimate()`, the `Urgency` enum, `Customer`, and `Technician` with the five-job limit |
| Vojsava Miraka | `RepairShop` with the rule for assigning jobs, `RepairJob`, the console menu, and the sample data |
