package fr.uge.project.cascadia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * Represents the shared game board containing the elements used by both players,
 * such as tiles, animals, and scorecards. It manages their creation,
 * initialization, and updates (e.g., discarding tiles or replacing animals).
 */
public class GameBoardShared {
  private final ArrayList<Tile> allTiles = new ArrayList<>(); // Liste de 85 tuiles
  private final ArrayList<Animals> allAnimals = new ArrayList<>();
  private final ArrayList<ArrayList<Tile>> startingTiles = new ArrayList<>();
  private final ArrayList<Tile> selectTiles = new ArrayList<>();
  private final ArrayList<Pair> selectPair = new ArrayList<>(); // Les paires de tuiles et animal sélectionnés
  private final ArrayList<ScoreCard> startingScoreCard = new ArrayList<>();
  
  
  /**
   * Constructs a new shared game board and initializes its elements.
   */
  public GameBoardShared() {
    initializeAnimals();
    initializeTiles();
    startingTiles();
  }

  
  /**
   * Gets the starting tiles for the game. The tiles are shuffled before returning.
   * 
   * @return a list of starting tiles for the game
   */
  public List<List<Tile>> getStartingTilesForGame() {
    List<List<Tile>> selectedStartingTiles = new ArrayList<>(startingTiles);
    Collections.shuffle(selectedStartingTiles);
    return selectedStartingTiles;
  }
  
  
  /**
   * Gets the list of all animals in the game.
   * 
   * @return a list of all animals
   */
  
  public List<Animals> getAnimalsForGame() {
    return new ArrayList<>(allAnimals);

  }
  
  
  /**
   * Gets the list of scorecards initialized for the game. 
   * 
   * @return a list of scorecards
   */
  
  public List<ScoreCard> getStartingScoreCard() {
    return new ArrayList<>(startingScoreCard);
  }
  
  
  
  /**
   * Gets the list of tiles selected for the game.
   * 
   * @return a list of selected tiles
   */
  
  public List<Tile> getSelectTiles() {
    return new ArrayList<>(selectTiles);
  }
  
  
  /**
   * Gets the list of selected tile-animal pairs.
   * 
   * @return a list of selected pairs
   */

  public List<Pair> getSelectPair() {
    return new ArrayList<>(selectPair);
  }

  //creation of tiles
  private void initializeTiles() {
    var animals1 = new ArrayList<Animals>();
    var animals2 = new ArrayList<Animals>();
    var animals3 = new ArrayList<Animals>();
    var animals4 = new ArrayList<Animals>();
    var animals5 = new ArrayList<Animals>();

    createTiles(Environment.Mountain, startingTilesAnimals(animals1, Animals.Bear, Animals.Bird), 17);
    createTiles(Environment.Meadows, startingTilesAnimals(animals2, Animals.Fox, Animals.Deer), 17);
    createTiles(Environment.Forest, startingTilesAnimals(animals3, Animals.Bear, Animals.Deer), 17);
    createTiles(Environment.Swamp, startingTilesAnimals(animals4, Animals.Fish, Animals.Fox), 17);
    createTiles(Environment.River, startingTilesAnimals(animals5, Animals.Fish, Animals.Bird), 19);
    Collections.shuffle(allTiles);

  }

