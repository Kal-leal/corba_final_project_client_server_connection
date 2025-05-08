package src.client.model;

import WhatsTheWord.WhatsTheWordInterface;

/**
 * This class is the reference for the users credentials
 */
public class RegistrationModel {
    private WhatsTheWordInterface stub;

    public RegistrationModel(WhatsTheWordInterface stub) {
        this.stub = stub;
    }

    public String register(String username, String password) {
        try{
            return stub.register(username, password);
        } catch (Exception e) {
            System.err.println("Error during registration " + e.getMessage());
            return "Connected error: " +e.getMessage();
        }
    }

    public WhatsTheWordInterface getStub(){
        return stub;
    }
}
