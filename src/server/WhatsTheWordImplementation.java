package server;

import WhatsTheWord.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import java.util.logging.*;

/**
 * This class implements the game server logic for "What's The Word"
 * It handles user authentication, matchmaking, game initialization,
 * retrieval of data, and user account management through the WhatsTheWordDatabase
 */
public class WhatsTheWordImplementation extends WhatsTheWordInterfacePOA {
    private final Set<String> activeUsers = new HashSet<>();
    private final WhatsTheWordDatabaseHelper dbHelper;
    private static final Logger logger = Logger.getLogger(WhatsTheWordImplementation.class.getName());
    private static final String wordsFilePath = "src/resources/words.txt";
    private final List<String> wordList = new ArrayList<>();

    //for lobby and game
    private int lobbyDuration = 10000; // default 10 seconds
    //first argument = player, second argument = roomID
    private final Map<String, String> hashmapOfPlayers = new HashMap<>();
    //first argument = roomID, second argument = gameinstance
    private final Map<String, GameInstance> activeGames = new HashMap<>();
    private long matchConfirmedTime = -1; // Track when match was confirmed

    static {
        LogManager.getLogManager().reset();
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);
        logger.addHandler(handler);
        logger.setLevel(Level.ALL);
    }

    public WhatsTheWordImplementation() {
        //create database helper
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
    public void login(String username, String password) throws InvalidCredentials, UserActive {
        logger.info("Attempting login for: " + username);

        //check local activeUsers varaible to see if user is already logged in
        if (activeUsers.contains(username)) {
            logger.warning("Login failed: " + username + " is already logged in.");
            throw new UserActive("User is already logged in.");
        }

          try {
            if (!dbHelper.validateUserFromDB(username, password)) {
        if (!dbHelper.validateUserFromDB(username, password)) {
                logger.warning("Login failed: Invalid credentials for user " + username);
            logger.warning("Login failed: Invalid credentials for " + username);
                throw new InvalidCredentials("Invalid username or password.");
            throw new InvalidCredentials("Invalid username or password.");
            }
        }
            dbHelper.updateUserStatus(username, "online");
        dbHelper.updateUserStatus(username, "online");
            activeUsers.add(username);
        activeUsers.add(username);
            logger.info("User " + username + " logged in successfully.");
        logger.info(username + " logged in successfully.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception during login for user " + username, e);
            throw new RuntimeException("Error during login.", e); // Rethrow as a runtime exception or handle appropriately
        }
    }

    @Override
    public void logout(String username) {
           try {
            leaveLobby(username);
            removePlayer(username);
            activeUsers.remove(username);
        activeUsers.remove(username);
            dbHelper.updateUserStatus(username, "offline");
        dbHelper.updateUserStatus(username, "offline");
            logger.info("User " + username + " logged out.");
        logger.info(username + " logged out.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception during logout for user " + username, e);
        }
    }

    @Override
    public String register(String username, String password) {
            try {
            String result = dbHelper.registerNewUser(username, password);
        return dbHelper.registerNewUser(username, password);
            logger.info("User " + username + " registered with result: " + result);
            return result;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception during registration for user " + username, e);
            return "Registration failed due to an error."; // Or a more informative error message
        }
    }

    @Override
    public String getUserRole(String username) {
           try {
            String role = dbHelper.getUserRole(username);
        return dbHelper.getUserRole(username);
            logger.info("Fetched role " + role + " for user " + username);
            return role;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while fetching role for user " + username, e);
            return null; // Or a default role, or throw an exception
        }
    }

    @Override
    public boolean createUser(String username, String password, String role) {
        try {
            boolean success = dbHelper.createUser(username, password, role);
        return dbHelper.createUser(username, password, role);
            logger.info("Created user " + username + " with role " + role + ": " + success);
            return success;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while creating user " + username, e);
            return false;
        }
    }

    @Override
    public boolean updateUser(String oldUsername, String username, String password, String role) {
          try {
            boolean success = dbHelper.updateUser(oldUsername, username, password, role);
        return dbHelper.updateUser(oldUsername, username, password, role);
            logger.info("Updated user from " + oldUsername + " to " + username + " with role " + role + ": " + success);
            return success;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while updating user from " + oldUsername + " to " + username, e);
            return false;
        }
    }

    @Override
    public boolean deleteUser(String username) {
        return dbHelper.deleteUser(username);
    }

    @Override
    public UserInformation[] fetchAllUsers() {
        return dbHelper.fetchAllUsers();
    }

    @Override
    public boolean updateGameSettings(int lobbyWaitDuration, int roundDuration) {
        lobbyDuration = lobbyWaitDuration * 1000; // Convert from seconds to miliseconds
        GameInstance.setRoundDuration(roundDuration);
        return true;
    }

    @Override
    public int[] getGameDurations() {
        int[] gameDurations = new int[2];
        gameDurations[0] = lobbyDuration / 1000; // Convert from milliseconds to seconds
        gameDurations[1] = GameInstance.getRoundDuration();
        return gameDurations;
    }

    @Override
    public PlayerEntry[] getTopPlayers() {
        return dbHelper.getTopPlayers();
    }

    private final List<LobbyEntry> lobbyQueue = Collections.synchronizedList(new ArrayList<>());
    private long lobbyStartTime = -1;

    @Override
    public synchronized boolean joinLobby(String username) {
        System.out.println("Adding \"" + username + "\" to the current lobby");

        // Only start countdown when the first person joins
        if (lobbyQueue.isEmpty()) {
            lobbyStartTime = System.currentTimeMillis();
        }

        // Avoid duplicate joins
        for (LobbyEntry entry : lobbyQueue) {
            if (entry.username.equals(username)) {
                return true;
            }
        }

        lobbyQueue.add(new LobbyEntry(username, System.currentTimeMillis()));
        return true;
    }


    @Override
    public LobbyData checkLobbyStatus(String username) {
        long now = System.currentTimeMillis();

        synchronized (lobbyQueue) {
            // Cleanup old entries
            lobbyQueue.removeIf(entry -> now - entry.timestamp > lobbyDuration);

            // Reset timer if lobby is empty
            if (lobbyQueue.isEmpty()) {
                lobbyStartTime = -1;
                matchConfirmedTime = -1;
            }

            List<String> players = new ArrayList<>();
            for (LobbyEntry entry : lobbyQueue) {
                players.add(entry.username);
            }

            long timeElapsed = (lobbyStartTime == -1) ? 0 : now - lobbyStartTime;
            long secondsRemaining = Math.max(0, (lobbyDuration - timeElapsed) / 1000);

            boolean matchReady = false;

            // When countdown ends and 2+ players are present
            if (lobbyQueue.size() >= 2 && secondsRemaining == 0 && matchConfirmedTime == -1) {
                // Mark match as ready and remember when it was triggered
                matchReady = true;
                matchConfirmedTime = now;
                createGame(players);
            } else if (matchConfirmedTime != -1 && now - matchConfirmedTime < 2000) {
                // Still within the 2-second grace period
                matchReady = true;
            } else if (matchConfirmedTime != -1 && now - matchConfirmedTime >= 2000) {
                // Grace period has ended, reset lobby
                lobbyQueue.clear();
                lobbyStartTime = -1;
                matchConfirmedTime = -1;
            }

            LobbyData data = new LobbyData();
            data.matchReady = matchReady;
            data.timeLeft = (int) secondsRemaining;
            data.playersInLobby = players.toArray(new String[0]);

            return data;
        }
    }

    private void createGame(List<String> players) {
        String gameId = UUID.randomUUID().toString();

        GameInstance game = new GameInstance(gameId, players, new ArrayList<>(wordList));
        game.startTimer();
        activeGames.put(gameId, game);

        //log the game lobby once its made
        System.out.println("=== Match is starting with players: ===");
        for (String player : players) {
            System.out.println("- " + player);
            hashmapOfPlayers.put(player, gameId);
        }
        System.out.println("Game ID: " + gameId);
        System.out.println("======================================");
    }

    @Override
    public void leaveLobby(String username) {
        lobbyQueue.removeIf(entry -> entry.username.equals(username));
    }

    @Override
    public synchronized GameData fetchGameData(String username) {
        GameData data = new GameData();

        // Get game ID for the player
        String gameId = hashmapOfPlayers.get(username);
        if (gameId == null) {
            data.currentWord = "No game assigned";
            return data;
        }

        GameInstance game = activeGames.get(gameId);

        // Update phase before anything else
        game.updatePhaseIfNeeded();

        String actualWord = game.getCurrentWord();
        String guessed = game.getGuessedLetters(username);

        data.currentWord = actualWord;
        data.guessedLetters = guessed;  // Correct: assign the user's guessed letters
        data.remainingTime = game.getRemainingTime();
        data.currentPhase = game.getCurrentPhase();
        data.winnerUsername = game.getWinnerUsername(); // Can be "" if no winner
        data.finalWinnerUsername = game.getFinalWinner();
        return data;
    }

    //STRUCTURE FOR HANDLING LOBBY ENTRIES
    private static class LobbyEntry {
        String username;
        long timestamp;

        LobbyEntry(String username, long timestamp) {
            this.username = username;
            this.timestamp = timestamp;
        }
    }

    @Override
    public synchronized void submitGuess(String username, String letter) {
        // Step 1: Find the game ID of this player
        String gameId = hashmapOfPlayers.get(username);
        if (gameId == null) {
            logger.warning("Guess submission failed: no game found for " + username);
            return;
        }

        // Step 2: Get the corresponding game instance
        GameInstance game = activeGames.get(gameId);
        if (game == null) {
            logger.warning("Guess submission failed: no active game found for ID " + gameId);
            return;
        }

        // Step 3: Submit the guess to that GameInstance
        game.submitGuess(username, (letter.toLowerCase()).charAt(0));
    }

}