  // Private method for creating animals
  private void initializeAnimals() {
    ArrayList<Animals> animalsType = new ArrayList<>();
    animalsType.add(Animals.Bear);
    animalsType.add(Animals.Fish);
    animalsType.add(Animals.Fox);
    animalsType.add(Animals.Bird);
    animalsType.add(Animals.Deer);
    createAnimals(animalsType);
    Collections.shuffle(allAnimals);
  }

//create the starting tiles 5 different sets
  private void startingTiles() {
    var animals1 = new ArrayList<Animals>();
    var animals2 = new ArrayList<Animals>();
    var animals3 = new ArrayList<Animals>();
    var animals4 = new ArrayList<Animals>();
    var animals5 = new ArrayList<Animals>();
    
    var animals6 = new ArrayList<Animals>();
    var animals7 = new ArrayList<Animals>();
    var animals8 = new ArrayList<Animals>();
    var animals9 = new ArrayList<Animals>();
    var animals10 = new ArrayList<Animals>();
    
    var animals11 = new ArrayList<Animals>();
    var animals12 = new ArrayList<Animals>();
    var animals13 = new ArrayList<Animals>();
    var animals14 = new ArrayList<Animals>();
    var animals15 = new ArrayList<Animals>();
    
    var mountain = new Tile(Environment.Mountain,startingTilesAnimals(animals1, Animals.Bear, Animals.Bird));
    var meadows = new Tile(Environment.Meadows,startingTilesAnimals(animals2, Animals.Fox, Animals.Deer));
    var forest = new Tile(Environment.Forest,startingTilesAnimals(animals3, Animals.Bear, Animals.Deer));
    var swamp = new Tile(Environment.Swamp,startingTilesAnimals(animals4, Animals.Fish, Animals.Fox));
    var river = new Tile(Environment.River,startingTilesAnimals(animals5, Animals.Fish, Animals.Bird));
    
    var mountain2 = new Tile(Environment.Mountain,startingTilesAnimals(animals6, Animals.Bear, Animals.Bird));
    var meadows2 = new Tile(Environment.Meadows,startingTilesAnimals(animals7, Animals.Fox, Animals.Deer));
    var forest2 = new Tile(Environment.Forest,startingTilesAnimals(animals8, Animals.Bear, Animals.Deer));
    var swamp2 = new Tile(Environment.Swamp,startingTilesAnimals(animals9, Animals.Fish, Animals.Fox));
    var river2 = new Tile(Environment.River,startingTilesAnimals(animals10, Animals.Fish, Animals.Bird));
    
    var mountain3 = new Tile(Environment.Mountain,startingTilesAnimals(animals11, Animals.Bear, Animals.Bird));
    var meadows3 = new Tile(Environment.Meadows,startingTilesAnimals(animals12, Animals.Fox, Animals.Deer));
    var forest3 = new Tile(Environment.Forest,startingTilesAnimals(animals13, Animals.Bear, Animals.Deer));
    var swamp3 = new Tile(Environment.Swamp,startingTilesAnimals(animals14, Animals.Fish, Animals.Fox));
    var river3 = new Tile(Environment.River,startingTilesAnimals(animals15, Animals.Fish, Animals.Bird));
    
    
    
    
    var start1 = new ArrayList<Tile>();
    startingAddTiles(start1, mountain, meadows, river);
    var start2 = new ArrayList<Tile>();
    startingAddTiles(start2, meadows2, forest, swamp);
    var start3 = new ArrayList<Tile>();
    startingAddTiles(start3, river2, swamp2, forest2);
    var start4 = new ArrayList<Tile>();
    startingAddTiles(start4, swamp3, mountain2, meadows3);
    var start5 = new ArrayList<Tile>();
    startingAddTiles(start5, forest3, river3, mountain3);
    
    listOfTiles(startingTiles, start1, start2, start3, start4, start5);
  }

  private ArrayList<Animals> startingTilesAnimals(ArrayList<Animals> animal, Animals animal1, Animals animal2) {
    Objects.requireNonNull(animal);
    Objects.requireNonNull(animal1);
    Objects.requireNonNull(animal2);
    animal.add(animal1);
    animal.add(animal2);
    return animal;
  }

  private void startingAddTiles(ArrayList<Tile> tiles, Tile tile1, Tile tile2, Tile tile3) {
    Objects.requireNonNull(tiles);
    Objects.requireNonNull(tile1);
    Objects.requireNonNull(tile2);
    Objects.requireNonNull(tile3);
    tiles.add(tile1);
    tiles.add(tile2);
    tiles.add(tile3);
  }

