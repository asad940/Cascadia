package fr.uge.project.main;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

import com.github.forax.zen.ApplicationContext;

import fr.uge.project.cascadia.Environment;
import fr.uge.project.cascadia.GameBoardShared;
import fr.uge.project.cascadia.Player;
import fr.uge.project.graphic.SimpleGameController;
import fr.uge.project.graphic.SimpleGameView;
import fr.uge.project.hexagon.SharedGameBoard;

/**
 * Manages game events and interactions, including initializing game settings,
 * handling turns, and calculating results. Provides methods for both
 * terminal-based and graphical versions of the game.
 */
public class EventManage {

  private static final Scanner SCANNER = new Scanner(System.in);

  private static String readln(String prompt) {
    System.out.print(prompt);
    return SCANNER.nextLine();
  }

  /**
   * display welcome message in the terminal
   */
  public void welcomeMessage() {
    System.out.println("==============================================================================");
    System.out.println("                             🌲 CASCADIA - MODE 2 JOUEURS 🌲                   ");
    System.out.println("==============================================================================");
    System.out.println("   Bienvenue dans le monde de Cascadia, un jeu de stratégie et de nature,     ");
    System.out.println("   assemblez vos tuiles d'habitat, placez vos animaux, et devenez le maître   ");
    System.out.println("            des écosystèmes ! Que le meilleur stratège gagne !                ");
    System.out.println("==============================================================================");
  }

  /**
   * Prompts the user to choose the game mode: terminal or graphical.
   * 
   * @return 1 for terminal mode, 2 for graphical mode
   * @throws IllegalArgumentException if an invalid value is entered
   */
  public int choiceModeGame() {
    int choiceModeGame = -1;
    do {
      String choiceMode = readln("A quel mode du jeu voulez-vous jouer ? \n"
          + "Entrez 1 pour : La version en ligne de commande avec tuiles carrées \n"
          + "Entrez 2 pour : La version graphique avec tuiles carrées ou tuile hexagonale");
      choiceModeGame = Integer.parseInt(choiceMode);

      if (choiceModeGame != 1 && choiceModeGame != 2 ) {
        System.out.println("Vous n'avez pas saisi de valeur entre 1 et 2. Veuillez réessayer.");
      }
    } while (choiceModeGame != 1 && choiceModeGame != 2);
    return choiceModeGame;
  }

  /**
   * Initializes the shared game board, including starting tiles and the scoring
   * card. Prompts the user to choose the game variant: family or intermediate.
   * 
   * The method also prepares the game board based on the number of players,
   * selecting the appropriate tiles and initializing pairs.
   * 
   * @param gameBoard  The shared game board to initialize.
   * @param nbOfPlayer The number of players in the game. Must be greater than 0.
   * @return 1 if the family mode is chosen, 2 if the intermediate mode is chosen.
   * @throws NullPointerException     If the provided {@code gameBoard} is null.
   * @throws IllegalArgumentException If {@code nbOfPlayer} is less than or equal
   *                                  to 0.
   */
  public int initGmaboardShared(GameBoardShared gameBoard, int nbOfPlayer) {
    Objects.requireNonNull(gameBoard);
    if (nbOfPlayer <= 0) {
      throw new IllegalArgumentException("nbOfPlayer <= 0");
    }
    int choiceModeGame = -1;
    do {
      String choiceMode = readln("A quelle variante du jeu voulez-vous jouer ? \n"
          + "Entrez 1 pour : la variante Famille \n" + "Entrez 2 pour : la variante Intermediaire ");
      choiceModeGame = Integer.parseInt(choiceMode);

      if (choiceModeGame != 1 && choiceModeGame != 2) {
        System.out.println("Vous n'avez pas saisi de valeur entre 1 et 2. Veuillez réessayer.");
      }
    } while (choiceModeGame != 1 && choiceModeGame != 2);
    if (choiceModeGame == 2) {
      gameBoard.createIntermediateScoreCard();
    } else {
      gameBoard.createFamilyScoreCard();
    }
    gameBoard.selecttTilesForGame(nbOfPlayer);
    gameBoard.initializePair();
    return choiceModeGame;
  }

