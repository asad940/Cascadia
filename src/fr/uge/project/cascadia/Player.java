package fr.uge.project.cascadia;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

import fr.uge.project.hexagon.HexGrid;
import fr.uge.project.hexagon.HexPair;
import fr.uge.project.hexagon.HexTile;
import fr.uge.project.hexagon.Hexagon;
import fr.uge.project.hexagon.SharedGameBoard;


/**
 * Represents a player in the Cascadia game.
 * Manages the player's actions, such as placing tiles and animals, scoring, and handling their game board.
 */
public class Player {

  private static final Scanner SCANNER = new Scanner(System.in);

  private static String readln(String prompt) {
    System.out.print(prompt);
    return SCANNER.nextLine();
  }

  private final String playerName;
  private final Board playerBoard;
  private int score;
  private boolean isActive;
  private final HexGrid playerHexBoard;
  private final ArrayList<NatureToken> listNatureToken = new ArrayList<>();

  /**
   * Constructs a new player with the given name and initializes their game board.
   *
   * @param playerName the name of the player
   * @throws NullPointerException if the player's name is null
   */
  public Player(String playerName) {
    this.playerName = Objects.requireNonNull(playerName, "playerName is null");
    this.playerBoard = new Board(5, 5);
    this.playerHexBoard = new HexGrid(2);
    this.score = 0;
    this.isActive = false;
  }
  
  /**
   * Returns the name of the player.
   *
   * @return the player's name
   */
  public String getPlayerName() {
    return playerName;
  }
  
  /**
   * Returns the player's game board.
   *
   * @return the player's game board
   */
  public Board getPlayerBoard() {
    return playerBoard;
  }
  
  /**
   * Returns the player's Hexagonal game board.
   *
   * @return the player's Hexagonal game board
   */
  public HexGrid getPlayerHexBoard() {
    return playerHexBoard;
  }
  
  
  
  /**
   * Retrieves the list of nature tokens associated with the player.
   *
   * @return a list of {@link NatureToken} representing the player's nature tokens.
   */
  public List<NatureToken> getlistNatureToken(){
    return listNatureToken;
  }
  
  
  
  /**
   * Returns the player's current score.
   *
   * @return the player's score
   */
  public int getScore() {
    return score;
  }
  
  
  /**
   * Checks if the player is currently active.
   *
   * @return true if the player is active, false otherwise
   */
  public boolean isActive() {
    return isActive;
  }
  
  /**
   * Sets the player's state to active.
   */
  public void setActive() {
    this.isActive = true;
  }
  
  /**
   * Sets the player's state to inactive.
   */
  public void setInactive() {
    this.isActive = false;
  }

  /**
   * Updates the player's board by expanding its size.
   */
  private void boardUpdate() {
    var grid = playerBoard.getGrid();
    playerBoard.setRows(playerBoard.getRows() + 1);
    playerBoard.setCols(playerBoard.getCols() + 1);
    
    // Add a column to each existing row
    for (ArrayList<Tile> row : grid) {
      row.add(null);
    }
    // Add a new empty line
    ArrayList<Tile> newRow = new ArrayList<>();
    for (int j = 0; j < playerBoard.getCols(); j++) {
      newRow.add(null);
    }
    grid.add(newRow);
  }

