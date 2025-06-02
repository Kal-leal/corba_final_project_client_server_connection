package client.model;

import WhatsTheWord.LobbyData;
import WhatsTheWord.WhatsTheWordInterface;

public class LobbyModel {
    private final WhatsTheWordInterface stub;
    private final String username;

    public LobbyModel(WhatsTheWordInterface stub, String username) {
        this.stub = stub;
        this.username = username;
    }

    public boolean joinLobby() {
        try {
            return stub.joinLobby(username);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void leaveLobby() {
        try {
            stub.leaveLobby(username);
        } catch (Exception e) {
            e.printStackTrace();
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

    public LobbyData getLobbyStatus() {
        return stub.checkLobbyStatus(username);
    }
}