  /**
   * Initializes the number of players for the game.
   * 
   * This method prompts the user to enter a number of players between 1 and 4. If
   * the user provides an invalid input (not between 1 and 4), an error message is
   * displayed, and the prompt is repeated until a valid value is entered.
   * 
   * @return The chosen number of players (a value between 1 and 4).
   * @throws NumberFormatException If the user's input is not a valid integer.
   */
  public int initNumberOfPlayer() {
    int choiceNbPlayerGame = -1;
    do {
      String choiceMode = readln("Entrez le nombre de joueurs entre 1 et 4 : ");
      choiceNbPlayerGame = Integer.parseInt(choiceMode);

      if (choiceNbPlayerGame != 1 && choiceNbPlayerGame != 2 && choiceNbPlayerGame != 3 && choiceNbPlayerGame != 4) {
        System.out.println("Vous n'avez pas saisi de valeur entre 1 et 4. Veuillez réessayer.");
      }
    } while (choiceNbPlayerGame != 1 && choiceNbPlayerGame != 2 && choiceNbPlayerGame != 3 && choiceNbPlayerGame != 4);
    return choiceNbPlayerGame;
  }

  public List<Player> initlistPlayer(int numberOfPlayer) {
    List<Player> players = new ArrayList<>();
    for (int i = 1; i <= numberOfPlayer; i++) {
      String playerName = readln("Veuillez entrer le nom du joueur " + i + " : ");
      players.add(new Player(playerName));
    }
    return players;
  }

  /**
   * Initializes each player's game board for the square tile mode by assigning a
   * starting tile.
   *
   * This method ensures that each player is assigned a starting tile from the
   * shared game board. It validates that there are enough tiles for all players
   * before assigning them.
   *
   * @param gameBoard  The shared game board containing the starting tiles.
   * @param listPlayer The list of players who need starting tiles.
   * @throws NullPointerException  If {@code gameBoard} or {@code listPlayer} is
   *                               null.
   * @throws IllegalStateException If there are not enough starting tiles for the
   *                               number of players.
   */

  public void initPlayerGameBoard(GameBoardShared gameBoard, List<Player> listPlayer, SharedGameBoard sharedGameBoard) {
    Objects.requireNonNull(gameBoard);
    Objects.requireNonNull(sharedGameBoard);
    var startingTilesForGame = gameBoard.getStartingTilesForGame();
    var startingHexTilesForGame = sharedGameBoard.getStartingTilesForGame();

    if (startingTilesForGame.size() < listPlayer.size()) {
      throw new IllegalStateException("Il n'y a pas assez de tuiles de départ pour tous les joueurs.");
    }
    for (int i = 0; i < listPlayer.size(); i++) {
      Player player = listPlayer.get(i);
      var startingTile = startingTilesForGame.remove(0);
      var startingHexTile = startingHexTilesForGame.remove(0);
      player.startPlaceTile(startingTile.get(0), startingTile.get(1), startingTile.get(2));
      player.startPlaceHexTile(startingHexTile.get(0), startingHexTile.get(1), startingHexTile.get(2));
    }
  }

  /**
   * Determines which player will start the game based on user input.
   * 
   * @param player1 the first player
   * @param player2 the second player
   * @throws NullPointerException if player1 or player2 is null
   */
  public void whoStart(List<Player> listPlayer) {
    Objects.requireNonNull(listPlayer, "La liste des joueurs ne peut pas être null.");
    if (listPlayer.isEmpty()) {
      throw new IllegalArgumentException("La liste des joueurs est vide.");
    }
    Player starterPlayer = null;
    do {
      System.out.println("\nQuel joueur a vu un animal sauvage le plus récemment?");
      for (int i = 0; i < listPlayer.size(); i++) {
        System.out.println("Entrez " + (i + 1) + " pour : " + listPlayer.get(i).getPlayerName());
      }
      String choice = readln("Votre choix : ");
      try {
        int starterIndex = Integer.parseInt(choice) - 1;
        if (starterIndex >= 0 && starterIndex < listPlayer.size()) {
          starterPlayer = listPlayer.get(starterIndex);
        } else {
          System.out.println("Vous avez entré un numéro invalide. Veuillez réessayer.");
        }
      } catch (NumberFormatException e) {
        System.out.println("Vous n'avez pas saisi un nombre valide. Veuillez réessayer.");
      }
    } while (starterPlayer == null);
    for (Player player : listPlayer) {
      if (player == starterPlayer) {
        player.setActive();
      } else {
        player.setInactive();
      }
    }
    System.out.println(starterPlayer.getPlayerName() + " commence la partie !");
  }