  /**
   * Shifts the tiles in the player's board grid to make room for new tiles.
   */
  private void shiftGrid() {
    var grid = playerBoard.getGrid();
    int rows = playerBoard.getRows();
    int cols = playerBoard.getCols();
    // Shift all tiles one space down and to the right
    for (int i = rows - 2; i >= 0; i--) {
      for (int j = cols - 2; j >= 0; j--) {
        grid.get(i + 1).set(j + 1, grid.get(i).get(j));
        grid.get(i).set(j, null);
      }
    }
  }
  
  
  /**
   * Places a tile on the player's game board at the specified row and column. The
   * board may be expanded or shifted if necessary to accommodate the placement.
   *
   * @param row  the row where the tile will be placed
   * @param col  the column where the tile will be placed
   * @param tile the tile to place
   * @throws NullPointerException     if the tile is null
   * @throws IllegalArgumentException if the row or column is out of bounds,or if
   *                                  the placement is invalid
   */
  public void placeTile(int row, int col, Tile tile) {
    Objects.requireNonNull(tile, "tile is null");
    var grid = playerBoard.getGrid();
    if (row < 0 || col < 0) {
      throw new IllegalArgumentException("col or row < 0");
    }
    if (row > grid.size() || col > grid.get(0).size()) {
      throw new IllegalArgumentException("col or row > grid");
    }

    System.out.println(grid.get(0).get(0));

    if (grid.get(row).get(col) == null) {
      // Cas où la tuile doit être ajoutée et dépasse les dimensions actuelles du
      // plateau
      if (row + 1 >= playerBoard.getRows() || col + 1 >= playerBoard.getCols()) {
        if ((row + 1 >= playerBoard.getRows() && col == 0) || col + 1 >= playerBoard.getCols() && row == 0) {
          throw new IllegalArgumentException("La tuile n'est collée à aucune autre tuile");
        }
        if ((grid.get(row - 1).get(col) != null) || (grid.get(row).get(col - 1) != null)) {
          boardUpdate();
          grid.get(row).set(col, tile);
        } else {
          throw new IllegalArgumentException("La tuile n'est collée à aucune autre tuile");
        }
      }
      // Cas où la tuile doit être ajoutée mais nécessite un décalage
      else if (row == 0 || col == 0) {

        if ((grid.get(row + 1).get(col) != null) || (grid.get(row).get(col + 1) != null)) {
          boardUpdate();
          grid.get(row).set(col, tile);
        } else {
          throw new IllegalArgumentException("La tuile n'est collée à aucune autre tuile");
        }
        shiftGrid();
      }
      // Cas général où la tuile est dans les limites actuelles du plateau
      else {
        if ((grid.get(row + 1).get(col) != null) || (grid.get(row).get(col + 1) != null)
            || (grid.get(row - 1).get(col) != null) || (grid.get(row).get(col - 1) != null)) {
          grid.get(row).set(col, tile);
        } else {
          throw new IllegalArgumentException("La tuile n'est collée à aucune autre tuile");
        }
      }
    } else {
      throw new IllegalArgumentException("Position déjà occupée");
    }
  }

  
  /**
   * Calculates and returns a map of the longest chain for each environment type on the player's board.
   *
   * @return a map where the keys are environment types and the values are the lengths of their longest chains
   */
  public Map<Environment, Integer> scoreEnvironment(int modeGame) {
    Map<Environment, Integer> mapScoreEnvironment = new LinkedHashMap<>();
    if(modeGame == 1) {
      mapScoreEnvironment.put(Environment.Mountain, playerBoard.mostLongerEnvironment(Environment.Mountain));
      mapScoreEnvironment.put(Environment.Meadows, playerBoard.mostLongerEnvironment(Environment.Meadows));
      mapScoreEnvironment.put(Environment.Forest, playerBoard.mostLongerEnvironment(Environment.Forest));
      mapScoreEnvironment.put(Environment.Swamp, playerBoard.mostLongerEnvironment(Environment.Swamp));
      mapScoreEnvironment.put(Environment.River, playerBoard.mostLongerEnvironment(Environment.River));
    }
    else {
      mapScoreEnvironment.put(Environment.Mountain, playerHexBoard.mostLongerHexEnvironment(Environment.Mountain));
      mapScoreEnvironment.put(Environment.Meadows, playerHexBoard.mostLongerHexEnvironment(Environment.Meadows));
      mapScoreEnvironment.put(Environment.Forest, playerHexBoard.mostLongerHexEnvironment(Environment.Forest));
      mapScoreEnvironment.put(Environment.Swamp, playerHexBoard.mostLongerHexEnvironment(Environment.Swamp));
      mapScoreEnvironment.put(Environment.River, playerHexBoard.mostLongerHexEnvironment(Environment.River));
    }
    
    System.out.println(playerName+" : "+mapScoreEnvironment);
    for (var scoreEnvironment : mapScoreEnvironment.values()) {
      score += scoreEnvironment;
    }
    System.out.println("Score total envirenement de "+ playerName+ " : " + score);
    return mapScoreEnvironment;
  }
  
 
  /**
   * Calculates the player's score for animal groups in the Family mode.
   */
  public void scoreAnimals(int modeGame,int scoreCard) {
    Map<Animals, List<Integer>> scoreOfGroupAnimals = new LinkedHashMap<>();
    if(modeGame == 1) {
      scoreOfGroupAnimals.put(Animals.Bear, playerBoard.animalGroups(Animals.Bear));
      scoreOfGroupAnimals.put(Animals.Fish, playerBoard.animalGroups(Animals.Fish));
      scoreOfGroupAnimals.put(Animals.Fox, playerBoard.animalGroups(Animals.Fox));
      scoreOfGroupAnimals.put(Animals.Bird, playerBoard.animalGroups(Animals.Bird));
      scoreOfGroupAnimals.put(Animals.Deer, playerBoard.animalGroups(Animals.Deer));
    }
    else {
      scoreOfGroupAnimals.put(Animals.Bear, playerHexBoard.animalHexGroups(Animals.Bear));
      scoreOfGroupAnimals.put(Animals.Fish, playerHexBoard.animalHexGroups(Animals.Fish));
      scoreOfGroupAnimals.put(Animals.Fox, playerHexBoard.animalHexGroups(Animals.Fox));
      scoreOfGroupAnimals.put(Animals.Bird, playerHexBoard.animalHexGroups(Animals.Bird));
      scoreOfGroupAnimals.put(Animals.Deer, playerHexBoard.animalHexGroups(Animals.Deer));
    }
   
    System.out.println(playerName+" : "+scoreOfGroupAnimals);
    if(scoreCard == 1) {
      for (var listGroup : scoreOfGroupAnimals.values()) {
        for (var group : listGroup) {
          if (group == 1) {
            score += 2;
          }
          if (group == 2) {
            score += 5;
          } else if (group >= 3) {
            score += 9;
          }
        }
      }
    }
    else {// mode intermediaire
      for (var listGroup : scoreOfGroupAnimals.values()) {
        for (var group : listGroup) {
          if (group == 2) {
            score += 5;
          }
          if (group == 3) {
            score += 8;
          } else if (group >= 4) {
            score += 12;
          }
        }
      }
    }
    
    System.out.println("Score total envirenement + group animal du joueur"+playerName  +" = " + score);
  }
  
  
  

