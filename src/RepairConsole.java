import java.util.List;
import java.util.Map;
import java.util.Scanner;

// The only class that reads input and prints. All the rules live in the model classes.
public class RepairConsole {
    private final RepairShop shop;
    private final Scanner scanner = new Scanner(System.in);

    public RepairConsole(RepairShop shop) {
        this.shop = shop;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = ask("Choose an option: ");
            switch (choice) {
                case "1": takeInItem(); break;
                case "2": assignJob(); break;
                case "3": finishJob(); break;
                case "4": collectAndPay(); break;
                case "5": showLateJobs(); break;
                case "6": showIncome(); break;
                case "7": showAllJobs(); break;
                case "8": advanceDays(); break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Please type a number from the menu, for example 1.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Fix-It Desk ===");
        System.out.println("1. Take in an item");
        System.out.println("2. Assign or reassign a job to a technician");
        System.out.println("3. Mark a job as finished");
        System.out.println("4. Collect and pay");
        System.out.println("5. List jobs that are late");
        System.out.println("6. Show income by item type");
        System.out.println("7. Show all jobs");
        System.out.println("8. Move time forward (days)");
        System.out.println("0. Quit");
    }

    // ---------- menu actions ----------

    private void takeInItem() {
        String name = ask("Customer name: ");
        Customer customer = shop.findCustomer(name);
        try {
            if (customer == null) {
                String phone = ask("New customer. Phone number: ");
                customer = shop.addCustomer(name, phone);
            }

            System.out.println("Type: 1 = Phone, 2 = Laptop, 3 = Tablet");
            int type = askNumber("Type: ", 1, 3);
            String brand = ask("Brand: ");
            String problem = ask("Problem: ");
            Item item;
            if (type == 1) {
                if (Item.isScreenRepair(problem)) {
                    double screenInches = askDecimal("Screen size in inches: ",
                            Phone.MIN_SCREEN_INCHES, Phone.MAX_SCREEN_INCHES);
                    item = new Phone(brand, problem, screenInches);
                } else {
                    item = new Phone(brand, problem);
                }
            } else if (type == 2) {
                boolean backup = askYesNo("Back up the data first? (y/n): ");
                item = new Laptop(brand, problem, backup);
            } else {
                if (Item.isScreenRepair(problem)) {
                    double screenInches = askDecimal("Screen size in inches: ",
                            Phone.MAX_SCREEN_INCHES, Tablet.MAX_SCREEN_INCHES);
                    // A screen of exactly 8 inches counts as a phone, not a tablet
                    while (!Tablet.isValidScreenSize(screenInches)) {
                        System.out.println("A tablet screen is bigger than " + Phone.MAX_SCREEN_INCHES
                                + " inches. Up to " + Phone.MAX_SCREEN_INCHES + " inches is a phone.");
                        screenInches = askDecimal("Screen size in inches: ",
                                Phone.MAX_SCREEN_INCHES, Tablet.MAX_SCREEN_INCHES);
                    }
                    item = new Tablet(brand, problem, screenInches);
                } else {
                    item = new Tablet(brand, problem);
                }
            }

            Urgency[] levels = Urgency.values();
            for (int i = 0; i < levels.length; i++) {
                System.out.println((i + 1) + " = " + levels[i] + " (ready in "
                        + levels[i].getDays() + " days, price x" + levels[i].getPriceFactor() + ")");
            }
            Urgency urgency = levels[askNumber("Urgency: ", 1, levels.length) - 1];

            RepairJob job = shop.takeIn(customer, item, urgency);
            System.out.println("Job created: " + job);
            System.out.println("Estimate: " + money(job.getPrice())
                    + ", ready in " + urgency.getDays() + " days.");

            Technician technician = shop.assignToAvailable(job);
            if (technician == null) {
                System.out.println("Every technician is full. Assign this job later (option 2).");
            } else {
                System.out.println("Assigned to " + technician.getName() + ".");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Could not take in the item: " + e.getMessage());
        }
    }

    private void assignJob() {
        RepairJob job = askJob("Job number to assign: ");
        if (job == null) {
            return;
        }
        List<Technician> technicians = shop.getTechnicians();
        for (int i = 0; i < technicians.size(); i++) {
            Technician t = technicians.get(i);
            System.out.println((i + 1) + " = " + t.getName() + " (" + t.getOpenJobs().size()
                    + "/" + Technician.MAX_OPEN_JOBS + " open jobs)");
        }
        Technician chosen = technicians.get(askNumber("Technician: ", 1, technicians.size()) - 1);
        if (shop.assign(job, chosen)) {
            System.out.println("Job #" + job.getJobNumber() + " is now with " + chosen.getName() + ".");
        } else if (job.isFinished()) {
            System.out.println("That job is already finished.");
        } else {
            System.out.println(chosen.getName() + " already has "
                    + Technician.MAX_OPEN_JOBS + " open jobs and cannot take another.");
        }
    }

    private void finishJob() {
        RepairJob job = askJob("Job number to mark as finished: ");
        if (job == null) {
            return;
        }
        if (shop.markFinished(job.getJobNumber())) {
            System.out.println("Job #" + job.getJobNumber() + " is finished and ready for collection.");
        } else {
            System.out.println("That job is already finished.");
        }
    }

    private void collectAndPay() {
        RepairJob job = askJob("Job number to collect: ");
        if (job == null) {
            return;
        }
        if (shop.collectAndPay(job.getJobNumber())) {
            System.out.println("Paid " + money(job.getPrice()) + ". The item goes home with "
                    + job.getCustomer().getName() + ".");
        } else if (job.isPaid()) {
            System.out.println("That job has already been paid and collected.");
        } else {
            System.out.println("That job is not finished yet, so it cannot be handed back.");
        }
    }

    private void showLateJobs() {
        List<RepairJob> late = shop.lateJobs();
        if (late.isEmpty()) {
            System.out.println("No jobs are late.");
            return;
        }
        for (RepairJob job : late) {
            System.out.println(job + " | " + job.getDaysInShop() + " days in the shop, allowed "
                    + job.getUrgency().getDays());
        }
    }

    private void showIncome() {
        Map<String, Double> income = shop.incomeByItemType();
        if (income.isEmpty()) {
            System.out.println("No payments yet.");
            return;
        }
        for (Map.Entry<String, Double> entry : income.entrySet()) {
            System.out.println(entry.getKey() + ": " + money(entry.getValue()));
        }
    }

    private void showAllJobs() {
        List<RepairJob> jobs = shop.getJobs();
        if (jobs.isEmpty()) {
            System.out.println("There are no jobs yet.");
            return;
        }
        for (RepairJob job : jobs) {
            Technician technician = shop.findTechnicianOf(job);
            String who = technician == null ? "no technician" : technician.getName();
            System.out.println(job + " | " + who);
        }
        System.out.println("Total estimate of items still in the shop: "
                + money(shop.totalEstimateOfItemsInShop()));
    }

    private void advanceDays() {
        int days = askNumber("How many days forward: ", 0, 365);
        shop.advanceDays(days);
        System.out.println("Moved " + days + " days forward.");
    }

    // ---------- reading input ----------

    private String ask(String question) {
        System.out.print(question);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("No more input");
        }
        return scanner.nextLine().trim();
    }

    // Keeps asking until the answer is a whole number between min and max
    private int askNumber(String question, int min, int max) {
        while (true) {
            String answer = ask(question);
            try {
                int number = Integer.parseInt(answer);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please type a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Please type digits only.");
            }
        }
    }

    // Keeps asking until the answer is y or n (yes or no also work)
    private boolean askYesNo(String question) {
        while (true) {
            String answer = ask(question).toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }

    // Keeps asking until the answer is a number such as 6.1, between min and max
    private double askDecimal(String question, double min, double max) {
        while (true) {
            String answer = ask(question).replace(',', '.');
            try {
                double number = Double.parseDouble(answer);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please type a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Please type something like 6.1");
            }
        }
    }

    // Asks for a job number; returns null (after a message) when there is no such job
    private RepairJob askJob(String question) {
        String answer = ask(question);
        try {
            RepairJob job = shop.findJob(Integer.parseInt(answer));
            if (job == null) {
                System.out.println("There is no job with that number.");
            }
            return job;
        } catch (NumberFormatException e) {
            System.out.println("That is not a number. Please type digits only.");
            return null;
        }
    }

    private String money(double amount) {
        return String.format("%.2f", amount) + " EUR";
    }
}