  /**
   * Initializes the graphical mode controllers for each player.
   *
   * This method creates a `SimpleGameController` for each player, associating it
   * with the player's game board, the shared game board, and the shared graphical
   * view. It ensures that all dependencies are properly initialized and linked.
   *
   * @param listPlayer      The list of players participating in the game.
   * @param gameBoard       The shared game board containing common game elements.
   * @param sharedGameBoard The shared game board specifically for graphical mode.
   * @return A list of `SimpleGameController` instances, one for each player.
   * @throws NullPointerException     If any of the provided parameters are null.
   * @throws IllegalArgumentException If the list of players is empty.
   */

  public List<SimpleGameController> initListController(List<Player> listPlayer, GameBoardShared gameBoard,
      SharedGameBoard sharedGameBoard) {
    Objects.requireNonNull(listPlayer, "La liste des joueurs ne peut pas être null.");
    Objects.requireNonNull(gameBoard, "Le plateau de jeu partagé ne peut pas être null.");
    Objects.requireNonNull(sharedGameBoard, "Le plateau partagé des joueurs ne peut pas être null.");
    if (listPlayer.isEmpty()) {
      throw new IllegalArgumentException("La liste des joueurs est vide.");
    }
    List<SimpleGameController> controllers = new ArrayList<>();
    for (Player player : listPlayer) {
      SimpleGameView gameView = new SimpleGameView(player.getPlayerBoard(), gameBoard, 80, player.getPlayerHexBoard(),
          sharedGameBoard, player);
      SimpleGameController controller = new SimpleGameController(gameView, player);
      controllers.add(controller);
    }
    return controllers;
  }

  /**
   * Extracts a list of players from a list of controllers.
   *
   * This method iterates over a list of `SimpleGameController` instances and
   * retrieves the associated players. It ensures no null controllers or players
   * are added to the result.
   *
   * @param listController The list of controllers from which to extract players.
   * @return A list of `Player` objects associated with the controllers.
   * @throws NullPointerException If the provided list of controllers is null.
   */

  public List<Player> getListPlayerToController(List<SimpleGameController> listController) {
    Objects.requireNonNull(listController, "La liste des contrôleurs ne peut pas être null.");
    List<Player> listPlayer = new ArrayList<>();
    for (SimpleGameController controller : listController) {
      if (controller != null && controller.getPlayer() != null) {
        listPlayer.add(controller.getPlayer());
      }
    }
    return listPlayer;
  }

  /**
   * Runs the game loop for the graphical mode.
   *
   * This loop iterates through the players' turns for a set number of rounds. It
   * alternates between players based on their active status and executes their
   * actions in either rectangular or hexagonal mode.
   *
   * @param listController The list of controllers representing the players.
   * @param context        The graphical application context for rendering.
   * @param choiceMode     The selected game mode (1 for rectangular, 2 for
   *                       hexagonal).
   * @throws NullPointerException     If the list of controllers or the context is
   *                                  null.
   * @throws IllegalArgumentException If the list of controllers is empty.
   */
  public void gameLoopGraphic(List<SimpleGameController> listController, ApplicationContext context, int choiceMode) {
    Objects.requireNonNull(listController, "La liste des contrôleurs ne peut pas être null.");
    Objects.requireNonNull(context, "Le contexte de l'application ne peut pas être null.");
    if (listController.isEmpty()) {
      throw new IllegalArgumentException("La liste des contrôleurs est vide.");
    }
    for (int turn = 1; turn <= 20; turn++) {
      int activePlayerIndex = findActivePlayerIndex(listController);
      for (int i = 0; i < listController.size(); i++) {
        SimpleGameController controller = listController.get(activePlayerIndex);
        if (choiceMode == 1) {
          controller.playerTurnRect(context, turn, choiceMode);
        } else {
          controller.playerTurnHex(context, turn, choiceMode);
        }
        activePlayerIndex = (activePlayerIndex + 1) % listController.size();
      }
    }
  }