  /**
   * Places an animal on the player's game board at the specified row and column.
   *
   * @param row the row where the animal will be placed
   * @param col the column where the animal will be placed
   * @param animal the animal to place
   * @throws NullPointerException if the animal is null
   * @throws IllegalArgumentException if the placement is invalid
   */
  public void placeAnimal(int row, int col, Animals animal) {
    Objects.requireNonNull(animal, "animal is null");
    var grid = playerBoard.getGrid();
    if (row < 0 || col < 0) {
      throw new IllegalArgumentException("col or row < 0");
    }
    if (row >= grid.size() || col >= grid.get(0).size()) {
      throw new IllegalArgumentException("col or row > grid");
    }
    var tile = grid.get(row).get(col);
    if (tile == null) {
      throw new IllegalArgumentException("Il n'y a pas de tuile ici");
    }
    if (tile.getAnimals().size() == 1) {
      throw new IllegalArgumentException("Il y a déjà un animal sur cette tuile");
    }
    if (!(animal.equals(tile.getAnimals().get(0)) || animal.equals(tile.getAnimals().get(1)))) {
      throw new IllegalArgumentException(
          "Cet animal ne peut pas être placé ici car il ne correspond pas a son habitat");
    }
    if (animal.equals(tile.getAnimals().get(0))) {
      tile.getAnimals().remove(1);
    } else {
      tile.getAnimals().remove(0);
    }
  }

