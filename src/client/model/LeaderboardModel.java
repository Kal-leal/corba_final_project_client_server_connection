package client.model;

import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.PlayerEntry;

public class LeaderboardModel {
    private final WhatsTheWordInterface stub;

    public LeaderboardModel(WhatsTheWordInterface stub) {
        this.stub = stub;
    }

    public PlayerEntry[] fetchTopPlayers() {
        try {
            return stub.getTopPlayers();
        } catch (Exception e) {
            e.printStackTrace();
            return new PlayerEntry[0];
        }
    }

    // Method to handle logout
    public void logout(String username) {
        try {
            stub.logout(username);
            System.out.println("Logged out: " + username);
        } catch (Exception ex) {
            System.err.println("Error during logout: " + ex.getMessage());
        }
    }

    public WhatsTheWordInterface getStub() {
        return stub;
    }
}
