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
            logger.info("Loaded " + wordList.size() + " words into memory."); // Use parameterized logging
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to load words from file: " + wordsFilePath, e); // Include file path in log
        }
    }


      @Override
    public void login(String username, String password) throws InvalidCredentials, UserActive {
        logger.info("Attempting login for user: " + username);

        // Check local activeUsers variable to see if the user is already logged in
        if (activeUsers.contains(username)) {
            logger.warning("Login failed: User " + username + " is already logged in.");
            throw new UserActive("User is already logged in.");
        }

        try {
            if (!dbHelper.validateUserFromDB(username, password)) {
                logger.warning("Login failed: Invalid credentials for user " + username);
                throw new InvalidCredentials("Invalid username or password.");
            }

            dbHelper.updateUserStatus(username, "online");
            activeUsers.add(username);
            logger.info("User " + username + " logged in successfully.");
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
            dbHelper.updateUserStatus(username, "offline");
            logger.info("User " + username + " logged out.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception during logout for user " + username, e);
        }
    }



      @Override
    public String register(String username, String password) {
        try {
            String result = dbHelper.registerNewUser(username, password);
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
            logger.info("Updated user from " + oldUsername + " to " + username + " with role " + role + ": " + success);
            return success;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while updating user from " + oldUsername + " to " + username, e);
            return false;
        }
    }


    @Override
    public boolean deleteUser(String username) {
        try {
            boolean success = dbHelper.deleteUser(username);
            logger.info("Deleted user " + username + ": " + success);
            return success;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while deleting user " + username, e);
            return false;
        }
    }

    @Override
    public UserInformation[] fetchAllUsers() {
        try {
            UserInformation[] users = dbHelper.fetchAllUsers();
            logger.info("Fetched all users. Count: " + users.length);
            return users;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while fetching all users", e);
            return new UserInformation[0]; // Or throw an exception
        }
    }

     @Override
    public boolean updateGameSettings(int lobbyWaitDuration, int roundDuration, int guessLimit) {
        try {
            lobbyDuration = lobbyWaitDuration * 1000; // Convert from seconds to miliseconds
            GameInstance.setRoundDuration(roundDuration);
            GameInstance.setGuessLimit(guessLimit);
            logger.info("Updated game settings: lobbyWaitDuration=" + lobbyWaitDuration + ", roundDuration=" + roundDuration + ", guessLimit=" + guessLimit);
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while updating game settings", e);
            return false;
        }
    }

     @Override
    public int[] getGameDurations() {
        try {
            int[] gameDurations = new int[3];
            gameDurations[0] = lobbyDuration / 1000; // Convert from miliseconds to seconds
            gameDurations[1] = GameInstance.getRoundDuration();
            gameDurations[2] = GameInstance.getGuessLimit();
            logger.info("Fetched game durations: lobbyWaitDuration=" + gameDurations[0] + ", roundDuration=" + gameDurations[1] + ", guessLimit=" + gameDurations[2]);
            return gameDurations;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while getting game durations", e);
            return new int[]{0, 0, 0}; // Or throw an exception
        }
    }

    @Override
    public PlayerEntry[] getTopPlayers() {
        try {
            PlayerEntry[] topPlayers = dbHelper.getTopPlayers();
            logger.info("Fetched top players. Count: " + topPlayers.length);
            return topPlayers;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Exception while getting top players", e);
            return new PlayerEntry[0]; // Or throw an exception
        }
    }

    private final List<LobbyEntry> lobbyQueue = Collections.synchronizedList(new ArrayList<>());
    private long lobbyStartTime = -1;

    @Override
    public synchronized boolean joinLobby(String username) {
        logger.info("User " + username + " attempting to join the lobby.");
        hashmapOfPlayers.remove(username);

        // Only start countdown when the first person joins
        if (lobbyQueue.isEmpty()) {
            lobbyStartTime = System.currentTimeMillis();
            logger.info("Lobby started, first player: " + username);
        }

        // Avoid duplicate joins
        for (LobbyEntry entry : lobbyQueue) {
            if (entry.username.equals(username)) {
                logger.warning("User " + username + " already in lobby, ignoring join request.");
                return true;
            }
        }

        lobbyQueue.add(new LobbyEntry(username, System.currentTimeMillis()));
        logger.info("User " + username + " added to lobby queue.");
        return true;
    }



     @Override
    public LobbyData checkLobbyStatus(String username) {
        long now = System.currentTimeMillis();

        synchronized (lobbyQueue) {
            // Cleanup old entries (remove stale players)
            lobbyQueue.removeIf(entry -> now - entry.timestamp > lobbyDuration);

            // Only reset the lobbyStartTime if no match is in progress or just ended
            if (lobbyQueue.isEmpty() && matchConfirmedTime == -1) {
                lobbyStartTime = -1;
                logger.info("Lobby reset, no players in queue.");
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
                logger.info("Match ready, creating game with players: " + players);
            } else if (matchConfirmedTime != -1 && now - matchConfirmedTime < 2000) {
                // Still within the 2-second grace period
                matchReady = true;
                logger.info("Match still in grace period.");
            } else if (matchConfirmedTime != -1 && now - matchConfirmedTime >= 2000) {
                // Grace period has ended, reset lobby cleanly
                lobbyQueue.clear();
                hashmapOfPlayers.keySet().removeIf(user -> !activeGames.containsKey(hashmapOfPlayers.get(user)));
                // This line ensures players only tied to lobby (not active games) are cleaned
                lobbyStartTime = -1;
                matchConfirmedTime = -1;
                logger.info("Grace period ended, resetting lobby.");
            }

            LobbyData data = new LobbyData();
            data.matchReady = matchReady;
            data.timeLeft = (int) secondsRemaining;
            data.playersInLobby = players.toArray(new String[0]);

            logger.info("Lobby status for user " + username + ": matchReady=" + matchReady + ", timeLeft=" + secondsRemaining + ", players=" + players);
            return data;
        }
    }

    private void createGame(List<String> players) {
        String gameId = UUID.randomUUID().toString();

        GameInstance game = new GameInstance(gameId, players, new ArrayList<>(wordList));
        game.startTimer();
        activeGames.put(gameId, game);

        // Log the game lobby once it's made
        logger.info("=== Match is starting with players: ===");
        for (String player : players) {
            logger.info("- " + player);
            hashmapOfPlayers.put(player, gameId);
        }
        logger.info("Game ID: " + gameId);
        logger.info("======================================");
    }

     @Override
    public void leaveLobby(String username) {
        lobbyQueue.removeIf(entry -> entry.username.equals(username));
        removePlayer(username);
        logger.info("User " + username + " left the lobby.");
    }

    @Override
    public synchronized GameData fetchGameData(String username) {
        GameData data = new GameData();

        // Get game ID for the player
        String gameId = hashmapOfPlayers.get(username);
        if (gameId == null) {
            data.currentWord = "No game assigned";
            logger.warning("No game assigned for user " + username);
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

        logger.info("Fetched game data for user " + username + ": currentWord=" + actualWord + ", guessedLetters=" + guessed + ", remainingTime=" + data.remainingTime + ", currentPhase=" + data.currentPhase + ", winnerUsername=" + data.winnerUsername + ", finalWinnerUsername=" + data.finalWinnerUsername);
        return data;
    }

    // STRUCTURE FOR HANDLING LOBBY ENTRIES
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
            logger.warning("Guess submission failed: no game found for user " + username);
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
        logger.info("User " + username + " submitted guess " + letter + " in game " + gameId + ".");
    }

    @Override
    public synchronized void removePlayer(String username) {
        // Remove from hashmapOfPlayers
        String gameId = hashmapOfPlayers.get(username);
        if (gameId != null) {
            GameInstance game = activeGames.get(gameId);
            if (game != null) {
                game.removePlayer(username);
                if (game.getRemainingPlayersCount() == 0) {
                    activeGames.remove(gameId);
                    logger.info("Game " + gameId + " has no more players and was removed.");
                }
            }
            hashmapOfPlayers.remove(username);
            logger.info("Player " + username + " removed from game " + gameId + ".");
        }

        // Also remove from lobby queue, just to be safe
        lobbyQueue.removeIf(entry -> entry.username.equals(username));
        logger.info("User " + username + " removed from lobby queue.");
    }
}