  /**
   * Places the player's starting tiles in the center of their game board.
   *
   * @param tile1 the first starting tile
   * @param tile2 the second starting tile
   * @param tile3 the third starting tile
   * @throws NullPointerException if any of the tiles are null
   */
  public void startPlaceTile(Tile tile1, Tile tile2, Tile tile3) {
    Objects.requireNonNull(tile1);
    Objects.requireNonNull(tile2);
    Objects.requireNonNull(tile3);
    var grid = playerBoard.getGrid();
    grid.get((playerBoard.getRows() - 1) / 2).set(((playerBoard.getCols() - 1) / 2) - 1, tile1);
    grid.get((playerBoard.getRows() - 1) / 2).set((playerBoard.getCols() - 1) / 2, tile2);
    grid.get((playerBoard.getRows() - 1) / 2).set(((playerBoard.getCols() - 1) / 2) + 1, tile3);
  }
  
  
  public void startPlaceHexTile(HexTile tile1, HexTile tile2, HexTile tile3) {
    Objects.requireNonNull(tile1);
    Objects.requireNonNull(tile2);
    Objects.requireNonNull(tile3);
    playerHexBoard.placeFirstTile(0, 0, tile1);
    playerHexBoard.placeFirstTile(1, 0, tile2);
    playerHexBoard.placeFirstTile(-1, 0, tile3);
   
  }


  
  /**
   * Verifies and updates the game board if all animals in the selected pairs are the same.
   * select new animals until the condition is no longer met.
   *
   * @param gameBoard the shared game board
   * @throws NullPointerException if the game board is null
   */
  public void verify4AnimalPairs(GameBoardShared gameBoard) {
    Objects.requireNonNull(gameBoard);
    List<Pair> pairs = gameBoard.getSelectPair();
    validatePairCount(pairs);
    while (gameBoard.areAllAnimalsSame(pairs)) {
      System.out.println("Tous les animaux sont les mêmes donc de nouveaux animaux sont tirée au hasard.");
      for (Pair pair : pairs) {
        gameBoard.discardPair(pair);
      }

      System.out.println(gameBoard);
      pairs = gameBoard.getSelectPair();
    }
    System.out.println("les 4 animaux ne sont pas les mêmes");
  }
  
  
  /**
   * Verifies that the 4 animal pairs in the hexagonal tile selection are not identical.
   * If all 4 pairs have the same animal, they are discarded, and new pairs are drawn
   * until at least one pair differs.
   *
   * @param sharedGameBoard the shared game board containing the current animal pairs
   * @throws NullPointerException if {@code sharedGameBoard} is null
   */
  public void verify4AnimalHexPairs(SharedGameBoard sharedGameBoard) {
    Objects.requireNonNull(sharedGameBoard);
    var pairs = sharedGameBoard.getSelectPair();
    validateHexPairCount(pairs);
    while (sharedGameBoard.areAllAnimalsSame(pairs)) {
      System.out.println("Tous les animaux sont les mêmes donc de nouveaux animaux sont tirée au hasard.");
      for (var pair : pairs) {
        sharedGameBoard.discardPair(pair);
      }
      pairs = sharedGameBoard.getSelectPair();
    }
    System.out.println("les 4 animaux ne sont pas les mêmes");
  }

  /**
   * Verifies if three animals in the selected pairs are the same and prompts the user
   * to decide whether to replace them.
   *
   * @param gameBoard the shared game board
   * @throws NullPointerException if the game board is null
   */
  public void verify3AnimalPairs(GameBoardShared gameBoard) {
    Objects.requireNonNull(gameBoard);
    List<Pair> pairs = gameBoard.getSelectPair();
    validatePairCount(pairs);
    if (gameBoard.areThreeAnimalsSame(pairs)) {
      handleThreeAnimalsSame(gameBoard, pairs);
    }
  }

  /**
   * Validates that the given list of pairs contains exactly 4 elements.
   *
   * @param pairs the list of pairs to validate
   * @throws NullPointerException if the list of pairs is null
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   */
  public void validatePairCount(List<Pair> pairs) {
    Objects.requireNonNull(pairs);
    if (pairs.size() != 4) {
      throw new IllegalArgumentException("Il doit y avoir exactement 4 paires.");
    }
  }
  
  
  /**
   * Validates that the given list of hexagonal tile pairs contains exactly 4 elements.
   * 
   * This method ensures that the list is neither null nor does it have an incorrect number of pairs.
   * It is primarily used to enforce the game logic where exactly 4 pairs are required for a valid operation.
   *
   * @param pairs the list of hexagonal tile pairs to validate
   * @throws NullPointerException if the list of pairs is {@code null}
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   */
  public void validateHexPairCount(List<HexPair> pairs) {
    Objects.requireNonNull(pairs);
    if (pairs.size() != 4) {
      throw new IllegalArgumentException("Il doit y avoir exactement 4 paires.");
    }
  }
  
