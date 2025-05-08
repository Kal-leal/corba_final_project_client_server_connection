package server;

import WhatsTheWord.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import java.util.logging.*;

public class WhatsTheWordImplementation extends  WhatsTheWordInterfacePOA {

    private final Set<String> activeUsers = new HashSet<>();
    private final WhatsTheWordDatabaseHelper dbHelper;
    private static final Logger logger = Logger.getLogger(WhatsTheWordImplementation.class.getName());
    private static final String wordsFilePath = "src/java/words.txt";
    private final List<String> wordList = new ArrayList<>();

    public WhatsTheWordImplementation {
        //create db helper
        dbHelper = new WhatsTheWordDatabaseHelper();
        //on initialization, set all users to offline
        dbHelper.setAllUsersOffline();
        //read one copy of the txt file
        try (BufferedReader reader = new BufferedReader(new FileReader(wordsFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                wordList.add(line.trim().toLowerCase());
            }
            logger.info("Loaded " + wordList.size() + " words into memory.");
        } catch (IOException e) {
            logger.severe("Failed to load words from file: " + e.getMessage());
        }

    }

    @Override
    public String register(String username, String password) {
        return dbHelper.registerNewUser(username, password);
    }

    @Override
    public void login(String username, String password) throws InvalidCredentials, UserActive {

    }

    @Override
    public void logout(String username) {

    }

    @Override
    public PlayerEntry[] getTopPlayers() {
        return new PlayerEntry[0];
    }

    @Override
    public boolean joinLobby(String username) {
        return false;
    }

    @Override
    public LobbyData checkLobbyStatus(String username) {
        return null;
    }

    @Override
    public void leaveLobby(String username) {

    }
}
