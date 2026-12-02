import java.util.*;
import java.time.LocalDateTime;

// Voter class
class Voter {
    private String id;
    private String name;

    public Voter(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

// Candidate class
class Candidate {
    private int id;
    private String name;
    private String party;
    private int votes;

    public Candidate(int id, String name, String party) {
        this.id = id;
        this.name = name;
        this.party = party;
        this.votes = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getParty() {
        return party;
    }

    public int getVotes() {
        return votes;
    }

    public void addVote() {
        votes++;
    }
}

// Vote class
class Vote {
    private String voterId;
    private int candidateId;
    private LocalDateTime time;

    public Vote(String voterId, int candidateId) {
        this.voterId = voterId;
        this.candidateId = candidateId;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Voter ID: " + voterId
                + " | Candidate ID: " + candidateId
                + " | Time: " + time;
    }
}

// Main Voting System
public class Main {

    // HashMap for voters
    static HashMap<String, Voter> voters = new HashMap<>();

    // HashMap for candidates
    static HashMap<Integer, Candidate> candidates = new HashMap<>();

    // HashSet to prevent duplicate voting
    static HashSet<String> votedIds = new HashSet<>();

    // ArrayList for vote log
    static ArrayList<Vote> voteLog = new ArrayList<>();

    // TreeMap for party totals
    static TreeMap<String, Integer> partyTotals = new TreeMap<>();

    // Register voter
    static void registerVoter(String id, String name) {

        if (voters.containsKey(id)) {
            System.out.println("Voter ID already exists!");
            return;
        }

        voters.put(id, new Voter(id, name));

        System.out.println("Voter registered successfully!");
    }

    // Add candidate
    static void addCandidate(int id, String name, String party) {

        if (candidates.containsKey(id)) {
            System.out.println("Candidate ID already exists!");
            return;
        }

        candidates.put(id, new Candidate(id, name, party));

        if (!partyTotals.containsKey(party)) {
            partyTotals.put(party, 0);
        }

        System.out.println("Candidate added successfully!");
    }

    // Display voters
    static void displayVoters() {

        System.out.println("\n--- REGISTERED VOTERS ---");

        if (voters.isEmpty()) {
            System.out.println("No voters registered.");
            return;
        }

        for (Voter voter : voters.values()) {
            System.out.println(
                    voter.getId() + " - " +
                    voter.getName()
            );
        }
    }

    // Display candidates
    static void displayCandidates() {

        System.out.println("\n--- CANDIDATES ---");

        if (candidates.isEmpty()) {
            System.out.println("No candidates available.");
            return;
        }

        for (Candidate candidate : candidates.values()) {

            System.out.println(
                    candidate.getId() + ". " +
                    candidate.getName() +
                    " (" + candidate.getParty() + ")"
            );
        }
    }

    // Cast vote
    static boolean castVote(String voterId, int candidateId) {

        // Check voter
        if (!voters.containsKey(voterId)) {

            System.out.println("Invalid voter ID!");
            return false;
        }

        // Check candidate
        if (!candidates.containsKey(candidateId)) {

            System.out.println("Invalid candidate ID!");
            return false;
        }

        // Check duplicate vote
        if (!votedIds.add(voterId)) {

            System.out.println("You have already voted!");
            return false;
        }

        // Get candidate
        Candidate candidate = candidates.get(candidateId);

        // Increase vote count
        candidate.addVote();

        // Add vote to log
        voteLog.add(
                new Vote(voterId, candidateId)
        );

        // Update party total
        String party = candidate.getParty();

        partyTotals.put(
                party,
                partyTotals.get(party) + 1
        );

        System.out.println("Vote recorded successfully!");

        return true;
    }

    // Display results
    static void displayResults() {

        System.out.println("\n========== RESULTS ==========");

        if (candidates.isEmpty()) {
            System.out.println("No candidates available.");
            return;
        }

        // Copy candidates to ArrayList
        ArrayList<Candidate> resultList =
                new ArrayList<>(candidates.values());

        // Sort candidates by votes
        resultList.sort(
                Comparator.comparingInt(
                        Candidate::getVotes
                ).reversed()
        );

        // Display ranking
        int rank = 1;

        for (Candidate candidate : resultList) {

            System.out.println(
                    rank + ". " +
                    candidate.getName() +
                    " (" + candidate.getParty() + ")" +
                    " - " +
                    candidate.getVotes() +
                    " votes"
            );

            rank++;
        }

        // Find maximum votes
        int maxVotes =
                resultList.get(0).getVotes();

        // Find winners
        ArrayList<Candidate> winners =
                new ArrayList<>();

        for (Candidate candidate : resultList) {

            if (candidate.getVotes() == maxVotes) {
                winners.add(candidate);
            }
        }

        // Winner / Tie
        if (winners.size() == 1) {

            Candidate winner = winners.get(0);

            System.out.println(
                    "\nWinner: " +
                    winner.getName() +
                    " (" +
                    winner.getParty() +
                    ")"
            );

        } else {

            System.out.println("\nResult: TIE");

            System.out.println("Candidates:");

            for (Candidate candidate : winners) {

                System.out.println(
                        candidate.getName() +
                        " (" +
                        candidate.getParty() +
                        ")"
                );
            }
        }
    }

    // Display party totals
    static void displayPartyTotals() {

        System.out.println("\n--- PARTY TOTALS ---");

        for (Map.Entry<String, Integer> entry
                : partyTotals.entrySet()) {

            System.out.println(
                    entry.getKey() +
                    " : " +
                    entry.getValue() +
                    " votes"
            );
        }
    }

    // Display vote log
    static void displayVoteLog() {

        System.out.println("\n--- VOTE LOG ---");

        if (voteLog.isEmpty()) {
            System.out.println("No votes recorded.");
            return;
        }

        for (Vote vote : voteLog) {
            System.out.println(vote);
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample voters
        registerVoter("V101", "Pavani");
        registerVoter("V102", "Anjali");
        registerVoter("V103", "Priya");

        // Sample candidates
        addCandidate(1, "Asha", "Unity");
        addCandidate(2, "Ravi", "Progress");
        addCandidate(3, "Meena", "Forward");

        int choice;

        do {

            System.out.println(
                    "\n================================"
            );
            System.out.println(
                    "       ONLINE VOTING SYSTEM"
            );
            System.out.println(
                    "================================"
            );

            System.out.println("1. Register Voter");
            System.out.println("2. Add Candidate");
            System.out.println("3. Show Voters");
            System.out.println("4. Show Candidates");
            System.out.println("5. Cast Vote");
            System.out.println("6. Show Results");
            System.out.println("7. Show Party Totals");
            System.out.println("8. Show Vote Log");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Enter Voter ID: "
                    );

                    String voterId =
                            sc.next();

                    System.out.print(
                            "Enter Voter Name: "
                    );

                    String voterName =
                            sc.next();

                    registerVoter(
                            voterId,
                            voterName
                    );

                    break;

                case 2:

                    System.out.print(
                            "Enter Candidate ID: "
                    );

                    int candidateId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Candidate Name: "
                    );

                    String candidateName =
                            sc.next();

                    System.out.print(
                            "Enter Party Name: "
                    );

                    String party =
                            sc.next();

                    addCandidate(
                            candidateId,
                            candidateName,
                            party
                    );

                    break;

                case 3:

                    displayVoters();

                    break;

                case 4:

                    displayCandidates();

                    break;

                case 5:

                    System.out.print(
                            "Enter Voter ID: "
                    );

                    String vId =
                            sc.next();

                    displayCandidates();

                    System.out.print(
                            "Enter Candidate ID: "
                    );

                    int cId =
                            sc.nextInt();

                    castVote(
                            vId,
                            cId
                    );

                    break;

                case 6:

                    displayResults();

                    break;

                case 7:

                    displayPartyTotals();

                    break;

                case 8:

                    displayVoteLog();

                    break;

                case 9:

                    System.out.println(
                            "\nThank you for using " +
                            "Online Voting System!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! " +
                            "Please try again."
                    );
            }

        } while (choice != 9);

        sc.close();
    }
}