  /**
   * Handles the situation where three animals in the selected pairs are the same.
   * Prompts the user to either discard the matching pairs or keep them.
   *
   * @param gameBoard the shared game board
   * @param pairs     the list of pairs to check
   * @throws NullPointerException if the game board or list of pairs is null
   */
  private void handleThreeAnimalsSame(GameBoardShared gameBoard, List<Pair> pairs) {
    Objects.requireNonNull(gameBoard);
    Objects.requireNonNull(pairs);
    int choice = getUserChoice(gameBoard);
    if (choice == 1) {
      discardMatchingPairs(gameBoard, pairs);
      System.out.println("De nouveaux animaux ont été tirés.");
      System.out.println(gameBoard);
    } else {
      System.out.println("Vous avez choisi de ne pas remettre les animaux dans le sac.");
    }
  }
  
  /**
   * Prompts the user to make a choice about whether to discard three matching animals.
   *
   * @param gameBoard the shared game board
   * @return an integer representing the user's choice (1 to discard, 0 to keep)
   * @throws NullPointerException if the game board is null
   */
  private int getUserChoice(GameBoardShared gameBoard) {
    Objects.requireNonNull(gameBoard);
    int choice;
    do {
      String decision = readln(
          "Il y a trois animaux qui sont pareils. Voulez-vous remettre dans le sac les 3 animaux ou les laisser ?\n"
              + "Entrez 1 pour les remettre dans le sac sinon entrez 0 : ");
      choice = Integer.parseInt(decision);
      if (choice != 1 && choice != 0) {
        System.out.println("Vous n'avez pas saisi de valeur entre 1 et 0. Veuillez réessayer.");
      }
    } while (choice != 1 && choice != 0);
    return choice;
  }
  