  /**
   * Finds the index of the currently active player in the list.
   *
   * @param listController The list of controllers representing the players.
   * @return The index of the active player.
   * @throws IllegalStateException If no active player is found.
   */
  private int findActivePlayerIndex(List<SimpleGameController> listController) {
    for (int i = 0; i < listController.size(); i++) {
      if (listController.get(i).getPlayer().isActive()) {
        return i;
      }
    }
    throw new IllegalStateException("Aucun joueur actif trouvé.");
  }

  /**
   * Executes the game loop for the terminal-based game.
   *
   * Ensures that all players take their turns in order before moving to the next
   * turn.
   *
   * @param listPlayer The list of players participating in the game.
   * @param gameBoard  The shared game board for the game.
   * @throws NullPointerException     If the list of players or game board is
   *                                  null.
   * @throws IllegalArgumentException If the list of players is empty.
   */
  public void gameLoopNormal(List<Player> listPlayer, GameBoardShared gameBoard) {
    Objects.requireNonNull(listPlayer, "La liste des joueurs ne peut pas être null.");
    Objects.requireNonNull(gameBoard, "Le plateau de jeu partagé ne peut pas être null.");
    if (listPlayer.isEmpty()) {
      throw new IllegalArgumentException("La liste des joueurs est vide.");
    }
    for (int turn = 1; turn <= 20; turn++) {
      System.out
          .println("\n                   ===================== TOUR NUMÉRO : " + turn + " ======================");
      int activePlayerIndex = findActivePlayerIndex2(listPlayer);
      for (int i = 0; i < listPlayer.size(); i++) {
        Player currentPlayer = listPlayer.get(activePlayerIndex);
        System.out.println("                                  C'EST AU TOUR DE :  " + currentPlayer.getPlayerName());
        currentPlayer.playTurn(gameBoard);
        activePlayerIndex = (activePlayerIndex + 1) % listPlayer.size();
      }
    }
  }

  /**
   * Finds the index of the currently active player in the list.
   *
   * @param listPlayer The list of players participating in the game.
   * @return The index of the active player.
   * @throws IllegalStateException If no active player is found.
   */
  private int findActivePlayerIndex2(List<Player> listPlayer) {
    for (int i = 0; i < listPlayer.size(); i++) {
      if (listPlayer.get(i).isActive()) {
        return i;
      }
    }
    throw new IllegalStateException("Aucun joueur actif trouvé.");
  }

  /**
   * Calculates the final scores for all players and updates their total scores.
   * 
   * This method evaluates the players' performance in terms of environments and
   * awards points based on their relative scores for each environment. Players
   * with the highest score for a given environment receive 2 points if they're
   * the sole highest scorer, or 1 point if there's a tie. Additionally, it
   * calculates points based on the game mode (family or intermediate).
   * 
   * @param choiceModeGame the game mode (1 for family mode, 2 for intermediate
   *                       mode)
   * @param listPlayer     the list of players participating in the game
   * @throws NullPointerException     if listPlayer is null
   * @throws IllegalArgumentException if choiceModeGame is less than 0
   */

