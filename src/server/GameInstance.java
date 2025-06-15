package server;

import java.util.*;

public class GameInstance {
    private final List<String> players;
    private final List<String> wordPool;
    private final Set<String> usedWords;
    private final Random random = new Random();

    private final Map<String, Set<Character>> playerGuesses = new HashMap<>();
    private final Map<String, Integer> playerScores = new HashMap<>();

    private static int roundDuration = 30;
    private final int scoreDuration = 10;
    private long phaseStartTime = -1;
    private static int guessLimit = 10;

    private final String gameId;
    private String currentWord;
    private boolean gameOver;

    private String currentPhase = "round"; // "round", "score", "end"
    private String lastRoundWinner = "";
    private String finalWinner = "";

    private static final int WIN_THRESHOLD = 3;
    private final WhatsTheWordDatabaseHelper dbHelper;

    public String getCurrentWord() { return currentWord; }
    public String getGuessedLetters() { return ""; } // optional implementation
    public String getWinnerUsername() { return lastRoundWinner; }
    public String getCurrentPhase() { return currentPhase; }
    public boolean isGameOver() { return gameOver; }

    public GameInstance(String gameId, List<String> players, List<String> wordPool) {
        this.gameId = gameId;
        this.players = new ArrayList<>(players);
        this.wordPool = new ArrayList<>(wordPool);
        this.usedWords = new HashSet<>();
        this.currentWord = pickNewWord();
        dbHelper = new WhatsTheWordDatabaseHelper();
    }

    public void startTimer() {
        this.phaseStartTime = System.currentTimeMillis();
        this.currentPhase = "round";
    }

    public void updatePhaseIfNeeded() {
        long now = System.currentTimeMillis();
        long elapsed = (now - phaseStartTime) / 1000;

        if (currentPhase.equals("round") && elapsed >= roundDuration) {
            currentPhase = "score";
            phaseStartTime = now;

        } else if (currentPhase.equals("score") && elapsed >= scoreDuration) {
            // Check for win condition
            if (!finalWinner.isEmpty()) {
                currentPhase = "end";
                gameOver = true;
            } else if (usedWords.size() >= wordPool.size()) {
                currentPhase = "end";
                finalWinner = getFinalWinner(); // fallback winner if words exhausted
                dbHelper.updatePlayerStats(players, getFinalWinner());
                gameOver = true;
            } else {
                currentPhase = "round";
                currentWord = pickNewWord();
                playerGuesses.clear();
                lastRoundWinner = "";
                phaseStartTime = now;
            }
        }
    }

    public synchronized void submitGuess(String username, char guess) {
        if (!currentPhase.equals("round")) return;

        guess = Character.toLowerCase(guess);
        if (!Character.isLetter(guess)) return;

        playerGuesses.putIfAbsent(username, new HashSet<>());

        Set<Character> guesses = playerGuesses.get(username);
        if (guesses.contains(guess)) return;
        if (guesses.size() >= guessLimit) return;

        guesses.add(guess);

        if (hasPlayerGuessedWord(username)) {
            lastRoundWinner = username;
            currentPhase = "score";
            phaseStartTime = System.currentTimeMillis();

            int newScore = playerScores.getOrDefault(username, 0) + 1;
            playerScores.put(username, newScore);

            if (newScore >= WIN_THRESHOLD) {
                finalWinner = username;
                gameOver = true;
                dbHelper.updatePlayerStats(players, finalWinner);
            }
        }
    }

    public synchronized void removePlayer(String username) {
        players.remove(username);
        playerGuesses.remove(username);
        playerScores.remove(username);

        System.out.println("Player " + username + " has left the game.");

        if (players.size() < 2) {
            // End the game prematurely with no winner
            gameOver = true;
            currentPhase = "end";
            finalWinner = "No winner";
            System.out.println("Game ended prematurely due to insufficient players.");
        }
    }

    public int getRemainingPlayersCount() {
        return players.size();
    }

    public int getRemainingTime() {
        long now = System.currentTimeMillis();
        long elapsed = (now - phaseStartTime) / 1000;
        int duration = currentPhase.equals("round") ? roundDuration : scoreDuration;
        return (int) Math.max(0, duration - elapsed);
    }

    public String getFinalWinner() {
        return finalWinner.isEmpty()
                ? playerScores.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No winner")
                : finalWinner;
    }

    private String pickNewWord() {
        List<String> availableWords = new ArrayList<>(wordPool);
        availableWords.removeAll(usedWords);
        if (availableWords.isEmpty()) return "defaultword";
        String word = availableWords.get(random.nextInt(availableWords.size()));
        usedWords.add(word);
        return word;
    }

    private boolean hasPlayerGuessedWord(String username) {
        Set<Character> guesses = playerGuesses.get(username);
        if (guesses == null) return false;

        for (char c : currentWord.toCharArray()) {
            if (Character.isLetter(c) && !guesses.contains(Character.toLowerCase(c))) {
                return false;
            }
        }
        return true;
    }

    public String getGuessedLetters(String username) {
        Set<Character> guesses = playerGuesses.getOrDefault(username, Collections.emptySet());
        List<Character> sorted = new ArrayList<>(guesses);
        Collections.sort(sorted);
        StringBuilder sb = new StringBuilder();
        for (char c : sorted) {
            sb.append(c).append(",");
        }
        if (sb.length() > 0) sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public static void setRoundDuration(int seconds) {
        roundDuration = seconds;
    }

    public static int getRoundDuration() {
        return roundDuration;
    }

    public static void setGuessLimit(int limit) {
        guessLimit = limit;
    }

    public static int getGuessLimit() {
        return guessLimit;
    }
}