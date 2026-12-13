# Fix-It Desk (java-repair-shop)

A console program for a small repair shop that fixes phones, laptops and tablets.
Front-desk staff take in broken items, give an estimate, assign each job to a
technician, mark it finished, and hand the item back once the customer has paid.

Team: Ilajda Xhindi (misantic) and Vojsava Miraka (sav-umt)

## How to run

Needs Java 17 or newer. From the top folder of the repository:

```
javac -d out src/*.java
java -cp out Main
```

## Menu

| Option | What it does |
|--------|--------------|
| 1 | Take in an item: creates a job, gives an estimate and assigns a technician |
| 2 | Assign or reassign a job to a technician (a technician refuses a sixth open job) |
| 3 | Mark a job as finished |
| 4 | Collect and pay (only possible when the job is finished) |
| 5 | List jobs that are late |
| 6 | Show income by item type |
| 7 | Show all jobs, with the total estimate of items still in the shop |
| 8 | Move time forward by a number of days, so late jobs can be shown |
| 0 | Quit |

Options 7 and 8 were added to the plan in PROJECT_CARD.md, so jobs can be listed and
lateness can be shown without real dates (real dates come in Sprint 2).

Wrong input, such as a letter where a number belongs, shows a message instead of crashing.

## Classes

- **Item** (abstract) with **Phone**, **Laptop** and **Tablet**: each works out its own `estimate()`.
- **Urgency** (enum): NORMAL, EXPRESS, SAME_DAY, each with a price factor and days until ready.
- **Customer**: contact details and the jobs they have brought in.
- **Technician**: keeps open jobs and refuses a new one when they already have five.
- **RepairJob**: the item, customer, urgency, price, and whether it is finished and paid.
  Two jobs are equal when they have the same job number.
- **RepairShop**: owns the lists of jobs, customers and technicians, and does the work on them.
- **RepairConsole** and **Main**: the only classes that read input and print, plus the sample data.

```mermaid
classDiagram
    class Item {
        <<abstract>>
        +estimate() double
    }
    Item <|-- Phone
    Item <|-- Laptop
    Item <|-- Tablet
    class Urgency {
        <<enumeration>>
        NORMAL
        EXPRESS
        SAME_DAY
    }
    class RepairJob
    class Customer
    class Technician
    class RepairShop
    class RepairConsole
    RepairJob --> Item
    RepairJob --> Customer
    RepairJob --> Urgency
    RepairShop o-- RepairJob
    RepairShop o-- Customer
    RepairShop o-- Technician
    Technician o-- RepairJob
    Customer o-- RepairJob
    RepairConsole --> RepairShop
```

## How we used AI tools

We used Claude (Anthropic) to help plan the project and understand the Sprint 1
requirements. Claude also wrote first versions of the code. While Ilajda was
unavailable for two days, Claude wrote temporary versions of Item, Phone, Laptop,
Tablet, Urgency, Customer and Technician so that work could continue, and Claude
also wrote the first versions of RepairJob, RepairShop, RepairConsole and Main.
Vojsava ran, tested and read this code. Ilajda's own versions of her classes will
replace the temporary ones, keeping the same method names.