  public void calculResult(int scoreCard, List<Player> listPlayer, int modeGame) {
    Objects.requireNonNull(listPlayer, "La liste des joueurs ne peut pas être null.");
    if (scoreCard < 0) {
      throw new IllegalArgumentException("choiceModeGame doit être supérieur ou égal à 0.");
    }
    Map<Player, Map<Environment, Integer>> environmentScores = new HashMap<>();
    for (Player player : listPlayer) {
      environmentScores.put(player, player.scoreEnvironment(modeGame));
    }
    for (var environment : environmentScores.get(listPlayer.get(0)).keySet()) {
      int maxScore = environmentScores.values().stream().mapToInt(envScore -> envScore.getOrDefault(environment, 0))
          .max().orElse(0);
      long playersWithMaxScore = listPlayer.stream()
          .filter(player -> environmentScores.get(player).getOrDefault(environment, 0) == maxScore).count();
      for (Player player : listPlayer) {
        int playerScore = environmentScores.get(player).getOrDefault(environment, 0);
        if (playerScore == maxScore) {
          if (playersWithMaxScore == 1) {
            player.updateScore(2);
          } else {
            player.updateScore(1);
          }
        }
      }
    }
    for (Player player : listPlayer) {
      player.scoreAnimals(modeGame, scoreCard);
      player.updateScore(player.getlistNatureToken().size());
      System.out.println("nombre de jeton nature: " + player.getlistNatureToken().size());

    }
  }

  /**
   * Displays the result of the game in graphical mode, showing the winner or
   * indicating a tie if multiple players share the highest score.
   * 
   * @param context    the application context for graphical rendering
   * @param listPlayer the list of players participating in the game
   * @throws NullPointerException     if context or listPlayer is null
   * @throws IllegalArgumentException if the list of players is empty
   */
  public void displayResultgraphic(ApplicationContext context, List<Player> listPlayer) {
    Objects.requireNonNull(listPlayer, "La liste des joueurs ne peut pas être null.");
    Objects.requireNonNull(context, "Le contexte ne peut pas être null.");
    context.renderFrame(graphics -> {
      var screenInfo = context.getScreenInfo();
      var width = screenInfo.width();
      var height = screenInfo.height();
      int maxScore = listPlayer.stream().mapToInt(Player::getScore).max().orElse(0);
      List<Player> winners = listPlayer.stream().filter(player -> player.getScore() == maxScore).toList();
      String message;
      if (winners.size() == 1) {
        message = "Félicitations " + winners.get(0).getPlayerName() + " remporte la partie avec : " + maxScore
            + " Points";
      } else {
        message = "C'est une égalité entre : ";
        message += winners.stream().map(Player::getPlayerName).reduce((p1, p2) -> p1 + ", " + p2).orElse("") + " avec "
            + maxScore + " Points";
      }
      int messageWidth = message.length() * 8;
      int messageHeight = 30;
      int startX = (width - messageWidth) / 2 - 10;
      int startY = (height - messageHeight) / 2 - height / 2 + messageHeight;
      graphics.setColor(Color.GREEN);
      graphics.fillRect(startX, startY, messageWidth + 20, messageHeight);
      graphics.setColor(Color.BLACK);
      graphics.drawRect(startX, startY, messageWidth + 20, messageHeight);
      graphics.drawString(message, startX + 10, startY + messageHeight / 2 + 5);
    });
  }

  /**
   * Displays the final results of the game in the console, showing the scores of
   * all players and indicating the winner(s) or a tie if applicable.
   * 
   * @param listPlayer the list of players participating in the game
   * @throws NullPointerException     if the list of players is null
   * @throws IllegalArgumentException if the list of players is empty
   */

  public void displayResultNormal(List<Player> listPlayer) {
    Objects.requireNonNull(listPlayer, "La liste des joueurs ne peut pas être null.");
    if (listPlayer.isEmpty()) {
      throw new IllegalArgumentException("La liste des joueurs est vide.");
    }
    System.out.println(
        "\n------------- ====================================  RESULTAT FINALE ================================== --------------");
    for (Player player : listPlayer) {
      System.out.println(player.getPlayerName() + " - Score final : " + player.getScore());
    }
    int highestScore = listPlayer.stream().mapToInt(Player::getScore).max().orElse(0);
    List<Player> winners = listPlayer.stream().filter(player -> player.getScore() == highestScore).toList();
    if (winners.size() == 1) {
      System.out.println("Félicitations, " + winners.get(0).getPlayerName() + " remporte la partie !");
    } else {
      System.out.println("C'est une égalité entre :");
      for (Player winner : winners) {
        System.out.println("- " + winner.getPlayerName());
      }
    }
  }

}
