/*section 1*/
import java.util.ArrayList;
import java.util.Scanner;

// Custom exceptions
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}

class InvalidContractException extends Exception {
    public InvalidContractException(String message) {
        super(message);
    }
}

class InvalidStatsException extends Exception {
    public InvalidStatsException(String message) {
        super(message);
    }
}

class InvalidJerseyException extends Exception {
    public InvalidJerseyException(String message) {
        super(message);
    }
}

interface Displayable {
    void display();
}

interface Evaluatable {
    double performanceRating();
    String performanceGrade();
}

abstract class Person implements Displayable {

    private String name;
    private int age;
    protected String nationality;
    public String role;

    private static int totalPersons = 0;

    public Person() {
        this.name = "Unknown";
        this.age = 0;
        this.nationality = "Unknown";
        this.role = "Unassigned";
        totalPersons++;
    }

    public Person(String name, int age, String nationality, String role) {
        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.role = role;
        totalPersons++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public void setName(String name) {
        try {
            if (name == null || name.trim().isEmpty())
                throw new InvalidNameException("Name cannot be null or empty.");
            this.name = name.trim();
        } catch (InvalidNameException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    public void setAge(int age) {
        try {
            if (age <= 0 || age >= 80)
                throw new InvalidAgeException("Age must be between 1 and 79. Received: " + age);
            this.age = age;
        } catch (InvalidAgeException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    public static int getTotalPersons() {
        return totalPersons;
    }

    public abstract String getSummary();

    public void printHeader() {
        System.out.println("  Name        : " + name);
        System.out.println("  Age         : " + age);
        System.out.println("  Nationality : " + nationality);
        System.out.println("  Role        : " + role);
    }

    @Override
    public String toString() {
        return String.format("%-20s | Age: %2d | %-12s | %-15s",
                name, age, nationality, role);
    }
}

/*section 2*/
class PlayerStats {
    private int matches;
    private int runs;
    private int ballsFaced;
    private int fifties;
    private int hundreds;
    private int wickets;
    private int oversBowled;
    private int runsConceded;
    private int catches;

    public PlayerStats() {
        this.matches = this.runs = this.ballsFaced = 0;
        this.fifties = this.hundreds = 0;
        this.wickets = this.oversBowled = this.runsConceded = 0;
        this.catches = 0;
    }

    public PlayerStats(int matches, int runs, int bf,
            int fifties, int hundreds,
            int wickets, int overs, int rc, int catches) {
        try {
            if (matches < 0 || runs < 0 || bf < 0 || fifties < 0
                    || hundreds < 0 || wickets < 0 || overs < 0
                    || rc < 0 || catches < 0)
                throw new InvalidStatsException("All stat values must be non-negative.");
            this.matches = matches;
            this.runs = runs;
            this.ballsFaced = bf;
            this.fifties = fifties;
            this.hundreds = hundreds;
            this.wickets = wickets;
            this.oversBowled = overs;
            this.runsConceded = rc;
            this.catches = catches;
        } catch (InvalidStatsException e) {
            System.out.println("  [!] PlayerStats init error: " + e.getMessage());
        }
    }

    public int getMatches() {
        return matches;
    }

    public int getRuns() {
        return runs;
    }

    public int getBallsFaced() {
        return ballsFaced;
    }

    public int getFifties() {
        return fifties;
    }

    public int getHundreds() {
        return hundreds;
    }

    public int getWickets() {
        return wickets;
    }

    public int getOversBowled() {
        return oversBowled;
    }

    public int getRunsConceded() {
        return runsConceded;
    }

    public int getCatches() {
        return catches;
    }

    public double getBattingAverage() {
        return (matches > 0) ? (double) runs / matches : 0.0;
    }

    public double getStrikeRate() {
        return (ballsFaced > 0) ? ((double) runs / ballsFaced) * 100 : 0.0;
    }

    public double getBowlingEconomy() {
        return (oversBowled > 0) ? (double) runsConceded / oversBowled : 0.0;
    }

    public void addMatchData(int r, int bf, boolean fifty,
            boolean hundred, int wkts,
            int overs, int rc, int ctch) {
        try {
            if (r < 0 || bf < 0 || wkts < 0 || overs < 0 || rc < 0 || ctch < 0)
                throw new InvalidStatsException("Match data values must be non-negative.");
            matches++;
            runs += r;
            ballsFaced += bf;
            if (fifty)
                fifties++;
            if (hundred)
                hundreds++;
            wickets += wkts;
            oversBowled += overs;
            runsConceded += rc;
            catches += ctch;
        } catch (InvalidStatsException e) {
            System.out.println("  [!] addMatchData error: " + e.getMessage());
        }
    }
}

/*section 3*/
class Player extends Person implements Evaluatable {

    private Integer jerseyNumber;
    private Double contractValue;
    private String specialization;
    private PlayerStats stats;
    private boolean isCaptain;
    private boolean isViceCaptain;

    private static int totalPlayers = 0;

    public Player() {
        super();
        this.jerseyNumber = 0;
        this.contractValue = 0.0;
        this.specialization = "Batsman";
        this.stats = new PlayerStats();
        this.isCaptain = false;
        this.isViceCaptain = false;
        totalPlayers++;
    }

    public Player(String name, int age, String nationality,
            int jersey, String spec, double contract) {
        super(name, age, nationality, "Player");
        try {
            if (jersey <= 0 || jersey > 999)
                throw new InvalidJerseyException("Jersey number must be between 1 and 999. Received: " + jersey);
            if (contract < 0)
                throw new InvalidContractException("Contract value cannot be negative. Received: " + contract);
            if (spec == null || spec.trim().isEmpty())
                throw new IllegalArgumentException("Specialization cannot be null or empty.");
            this.jerseyNumber = jersey;
            this.contractValue = contract;
            this.specialization = spec.trim();
        } catch (InvalidJerseyException | InvalidContractException | IllegalArgumentException e) {
            System.out.println("  [!] Player creation error: " + e.getMessage());
            this.jerseyNumber = 0;
            this.contractValue = 0.0;
            this.specialization = "Unknown";
        }
        this.stats = new PlayerStats();
        this.isCaptain = false;
        this.isViceCaptain = false;
        totalPlayers++;
    }

    public Player(Player other) {
        super(other.getName(), other.getAge(),
                other.getNationality(), "Player");
        try {
            if (other == null)
                throw new NullPointerException("Cannot copy from a null Player object.");
            this.jerseyNumber = other.jerseyNumber;
            this.contractValue = other.contractValue;
            this.specialization = other.specialization;
            this.stats = other.stats;
        } catch (NullPointerException e) {
            System.out.println("  [!] Copy constructor error: " + e.getMessage());
            this.jerseyNumber = 0;
            this.contractValue = 0.0;
            this.specialization = "Unknown";
            this.stats = new PlayerStats();
        }
        this.isCaptain = false;
        this.isViceCaptain = false;
        totalPlayers++;
    }

    public static int getTotalPlayers() {
        return totalPlayers;
    }

    public Integer getJerseyNumber() {
        return jerseyNumber;
    }

    public Double getContractValue() {
        return contractValue;
    }

    public String getSpecialization() {
        return specialization;
    }

    public PlayerStats getStats() {
        return stats;
    }

    public boolean isCaptain() {
        return isCaptain;
    }

    public boolean isViceCaptain() {
        return isViceCaptain;
    }

    public void setCaptain(boolean c) {
        isCaptain = c;
    }

    public void setViceCaptain(boolean vc) {
        isViceCaptain = vc;
    }

    public void setSpecialization(String s) {
        try {
            if (s == null || s.trim().isEmpty())
                throw new IllegalArgumentException("Specialization cannot be null or empty.");
            specialization = s.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] setSpecialization error: " + e.getMessage());
        }
    }

    public void addMatchData(int runs, int ballsFaced) {
        try {
            if (runs < 0 || ballsFaced < 0)
                throw new InvalidStatsException("Runs and balls faced cannot be negative.");
            stats.addMatchData(runs, ballsFaced, runs >= 50,
                    runs >= 100, 0, 0, 0, 0);
        } catch (InvalidStatsException e) {
            System.out.println("  [!] addMatchData error: " + e.getMessage());
        }
    }

    public void addMatchData(int runs, int ballsFaced,
            int wickets, int overs, int rc) {
        try {
            if (runs < 0 || ballsFaced < 0 || wickets < 0 || overs < 0 || rc < 0)
                throw new InvalidStatsException("All match data values must be non-negative.");
            stats.addMatchData(runs, ballsFaced, runs >= 50,
                    runs >= 100, wickets, overs, rc, 0);
        } catch (InvalidStatsException e) {
            System.out.println("  [!] addMatchData error: " + e.getMessage());
        }
    }

    public void addMatchData(int runs, int ballsFaced,
            int wickets, int overs, int rc, int catches) {
        try {
            if (runs < 0 || ballsFaced < 0 || wickets < 0 || overs < 0 || rc < 0 || catches < 0)
                throw new InvalidStatsException("All match data values must be non-negative.");
            stats.addMatchData(runs, ballsFaced, runs >= 50,
                    runs >= 100, wickets, overs, rc, catches);
        } catch (InvalidStatsException e) {
            System.out.println("  [!] addMatchData error: " + e.getMessage());
        }
    }

    @Override
    public String getSummary() {
        return String.format("%s (#%d) | %s | Avg: %.1f | SR: %.1f",
                getName(), jerseyNumber, specialization,
                stats.getBattingAverage(), stats.getStrikeRate());
    }

    @Override
    public double performanceRating() {
        double rating = 0.0;
        rating += stats.getBattingAverage() * 0.4;
        rating += stats.getStrikeRate() * 0.1;
        rating += stats.getHundreds() * 5.0;
        rating += stats.getFifties() * 2.0;
        if (stats.getOversBowled() > 0)
            rating += (10 - stats.getBowlingEconomy()) * 2.0;
        rating += stats.getWickets() * 3.0;
        rating += stats.getCatches() * 1.5;
        return Math.min(rating, 100.0);
    }

    @Override
    public String performanceGrade() {
        double r = performanceRating();
        if (r >= 80)
            return "S (Elite)";
        else if (r >= 60)
            return "A (Excellent)";
        else if (r >= 40)
            return "B (Good)";
        else if (r >= 20)
            return "C (Average)";
        else
            return "D (Below Average)";
    }

    @Override
    public void display() {
        try {
            System.out.println("  " + "─".repeat(56));
            System.out.printf("  %-14s : %s\n", "Name", getName());
            System.out.printf("  %-14s : %d\n", "Age", getAge());
            System.out.printf("  %-14s : %s\n", "Country", getNationality());
            System.out.printf("  %-14s : #%d\n", "Jersey", jerseyNumber);
            System.out.printf("  %-14s : %s\n", "Role", specialization);
            System.out.printf("  %-14s : %s\n", "Captain", isCaptain ? "YES" : isViceCaptain ? "VC" : "No");
            System.out.printf("  %-14s : %.1f Lakhs\n", "Contract", contractValue);
            System.out.println("  --- Statistics ---");
            System.out.printf("  %-14s : %d\n", "Matches", stats.getMatches());
            System.out.printf("  %-14s : %d\n", "Runs", stats.getRuns());
            System.out.printf("  %-14s : %.2f\n", "Bat Avg", stats.getBattingAverage());
            System.out.printf("  %-14s : %.2f\n", "Strike Rate", stats.getStrikeRate());
            System.out.printf("  %-14s : %d / %d\n", "50s / 100s", stats.getFifties(), stats.getHundreds());
            System.out.printf("  %-14s : %d\n", "Wickets", stats.getWickets());
            System.out.printf("  %-14s : %.2f\n", "Economy", stats.getBowlingEconomy());
            System.out.printf("  %-14s : %d\n", "Catches", stats.getCatches());
            System.out.printf("  %-14s : %.1f  [%s]\n",
                    "Perf. Rating", performanceRating(), performanceGrade());
            System.out.println("  " + "─".repeat(56));
        } catch (Exception e) {
            System.out.println("  [!] Error displaying player info: " + e.getMessage());
        }
    }
}

/*section 4*/
class Coach extends Person implements Evaluatable {

    private String expertise;
    private int yearsExperience;
    private double salary;
    private int trophiesWon;

    public Coach() {
        super();
        this.expertise = "Head Coach";
        this.yearsExperience = 0;
        this.salary = 0.0;
        this.trophiesWon = 0;
    }

    public Coach(String name, int age, String nationality,
            String expertise, int experience, double salary) {
        super(name, age, nationality, "Coach");
        try {
            if (expertise == null || expertise.trim().isEmpty())
                throw new IllegalArgumentException("Expertise cannot be null or empty.");
            if (experience < 0)
                throw new IllegalArgumentException("Years of experience cannot be negative. Received: " + experience);
            if (salary < 0)
                throw new InvalidContractException("Salary cannot be negative. Received: " + salary);
            this.expertise = expertise.trim();
            this.yearsExperience = experience;
            this.salary = salary;
        } catch (IllegalArgumentException | InvalidContractException e) {
            System.out.println("  [!] Coach creation error: " + e.getMessage());
            this.expertise = "Unknown";
            this.yearsExperience = 0;
            this.salary = 0.0;
        }
        this.trophiesWon = 0;
    }

    public void addTrophy() {
        trophiesWon++;
    }

    public String getExpertise() {
        return expertise;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public double getSalary() {
        return salary;
    }

    public int getTrophiesWon() {
        return trophiesWon;
    }

    @Override
    public String getSummary() {
        return String.format("%s | %s Coach | %d yrs exp | %d trophies",
                getName(), expertise, yearsExperience, trophiesWon);
    }

    @Override
    public double performanceRating() {
        return Math.min((yearsExperience * 3.0) + (trophiesWon * 10.0), 100.0);
    }

    @Override
    public String performanceGrade() {
        double r = performanceRating();
        if (r >= 80)
            return "Legendary";
        else if (r >= 60)
            return "Elite";
        else if (r >= 40)
            return "Experienced";
        else
            return "Developing";
    }

    @Override
    public void display() {
        try {
            System.out.println("  " + "─".repeat(56));
            printHeader();
            System.out.printf("  %-14s : %s\n", "Expertise", expertise);
            System.out.printf("  %-14s : %d years\n", "Experience", yearsExperience);
            System.out.printf("  %-14s : %.1f Lakhs/yr\n", "Salary", salary);
            System.out.printf("  %-14s : %d\n", "Trophies", trophiesWon);
            System.out.printf("  %-14s : %.1f  [%s]\n",
                    "Coach Rating", performanceRating(), performanceGrade());
            System.out.println("  " + "─".repeat(56));
        } catch (Exception e) {
            System.out.println("  [!] Error displaying coach info: " + e.getMessage());
        }
    }
}

class SupportStaff extends Person {
    private String department;
    private double salary;

    public SupportStaff(String name, int age, String nationality,
            String dept, double salary) {
        super(name, age, nationality, "Support");
        try {
            if (dept == null || dept.trim().isEmpty())
                throw new IllegalArgumentException("Department cannot be null or empty.");
            if (salary < 0)
                throw new InvalidContractException("Salary cannot be negative. Received: " + salary);
            this.department = dept.trim();
            this.salary = salary;
        } catch (IllegalArgumentException | InvalidContractException e) {
            System.out.println("  [!] SupportStaff creation error: " + e.getMessage());
            this.department = "Unknown";
            this.salary = 0.0;
        }
    }

    @Override
    public String getSummary() {
        return String.format("%s | %s | %.1f Lakhs/yr",
                getName(), department, salary);
    }

    @Override
    public void display() {
        try {
            System.out.println("  " + "─".repeat(56));
            printHeader();
            System.out.printf("  %-14s : %s\n", "Department", department);
            System.out.printf("  %-14s : %.1f Lakhs/yr\n", "Salary", salary);
            System.out.println("  " + "─".repeat(56));
        } catch (Exception e) {
            System.out.println("  [!] Error displaying support staff info: " + e.getMessage());
        }
    }

    public String getDepartment() {
        return department;
    }
}

class Franchise {
    private String name;
    private String city;
    private String owner;
    private int foundedYear;

    private static int totalFranchises = 0;

    public Franchise(String name, String city, String owner, int year) {
        try {
            if (name == null || name.trim().isEmpty())
                throw new IllegalArgumentException("Franchise name cannot be null or empty.");
            if (city == null || city.trim().isEmpty())
                throw new IllegalArgumentException("City cannot be null or empty.");
            if (owner == null || owner.trim().isEmpty())
                throw new IllegalArgumentException("Owner name cannot be null or empty.");
            if (year < 1800 || year > 2100)
                throw new IllegalArgumentException("Founded year seems invalid: " + year);
            this.name = name.trim();
            this.city = city.trim();
            this.owner = owner.trim();
            this.foundedYear = year;
            totalFranchises++;
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] Franchise creation error: " + e.getMessage());
            this.name = "Unknown";
            this.city = "Unknown";
            this.owner = "Unknown";
            this.foundedYear = 0;
        }
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getOwner() {
        return owner;
    }

    public int getYear() {
        return foundedYear;
    }

    public static int getTotalFranchises() {
        return totalFranchises;
    }

    public void display() {
        try {
            System.out.printf("  Franchise  : %s (%s)\n", name, city);
            System.out.printf("  Owner      : %s\n", owner);
            System.out.printf("  Founded    : %d\n", foundedYear);
        } catch (Exception e) {
            System.out.println("  [!] Error displaying franchise info: " + e.getMessage());
        }
    }
}

abstract class Match {
    protected String matchId;
    protected String venue;
    protected String date;
    protected String team1;
    protected String team2;
    protected String result;

    public Match(String id, String venue, String date,
            String t1, String t2) {
        try {
            if (id == null || id.trim().isEmpty())
                throw new IllegalArgumentException("Match ID cannot be null or empty.");
            if (venue == null || venue.trim().isEmpty())
                throw new IllegalArgumentException("Venue cannot be null or empty.");
            if (t1 == null || t1.trim().isEmpty() || t2 == null || t2.trim().isEmpty())
                throw new IllegalArgumentException("Team names cannot be null or empty.");
            this.matchId = id.trim();
            this.venue = venue.trim();
            this.date = (date != null) ? date.trim() : "Unknown";
            this.team1 = t1.trim();
            this.team2 = t2.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] Match creation error: " + e.getMessage());
            this.matchId = "UNKNOWN";
            this.venue = "Unknown";
            this.date = "Unknown";
            this.team1 = "Team1";
            this.team2 = "Team2";
        }
        this.result = "Yet to be played";
    }

    public void setResult(String result) {
        try {
            if (result == null || result.trim().isEmpty())
                throw new IllegalArgumentException("Result cannot be null or empty.");
            this.result = result.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] setResult error: " + e.getMessage());
        }
    }

    public String getMatchId() {
        return matchId;
    }

    public String getResult() {
        return result;
    }

    public abstract String getFormat();

    public void displayBasic() {
        try {
            System.out.printf("  [%s] %s vs %s | %s | %s\n",
                    matchId, team1, team2, getFormat(), date);
            System.out.printf("  Venue  : %s\n", venue);
            System.out.printf("  Result : %s\n", result);
        } catch (Exception e) {
            System.out.println("  [!] Error displaying match info: " + e.getMessage());
        }
    }
}

class T20Match extends Match {
    private int totalOvers;
    private String manOfMatch;

    public T20Match(String id, String venue, String date,
            String t1, String t2) {
        super(id, venue, date, t1, t2);
        this.totalOvers = 20;
        this.manOfMatch = "TBD";
    }

    public void setManOfMatch(String player) {
        try {
            if (player == null || player.trim().isEmpty())
                throw new IllegalArgumentException("Man of Match name cannot be null or empty.");
            manOfMatch = player.trim();
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] setManOfMatch error: " + e.getMessage());
        }
    }

    @Override
    public String getFormat() {
        return "T20";
    }

    public void display() {
        try {
            displayBasic();
            System.out.printf("  Overs      : %d\n", totalOvers);
            System.out.printf("  Man of Match: %s\n", manOfMatch);
        } catch (Exception e) {
            System.out.println("  [!] Error displaying T20 match info: " + e.getMessage());
        }
    }
}

public class CricketTeamManagementSystem {
    public static void main(String[] args) {
        try {

            /* ================= PLAYERS ================= */
            ArrayList<Player> players = new ArrayList<>();

            // Existing player
            Player p1 = new Player("Virat Kohli", 37, "India", 18, "Batsman", 300.0);
            p1.addMatchData(85, 25);
            players.add(p1);


            players.add(new Player("Rohit Sharma", 36, "India", 45, "Batsman", 280.0));
            players.add(new Player("KL Rahul", 32, "India", 1, "Batsman", 200.0));
            players.add(new Player("Jasprit Bumrah", 31, "India", 93, "Bowler", 250.0));
            players.add(new Player("Hardik Pandya", 31, "India", 33, "All-Rounder", 270.0));
            players.add(new Player("MS Dhoni", 43, "India", 7, "Wicketkeeper", 300.0));
            players.add(new Player("Ben Stokes", 34, "England", 55, "All-Rounder", 290.0));
            players.add(new Player("Joe Root", 34, "England", 66, "Batsman", 260.0));
            players.add(new Player("Kane Williamson", 35, "New Zealand", 22, "Batsman", 240.0));
            players.add(new Player("David Warner", 38, "Australia", 31, "Batsman", 220.0));
            players.add(new Player("Rashid Khan", 27, "Afghanistan", 19, "Bowler", 210.0));


            players.get(1).addMatchData(75, 50);
            players.get(2).addMatchData(60, 45);
            players.get(3).addMatchData(10, 8, 3, 4, 25);
            players.get(4).addMatchData(45, 30, 2, 3, 20);
            players.get(5).addMatchData(30, 20);
            players.get(6).addMatchData(55, 35, 1, 2, 18);
            players.get(7).addMatchData(80, 60);
            players.get(8).addMatchData(65, 48);
            players.get(9).addMatchData(70, 40);
            players.get(10).addMatchData(25, 15, 4, 4, 22);

            // 🔹 Display Players
            System.out.println("\n========== PLAYERS ==========");
            for (Player p : players) {
                p.display();
            }



            Coach c1 = new Coach("Rahul Dravid", 50, "India", "Head Coach", 20, 200.0);
            Coach c2 = new Coach("Ricky Ponting", 50, "Australia", "Head Coach", 25, 300.0);
            Coach c3 = new Coach("Brendon McCullum", 43, "New Zealand", "Batting Coach", 15, 180.0);

            c1.addTrophy();
            c2.addTrophy();
            c2.addTrophy();
            c3.addTrophy();

            System.out.println("\n========== COACHES ==========");
            c1.display();
            c2.display();
            c3.display();



            Franchise f1 = new Franchise("Royal Challengers", "Bangalore", "Ananya Birla", 2008);
            Franchise f2 = new Franchise("Mumbai Indians", "Mumbai", "Reliance", 2008);
            Franchise f3 = new Franchise("Chennai Super Kings", "Chennai", "India Cements", 2008);
            Franchise f4 = new Franchise("Kolkata Knight Riders", "Kolkata", "Shah Rukh Khan", 2008);

            System.out.println("\n========== FRANCHISES ==========");
            f1.display();
            f2.display();
            f3.display();
            f4.display();



            T20Match m1 = new T20Match(
                    "M101",
                    "Wankhede Stadium",
                    "2026-04-12",
                    "Mumbai Indians",
                    "Chennai Super Kings");

            m1.setResult("Mumbai Indians won by 5 wickets");
            m1.setManOfMatch("Rohit Sharma");

            System.out.println("\n========== MATCH ==========");
            m1.display();



            System.out.println("\n========== SUMMARY ==========");
            System.out.println("Total Persons created: " + Person.getTotalPersons());
            System.out.println("Total Players created: " + Player.getTotalPlayers());
            System.out.println("Total Franchises created: " + Franchise.getTotalFranchises());

        } catch (Exception e) {
            System.out.println("  [!] Unexpected error in main: " + e.getMessage());
            e.printStackTrace();
        }
    }
}