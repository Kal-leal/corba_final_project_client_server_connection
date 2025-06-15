package client.model;

import WhatsTheWord.WhatsTheWordInterface;
import WhatsTheWord.GameData;

public class GameModel {
    private final WhatsTheWordInterface stub;

    public GameModel(WhatsTheWordInterface stub) {
        this.stub = stub;
    }

    public GameData fetchGameData(String username) {
        try {
            return stub.fetchGameData(username);
        } catch (Exception e) {
            e.printStackTrace();
            return new GameData();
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

    public void submitGuess(String username, String guess) {
        stub.submitGuess(username, guess);
    }

    public void leaveGame(String username) {
        try {
            stub.removePlayer(username);
            System.out.println("Logged out: " + username);
        } catch (Exception ex) {
            System.err.println("Error during logout: " + ex.getMessage());
        }
    }
}
