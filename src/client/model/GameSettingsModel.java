package client.model;

import WhatsTheWord.WhatsTheWordInterface;

public class GameSettingsModel {
    private final WhatsTheWordInterface stub;

    public GameSettingsModel(WhatsTheWordInterface stub) {
        this.stub = stub;
    }

    public boolean updateGameSettings(int lobbyWaitDuration, int roundDuration) {
        try {
            return stub.updateGameSettings(lobbyWaitDuration, roundDuration);
        } catch (Exception e) {
            System.err.println("Error updating game settings: " + e.getMessage());
            return false;
        }
    }

    public int[] getGameDurations() {
        try {
            return stub.getGameDurations();
        } catch (Exception e) {
            System.err.println("Failed to fetch game durations: " + e.getMessage());
            return new int[]{10, 30}; // fallback defaults
        }
    }

    public WhatsTheWordInterface getStub() {
        return stub;
    }
}