  /**
   * Discards the matching pairs from the game board, leaving only the pair with a different animal.
   *
   * @param gameBoard the shared game board
   * @param pairs     the list of pairs to discard from
   * @throws NullPointerException if the game board or list of pairs is null
   */
  private void discardMatchingPairs(GameBoardShared gameBoard, List<Pair> pairs) {
    Objects.requireNonNull(gameBoard);
    Objects.requireNonNull(pairs);
    int indexOfDifferentAnimal = gameBoard.getIndexDifferentFromTheThreeAnimals(pairs);
    for (int i = 0; i < pairs.size(); i++) {
      if (i != indexOfDifferentAnimal) {
        gameBoard.discardPair(pairs.get(i)); 
      }
    }
  }

  
  /**
   * Verifies if the given animal can be placed on the player's game board.
   *
   * @param animal the animal to verify
   * @return true if the animal can be placed, false otherwise
   * @throws NullPointerException if the animal is null
   */
  public boolean verifyPlaceAnimal(Animals animal) {
    Objects.requireNonNull(animal, "animal is null");
    var grid = playerBoard.getGrid();
    for (var row : grid) {
      for (var tile : row) {
        if (tile != null) {
          var animalsOnTile = tile.getAnimals();
          if (animalsOnTile.size() == 2 && animalsOnTile.contains(animal)) {
            return true;
          }
        }
      }
    }
    return false;
  }
  
  
  
  
  /**
   * Verifies if the specified animal can be placed on the hexagonal board.
   * 
   * This method iterates over the hexagonal grid to determine if there exists a hexagon
   * that (1) has a hex tile, (2) does not already have an animal placed, and 
   * (3) contains the specified animal in its list of allowable animals.
   *
   * @param animal the animal to verify placement for
   * @return {@code true} if the animal can be placed on the board, {@code false} otherwise
   * @throws NullPointerException if {@code animal} is {@code null}
   */
  public boolean verifyPlaceHexAnimal(Animals animal) {
    Objects.requireNonNull(animal, "animal is null");
    var grid = playerHexBoard.getGrid();
    for(List<Hexagon> x: grid) {    
      for(Hexagon y: x) {  
          if(y.getHexTile()!=null && y.getAnimal() == null) {
            List<Animals> lst = y.getHexTile().getAnimals();
            if(lst.contains(animal)) {
              return true;
              
            }
         }         
      }   
    }
    return false;
  }

  

  
  /**
   * Executes the player's turn, handling the selection and placement of tiles and animals.
   *
   * @param gameBoard the shared game board
   * @throws NullPointerException if the game board is null
   */
  public void playTurn(GameBoardShared gameBoard) {
    Objects.requireNonNull(gameBoard);
    System.out.println(gameBoard);
    System.out.println(playerBoard);
    verify4AnimalPairs(gameBoard);
    verify3AnimalPairs(gameBoard);
    verify4AnimalPairs(gameBoard);
    int numberOfPair = -1;
    do {
      String choicePair = IO
          .readln(playerName + ": Choisissez une paire de tuile. Entrez une valeur entre  0 et 3: \n");
      numberOfPair = Integer.parseInt(choicePair);

      if (numberOfPair < 0 || numberOfPair > 3) {
        System.out.println("Vous n'avez pas saisi de valeur entre 0 et 3. Veuillez réessayer.");
      }
    } while (numberOfPair < 0 || numberOfPair > 3);

    // Action de jeu : choix d'une paire de tuile et animal
    if (!gameBoard.getSelectPair().isEmpty()) {

      Pair selectedPair = gameBoard.getSelectPair().get(numberOfPair);
      Tile selectedTile = selectedPair.getTile();
      Animals selectedAnimal = selectedPair.getAnimal();

      int x, y;
      boolean validPlacement = false;

      while (!validPlacement) {
        String xInput = readln("Veuillez entrer la ligne où vous souhaitez placer la tuile: ");
        String yInput = readln("Veuillez entrer la colonne où vous souhaitez placer la tuile: ");

        try {
          x = Integer.parseInt(xInput);
          y = Integer.parseInt(yInput);

          placeTile(x, y, selectedTile);
          validPlacement = true;
        } catch (IllegalArgumentException e) {
          System.out.println("Placement invalide, veuillez essayer une autre position.");
        }
      }
      System.out.println(playerBoard);

      if (verifyPlaceAnimal(selectedAnimal)) {
        int choicePlaceAnimal = -1;
        do {
          String choice = readln("Si vous souhaitez garder l'animal, entrez 1, sinon entrez 0: ");
          choicePlaceAnimal = Integer.parseInt(choice);

          if (choicePlaceAnimal != 0 && choicePlaceAnimal != 1) {
            System.out.println("Vous n'avez pas saisi de valeur entre 0 et 1. Veuillez réessayer.");
          }
        } while (choicePlaceAnimal != 0 && choicePlaceAnimal != 1);

        if (choicePlaceAnimal == 1) {
          boolean validAnimalPlacement = false;
          while (!validAnimalPlacement) {
            System.out.println("Vous avez choisi l'animal : " + selectedAnimal);
            String animalXInput = readln("Veuillez entrer la ligne où vous souhaitez placer l'animal: ");
            String animalYInput = readln("Veuillez entrer la colonne où vous souhaitez placer l'animal: ");

            try {
              int animalX = Integer.parseInt(animalXInput);
              int animalY = Integer.parseInt(animalYInput);

              placeAnimal(animalX, animalY, selectedAnimal);
              validAnimalPlacement = true; // Placement réussi
            } catch (IllegalArgumentException e) {
              System.out.println("Placement de l'animal invalide, veuillez essayer une autre position.");
            }
          }
        } else {
          System.out.println("vous avez decider de remttre l'animal dans le sac");
          gameBoard.addAllAnimals(selectedAnimal);
        }
      } else {
        System.out.println(
            "il n'a aucune place disponible dans le plateau pour cet animal donc il est automatiquemnt remis dans le sac");
        gameBoard.addAllAnimals(selectedAnimal);
      }
      gameBoard.updatePair(numberOfPair);
      System.out.println(playerBoard);

    } else {
      System.out.println("Erreur : la liste des paires est vide.");
    }
  }

  
  /**
   * Updates the player's score by adding the given value.
   *
   * @param value the value to add to the player's score
   * @throws IllegalArgumentException if the value is less than 0
   */
  public void updateScore(int value) {
    if (value < 0) {
      throw new IllegalArgumentException("value < 0");
    }
    score += value;
  }
  
  
  /**
   * Adds a new nature token to the player's list of tokens.
   */
  public void addNatureToken() {
    var token = new NatureToken();
    listNatureToken.add(token);
  }
  
  
  
  /**
   * Removes the specified nature token from the player's list of tokens.
   * 
   * @param token the nature token to remove
   * @throws NullPointerException if {@code token} is {@code null}
   * @throws IllegalArgumentException if the token is not in the list
   */
  public void deleteNatureToken(NatureToken token) {
    Objects.requireNonNull(token);
    listNatureToken.remove(token);
  }
  

  /**
   * Returns a string representation of the player and her board.
   *
   * @return a string representation of the player and her board
   */
  @Override
  public String toString() {
    return "Player: " + playerName + "\n" + playerBoard.toString();
  }
}


