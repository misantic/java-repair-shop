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

| Option | What it does                                                                                                                        |
|--------|-------------------------------------------------------------------------------------------------------------------------------------|
| 1      | Take in an item: creates a job, gives an estimate and assigns a technician (for a phone screen repair it also asks the screen size, for a laptop whether to back up the data) |
| 2      | Assign or reassign a job to a technician (a technician refuses a sixth open job)                                                    |
| 3      | Mark a job as finished                                                                                                              |
| 4      | Collect and pay (only possible when the job is finished)                                                                            |
| 5      | List jobs that are late                                                                                                             |
| 6      | Show income by item type                                                                                                            |
| 7      | Show all jobs, with the total estimate of items still in the shop                                                                   |
| 8      | Move time forward by a number of days, so late jobs can be shown                                                                    |
| 0      | Quit                                                                                                                                |

Options 7 and 8 are extras that are not in PROJECT_CARD.md. They let us list all jobs and show late jobs without real
dates (real dates come in Sprint 2).

Wrong input, such as a letter where a number belongs, shows a message instead of crashing.

## Classes

- **Item** (abstract) with **Phone**, **Laptop** and **Tablet**: each works out its own `estimate()`
  and gives its own `getTypeName()`.
    - **Phone**: a screen repair costs more on a screen of 6.5 inches or more. The screen size is
      only needed for a screen repair.
    - **Laptop**: the customer can choose a data backup for an extra fee; a screen repair costs extra.
    - **Tablet**: every repair adds a fee for opening and resealing the glued case; a battery
      problem costs extra.
- **Urgency** (enum): Normal, Express and Same day, each with a label, a price factor and days until ready.
- **Customer**: contact details and the jobs they have brought in. The phone number must be 6 to 15 digits.
- **Technician**: keeps open jobs and refuses a new one when they already have five, or already have that job.
- **RepairJob**: the item, customer, urgency, price, and whether it is finished and paid.
  Two jobs are equal when they have the same job number.
- **RepairShop**: owns the lists of jobs, customers and technicians, and does the work on them.
- **RepairConsole** and **Main**: the only classes that read input and print, plus the sample data.

```mermaid
classDiagram
    class Item {
        <<abstract>>
        -String brand
        -String problem
        +getBrand() String
        +getProblem() String
        +getTypeName() String
        +estimate() double*
    }
    class Phone {
        +estimate() double
    }
    class Laptop {
        -double BACKUP_FEE
        -boolean backup
        +hasBackup() boolean
        +estimate() double
    }
    class Tablet {
        -double CASE_FEE
        +estimate() double
    }
    class Urgency {
        <<enumeration>>
        NORMAL
        EXPRESS
        SAME_DAY
        -double priceFactor
        -int days
        +getPriceFactor() double
        +getDays() int
    }
    class Customer {
        -String name
        -String phone
        -List~RepairJob~ jobs
        +getJobs() List~RepairJob~
        +addJob(RepairJob) void
    }
    class Technician {
        +int MAX_OPEN_JOBS
        -String name
        -List~RepairJob~ openJobs
        +isFull() boolean
        +addJob(RepairJob) boolean
        +removeJob(RepairJob) boolean
    }
    class RepairJob {
        -int jobNumber
        -Item item
        -Customer customer
        -Urgency urgency
        -double price
        -int daysInShop
        -boolean finished
        -boolean paid
        +addDays(int) void
        +markFinished() void
        +markPaid() boolean
        +isLate() boolean
        +equals(Object) boolean
        +hashCode() int
    }
    class RepairShop {
        -List~RepairJob~ jobs
        -List~Customer~ customers
        -List~Technician~ technicians
        -int nextJobNumber
        +takeIn(Customer, Item, Urgency) RepairJob
        +assignToAvailable(RepairJob) Technician
        +assign(RepairJob, Technician) boolean
        +markFinished(int) boolean
        +collectAndPay(int) boolean
        +advanceDays(int) void
        +lateJobs() List~RepairJob~
        +incomeByItemType() Map~String,Double~
        +totalEstimateOfItemsInShop() double
    }
    class RepairConsole {
        -RepairShop shop
        -Scanner scanner
        +run() void
    }
    Item <|-- Phone
    Item <|-- Laptop
    Item <|-- Tablet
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

We used Claude Code (Anthropic) to help plan the project, understand the Sprint 1 requirements and split the work.
Claude also wrote first versions of the code then we updated it with all the functionalities.
