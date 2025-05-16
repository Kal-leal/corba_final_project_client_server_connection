package client.model;

import WhatsTheWord.LobbyData;
import WhatsTheWord.UserInformation;
import WhatsTheWord.WhatsTheWordInterface;

import java.util.Arrays;

public class PlayerSettingsModel {
    private final WhatsTheWordInterface stub;
    public PlayerSettingsModel(WhatsTheWordInterface stub) {
        this.stub = stub;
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

    public UserInformation[] fetchAllUsers() {
        UserInformation[] userInfo = null;
        try {
            userInfo = stub.fetchAllUsers();
        } catch (Exception ex) {
            System.err.println("Error retrieving user information: " + ex.getMessage());
        }
        return userInfo;
    }

    public boolean createUser(String username, String password, String role) {
        return stub.createUser(username, password, role);
    }

    public boolean updateUser(String oldUsername, String username, String password, String role) {
        return stub.updateUser(oldUsername, username, password, role);
    }

    public boolean deleteUser(String username) {
        return stub.deleteUser(username);
    }

    public UserInformation[] filterUsers(String query) {
        return Arrays.stream(fetchAllUsers())
                .filter(user -> user.username.toLowerCase().contains(query.toLowerCase()))
                .toArray(UserInformation[]::new);
    }

    public WhatsTheWordInterface getStub() {
        return stub;
    }
}
