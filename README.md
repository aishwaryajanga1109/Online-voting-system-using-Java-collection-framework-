import java.util.*;

public class OnlineVotingSystem {

    static Scanner sc = new Scanner(System.in);

    // Stores voters who have already voted
    static HashSet<Integer> votedVoters = new HashSet<>();

    // Stores candidates and their votes
    static HashMap<Integer, Integer> votes = new HashMap<>();

    // Stores candidate names
    static ArrayList<String> candidates = new ArrayList<>();

    public static void main(String[] args) {

        candidates.add("Candidate A");
        candidates.add("Candidate B");
        candidates.add("Candidate C");

        for (int i = 0; i < candidates.size(); i++) {
            votes.put(i + 1, 0);
        }

        while (true) {
            System.out.println("\n===== ONLINE VOTING SYSTEM =====");
            System.out.println("1. Cast Vote");
            System.out.println("2. View Results");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    castVote();
                    break;

                case 2:
                    viewResults();
                    break;

                case 3:
                    System.out.println("Thank you for using Online Voting System.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void castVote() {

        System.out.print("Enter Voter ID: ");
        int voterId = sc.nextInt();

        // Prevent duplicate voting
        if (votedVoters.contains(voterId)) {
            System.out.println("You have already voted!");
            return;
        }

        System.out.println("\nCandidates:");
        for (int i = 0; i < candidates.size(); i++) {
            System.out.println((i + 1) + ". " + candidates.get(i));
        }

        System.out.print("Enter candidate number: ");
        int candidate = sc.nextInt();

        if (candidate < 1 || candidate > candidates.size()) {
            System.out.println("Invalid candidate!");
            return;
        }

        // Increase vote count
        votes.put(candidate, votes.get(candidate) + 1);

        // Add voter to voted list
        votedVoters.add(voterId);

        System.out.println("Vote cast successfully!");
    }

    static void viewResults() {

        System.out.println("\n===== VOTING RESULTS =====");

        int winner = 1;

        for (int i = 1; i <= candidates.size(); i++) {
            System.out.println(
                candidates.get(i - 1) + " : " + votes.get(i) + " votes"
            );

            if (votes.get(i) > votes.get(winner)) {
                winner = i;
            }
        }

        System.out.println("\nWinner: " + candidates.get(winner - 1));
        System.out.println("Total Voters: " + votedVoters.size());
    }
}
