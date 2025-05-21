package client.model;

import WhatsTheWord.WhatsTheWordInterface;

public class HomeModel {

    private WhatsTheWordInterface stub;

    public HomeModel(WhatsTheWordInterface stub) {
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

    public WhatsTheWordInterface getStub() {
        return stub;
    }
}