  private void listOfTiles(ArrayList<ArrayList<Tile>> listOfTiles, ArrayList<Tile> tile1, ArrayList<Tile> tile2,
   ArrayList<Tile> tile3, ArrayList<Tile> tile4, ArrayList<Tile> tile5) {
    Objects.requireNonNull(listOfTiles);
    Objects.requireNonNull(tile1);
    Objects.requireNonNull(tile2);
    Objects.requireNonNull(tile3);
    Objects.requireNonNull(tile4);
    Objects.requireNonNull(tile5);
    listOfTiles.add(tile1);
    listOfTiles.add(tile2);
    listOfTiles.add(tile3);
    listOfTiles.add(tile4);
    listOfTiles.add(tile5);
    Collections.shuffle(listOfTiles);
  }


  private void createTiles(Environment environment, ArrayList<Animals> animals, int count) {
    Objects.requireNonNull(environment);
    Objects.requireNonNull(animals);
    if (count < 0) {
      throw new IllegalArgumentException("count < 0");
    }
    
    for (int i = 0; i < count; i++) {
      allTiles.add(new Tile(environment, new ArrayList<>(animals)));
    }
  }


  private void createAnimals(ArrayList<Animals> animalsType) {
    Objects.requireNonNull(animalsType);
    
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 20; j++) { // 20 de chaque animal
        allAnimals.add(animalsType.get(i));
      }
    }
  }
  
  
  
  /**
   * Creates the scorecard for the family version of the game.
   */
  
  public void createFamilyScoreCard() {
    var familyVersion = new ScoreCard("FAMILY VERSION", 1);
    startingScoreCard.add(familyVersion);
  }

  /**
   * Creates the scorecard for the intermediate version of the game.
   */
  
  public void createIntermediateScoreCard() {
    var intermediateVersion = new ScoreCard("INTERMEDIATE VERSION", 2);
    startingScoreCard.add(intermediateVersion);
  }

  /**
   * Selects tiles for the game based on the number of players.
   * 
   * @param numberOfPlayers the number of players
   * @throws IllegalArgumentException if the number of players is less than or equal to 0
   */
  public void selecttTilesForGame(int numberOfPlayers) {
    
    if (numberOfPlayers <= 0) {
      throw new IllegalArgumentException("numberOfplayer <= 0");
    }
    int tilesToSelect = 20 * numberOfPlayers + 4;
    Collections.shuffle(allTiles);
    for (var i = 0; i < tilesToSelect; i++) {
      selectTiles.add(allTiles.get(i));
    }

  }

  /**
   * Initializes the 4 tile-animal pairs displayed on the game board.
   * 
   * @throws IllegalStateException if there are not enough tiles or animals to initialize pairs
   */
  public void initializePair() {

    if (selectTiles.size() < 4 || allAnimals.size() < 4) {
      throw new IllegalStateException("not enough tiles or animals");
    }
    for (int i = 0; i < 4; i++) {
      Tile tile = selectTiles.remove(0);
      Animals animal = allAnimals.remove(0);
      selectPair.add(new Pair(tile, animal));
    }

  }

  /**
   * For adding a pair to the game board.
   * 
   * @param index the index of the pair to add
   * @throws IllegalArgumentException if the index is less than 0
   */
  public void updatePair(int index) {
    if (index < 0) {
      throw new IllegalArgumentException("index < 0");
    }
    Tile tile = selectTiles.remove(0);
    Animals animal = allAnimals.remove(0);
    selectPair.set(index, new Pair(tile, animal));

  }

  
  /**
   * Discards the animal in a specific pair and replaces it with a new random animal.
   * 
   * @param pair the pair whose animal will be replaced
   * @throws IllegalStateException if there are not enough animals to draw from
   * @throws NullPointerException if the provided pair is null
   */
  public void discardPair(Pair pair) {
    Objects.requireNonNull(pair, "pair is null");
    
    allAnimals.add(pair.getAnimal());

    if (allAnimals.size() < 1) {
      throw new IllegalStateException("not enough tiles or animals");
    }
    Animals newAnimal = allAnimals.remove(0);

    Collections.shuffle(allAnimals);
    var index = selectPair.indexOf(pair);

    // change la pair dans liste de pair avec le nouveau animal
    selectPair.set(index, new Pair(pair.getTile(), newAnimal));

  }

  
  
  /**
   * Checks if all animals in the provided list of pairs are the same.
   * 
   * @param pairs the list of pairs to check
   * @return true if all animals are the same, false otherwise
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   * @throws NullPointerException     if the list is null
   */

  public boolean areAllAnimalsSame(List<Pair> pairs) {
    Objects.requireNonNull(pairs);
    if (pairs.size() != 4) {
      throw new IllegalArgumentException("Il doit y avoir exactement 4 paires.");
    }

    if (pairs.isEmpty()) {
      return false;
    }
    Animals firstAnimal = pairs.get(0).getAnimal();
    for (Pair pair : pairs) {
      if (!pair.getAnimal().equals(firstAnimal)) { // si tout les animaux sont pareil que le premier
        return false;
      }
    }
    return true; // All animals are the same
  }

  /**
   * Checks if three animals in the provided list of pairs are the same.
   * 
   * @param pairs the list of pairs to check
   * @return true if three animals are the same, false otherwise
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   * @throws NullPointerException if the list is null
   */
  public boolean areThreeAnimalsSame(List<Pair> pairs) {
    Objects.requireNonNull(pairs);
    if (pairs.size() != 4) {
      throw new IllegalArgumentException("Il doit y avoir exactement 4 paires.");
    }

    Map<Animals, Integer> animalCount = new HashMap<>();
    for (Pair pair : pairs) {
      Animals animal = pair.getAnimal();
      animalCount.put(animal, animalCount.getOrDefault(animal, 0) + 1); // verfie combien de fois l'animal est apparu
    }

    for (int count : animalCount.values()) {
      if (count == 3) {
        return true;
      }
    }
    return false;
  }
  
  /**
   * Finds the index of the pair where the animal is different from the other three.
   * 
   * @param pairs the list of pairs to check
   * @return the index of the pair with the different animal
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   */
  public int getIndexDifferentFromTheThreeAnimals(List<Pair> pairs) {
    if (pairs == null || pairs.size() != 4) {
      throw new IllegalArgumentException("The list must contain exactly 4 pairs.");
    }
    Animals animal1 = pairs.get(0).getAnimal();
    Animals animal2 = pairs.get(1).getAnimal();
    Animals animal3 = pairs.get(2).getAnimal();
    Animals animal4 = pairs.get(3).getAnimal();
    Animals majorityAnimal;
    if (animal1.equals(animal2) && animal1.equals(animal3)) {
      majorityAnimal = animal1;
    } else if (animal1.equals(animal2) && animal1.equals(animal4)) {
      majorityAnimal = animal1;
    } else {
      majorityAnimal = animal2;
    }
    for (int i = 0; i < pairs.size(); i++) {
      if (!pairs.get(i).getAnimal().equals(majorityAnimal)) {
        return i;
      }
    }
    throw new IllegalStateException("Aucun animal différent trouvé, il devrait y en avoir exactement un.");
  }

  // permettant de remmetre un animal dans le sac 
  
  /**
   * allowing an animal to be put back in the bag
   * 
   * @param animal the animal to back
   * @throws NullPointerException if the animal is null
   */
  public void addAllAnimals(Animals animal) {
    Objects.requireNonNull(animal);
    allAnimals.add(animal);
    Collections.shuffle(allAnimals);
  }

  
  /**
   * Returns a string representation of the game board's shared objects, such as
   * scorecards and pairs of tiles and animals.
   * 
   * @return the string representation of the game board
   */
  @Override
  public String toString() {
    var builder = new StringBuilder();
    builder.append(" --------------------------  ============== CASCADIA ===============  -------------------------\n");
    builder.append("\n\n");
    builder.append("                                    === Cartes de Score ===\n");
    builder.append("-".repeat(100)).append("\n");
    builder.append(startingScoreCard.getFirst());
    builder.append("\n\n");
    builder.append("                                 === Paires de Tuile et Animal ===\n");
    builder.append("-".repeat(100)).append("\n");
    var separator = "        ";
    for (int i = 0; i < selectPair.size(); i++) {
      builder.append(selectPair.get(i)).append(separator);
    }
    builder.append("\n\n");
    builder.append("-".repeat(100)).append("\n");
    return builder.toString();

  }

}
