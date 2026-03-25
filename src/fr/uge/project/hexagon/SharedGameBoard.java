package fr.uge.project.hexagon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import fr.uge.project.cascadia.Animals;
import fr.uge.project.cascadia.Environment;


/**
 * Represents the shared game board for the Cascadia game. 
 * This board manages the tiles, animals, and tile-animal pairs used during the game.
 */
public class SharedGameBoard {
  private final ArrayList<HexTile> allTiles = new ArrayList<>(); // Liste de 85 tuiles
  private final ArrayList<Animals> allAnimals = new ArrayList<>();
  private final ArrayList<ArrayList<HexTile>> startingTiles = new ArrayList<>();
  private final ArrayList<HexTile> selectTiles = new ArrayList<>();
  private final ArrayList<HexPair> selectPair = new ArrayList<>(); // Les paires de tuiles et animal sélectionnés
  
  
  
  
  /**
   * Constructs a new shared game board and initializes tiles, animals, and starting configurations.
   * 
   * @param nbOfPlayer the number of players in the game
   * @throws IllegalArgumentException if the number of players is less than or equal to zero
   */
  public SharedGameBoard(int nbOfPlayer) {
    initializeAnimals();
    initializeTiles();
    startingTiles();
    selectTilesForGame(nbOfPlayer);
    initializePair();
  }

  /**
   * Gets the shuffled starting tiles for the game.
   * 
   * @return a list of lists containing starting tiles
   */
  public List<List<HexTile>> getStartingTilesForGame() {
    List<List<HexTile>> selectedStartingTiles = new ArrayList<>(startingTiles);
    Collections.shuffle(selectedStartingTiles);
    return selectedStartingTiles;
  }
  
  
  /**
   * Gets all the animals available for the game.
   * 
   * @return a list of animals
   */
  public List<Animals> getAnimalsForGame() {
    return new ArrayList<>(allAnimals);

  }
  
  
  
  /**
   * Gets the list of selected tiles for the game.
   * 
   * @return a list of selected tiles
   */
  public List<HexTile> getSelectTiles() {
    return new ArrayList<>(selectTiles);
  }
  
  /**
   * Gets the list of selected tile-animal pairs.
   * 
   * @return a list of selected pairs
   */

  public List<HexPair> getSelectPair() {
    return new ArrayList<>(selectPair);
  }
  
  
  /**
   * Initializes the tiles with various combinations of environments and animals.
   */
  private void initializeTiles() {
    

    var mountain1 = new ArrayList<Animals>();
    mountain1.add(Animals.Bear);
   
    var meadows1 = new ArrayList<Animals>();
    meadows1.add(Animals.Fox);
    
    var forest1 = new ArrayList<Animals>();
    forest1.add(Animals.Deer);
    
    var swamp1 = new ArrayList<Animals>();
    swamp1.add(Animals.Bird);
    
    var river1 = new ArrayList<Animals>();
    river1.add(Animals.Fish);

    
    
    var mome3 = new ArrayList<Animals>();
    mome3.add(Animals.Bear);
    mome3.add(Animals.Fox);
    mome3.add(Animals.Bird);
    
    var mome2 = new ArrayList<Animals>();
    mome2.add(Animals.Bird);
    mome2.add(Animals.Fox);
    
    var mefo3 = new ArrayList<Animals>();
    mefo3.add(Animals.Fox);
    mefo3.add(Animals.Bear);
    mefo3.add(Animals.Deer);
    
    var mefo2 = new ArrayList<Animals>();
    mefo2.add(Animals.Deer);
    mefo2.add(Animals.Bear);
    
    var fosw3 = new ArrayList<Animals>();
    fosw3.add(Animals.Fox);
    fosw3.add(Animals.Fish);
    fosw3.add(Animals.Deer);
    
    var fosw2 = new ArrayList<Animals>();
    fosw2.add(Animals.Fish);
    fosw2.add(Animals.Deer);
    
    var swri3 = new ArrayList<Animals>();
    swri3.add(Animals.Fish);
    swri3.add(Animals.Bird);
    swri3.add(Animals.Fox);
    
    var swri2 = new ArrayList<Animals>();
    swri2.add(Animals.Fish);
    swri2.add(Animals.Bird);
    
    var rimo3 = new ArrayList<Animals>();
    rimo3.add(Animals.Bear);
    rimo3.add(Animals.Bird);
    rimo3.add(Animals.Deer);
    
    var rimo2 = new ArrayList<Animals>();
    rimo2.add(Animals.Fish);
    rimo2.add(Animals.Bear);
    
    
    
    var mo = new ArrayList<Environment>();
    mo.add(Environment.Mountain);
    
    var me = new ArrayList<Environment>();
    me.add(Environment.Meadows);

    var fo = new ArrayList<Environment>();
    fo.add(Environment.Forest);
    
    var sw = new ArrayList<Environment>();
    sw.add(Environment.Swamp);
    
    var ri = new ArrayList<Environment>();
    ri.add(Environment.River);
    
    var mome = new ArrayList<Environment>();
    mome.add(Environment.Mountain);
    mome.add(Environment.Meadows);

    var mefo = new ArrayList<Environment>();
    mefo.add(Environment.Meadows);
    mefo.add(Environment.Forest);
    
    var fosw = new ArrayList<Environment>();
    fosw.add(Environment.Forest);
    fosw.add(Environment.Swamp);
    
    var swri = new ArrayList<Environment>();
    swri.add(Environment.Swamp);
    swri.add(Environment.River);
    
    var rimo = new ArrayList<Environment>();
    rimo.add(Environment.River);
    rimo.add(Environment.Mountain);
    
    
    createTile(mo,mountain1, 7);
    createTile(me,meadows1,7);
    createTile(fo,forest1,7);
    createTile(sw,swamp1,7);
    createTile(ri,river1,7);
    
    
    createTile(mome, mome3 , 6);
    createTile(mome, mome2 , 6);
    
    createTile(mefo, mefo3 , 5);
    createTile(mefo, mefo3 , 5);
    
    createTile(fosw, fosw3 , 5);
    createTile(fosw, fosw2 , 5);
    
    createTile(swri, swri3 , 5);
    createTile(swri, swri2 , 5);
    
    createTile(rimo, rimo3 , 5);
    createTile(rimo, rimo2 , 5);
   
    Collections.shuffle(allTiles);
  }

  
  /**
   * Initializes the animals and shuffles them for randomness.
   */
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

  /**
   * Creates and sets up the starting tiles for the game.
   */
  private void startingTiles() {
    
    
    
    var mome = new ArrayList<Environment>();
    mome.add(Environment.Mountain);
    mome.add(Environment.Meadows);

    var mefo = new ArrayList<Environment>();
    mefo.add(Environment.Meadows);
    mefo.add(Environment.Forest);
    
    var fosw = new ArrayList<Environment>();
    fosw.add(Environment.Forest);
    fosw.add(Environment.Swamp);
    
    var swri = new ArrayList<Environment>();
    swri.add(Environment.Swamp);
    swri.add(Environment.River);
    
    var rimo = new ArrayList<Environment>();
    rimo.add(Environment.River);
    rimo.add(Environment.Mountain);
    
    var rimo2 = new ArrayList<Animals>();
    rimo2.add(Animals.Fish);
    rimo2.add(Animals.Bear);
    
    var swri2 = new ArrayList<Animals>();
    swri2.add(Animals.Fish);
    swri2.add(Animals.Bird);
    
    var fosw2 = new ArrayList<Animals>();
    fosw2.add(Animals.Fish);
    fosw2.add(Animals.Deer);
    
    var mefo2 = new ArrayList<Animals>();
    mefo2.add(Animals.Deer);
    mefo2.add(Animals.Bear);
    
    var mome2 = new ArrayList<Animals>();
    mome2.add(Animals.Bird);
    mome2.add(Animals.Fox);
    
    var tilerimo = createAndReturnTile(rimo,rimo2);
    var tileswri = createAndReturnTile(swri,swri2);
    var tilefosw = createAndReturnTile(fosw,fosw2);
    var tilemefo = createAndReturnTile(mefo,mefo2);
    var tilemome = createAndReturnTile(mome,mome2);
    
    
    var start1 = new ArrayList<HexTile>();
    startingAddTiles(start1, tilerimo, tileswri, tilefosw);
    var start2 = new ArrayList<HexTile>();
    startingAddTiles(start2, tileswri, tilefosw, tilemefo);
    var start3 = new ArrayList<HexTile>();
    startingAddTiles(start3, tilefosw, tilemefo, tilemome);
    var start4 = new ArrayList<HexTile>();
    startingAddTiles(start4, tilemefo, tilemome, tilerimo);
    var start5 = new ArrayList<HexTile>();
    startingAddTiles(start5, tilemome, tilerimo, tilerimo);
    
    listOfTiles(startingTiles, start1, start2, start3, start4, start5);
  }

  /**
   * Adds tiles to a starting configuration.
   * 
   * @param tiles the list of tiles to add to
   * @param tile1 the first tile
   * @param tile2 the second tile
   * @param tile3 the third tile
   */
  private void startingAddTiles(ArrayList<HexTile> tiles, HexTile tile1, HexTile tile2, HexTile tile3) {
    Objects.requireNonNull(tiles);
    Objects.requireNonNull(tile1);
    Objects.requireNonNull(tile2);
    Objects.requireNonNull(tile3);
    tiles.add(tile1);
    tiles.add(tile2);
    tiles.add(tile3);
  }
  
  
  
  
  /**
   * Adds a list of starting tile configurations to the starting tiles list.
   * 
   * @param listOfTiles the main list of starting tile configurations
   * @param tile1 the first configuration
   * @param tile2 the second configuration
   * @param tile3 the third configuration
   * @param tile4 the fourth configuration
   * @param tile5 the fifth configuration
   */
  private void listOfTiles(ArrayList<ArrayList<HexTile>> listOfTiles, ArrayList<HexTile> tile1, ArrayList<HexTile> tile2,
   ArrayList<HexTile> tile3, ArrayList<HexTile> tile4, ArrayList<HexTile> tile5) {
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


  
  /**
   * Creates a specified number of tiles with given environments and animals.
   * 
   * @param envs the environments of the tile
   * @param animals the animals associated with the tile
   * @param count the number of tiles to create
   */
  private void createTile(ArrayList<Environment> envs, ArrayList<Animals> animals, int count) {
    Objects.requireNonNull(envs);
    Objects.requireNonNull(animals);
    for(int i=0;i<count;i++) {
        var environments = new HashMap<Direction, Environment>();
        if(envs.size() == 2) {
          environments.put(Direction.NE, envs.get(0));
          environments.put(Direction.E, envs.get(0));
          environments.put(Direction.SE, envs.get(0));
          environments.put(Direction.SW, envs.get(1));
          environments.put(Direction.W, envs.get(1));
          environments.put(Direction.NW, envs.get(1));
        }
        if (envs.size() == 1) {
          environments.put(Direction.NE, envs.get(0));
          environments.put(Direction.E, envs.get(0));
          environments.put(Direction.SE, envs.get(0));
          environments.put(Direction.SW, envs.get(0));
          environments.put(Direction.W, envs.get(0));
          environments.put(Direction.NW, envs.get(0));
        }
        var tile = new HexTile(environments,animals);
        allTiles.add(tile);
    }
  }
  
  
  
  /**
   * Creates a tile with given environments and animals and returns it.
   * 
   * @param envs the environments of the tile
   * @param animals the animals associated with the tile
   * @return the created tile
   */
  private HexTile createAndReturnTile(ArrayList<Environment> envs, ArrayList<Animals> animals) {
    Objects.requireNonNull(envs);
    Objects.requireNonNull(animals);

    var environments = new HashMap<Direction, Environment>();
    if(envs.size() == 2) {
      environments.put(Direction.NE, envs.get(0));
      environments.put(Direction.E, envs.get(0));
      environments.put(Direction.SE, envs.get(0));
      environments.put(Direction.SW, envs.get(1));
      environments.put(Direction.W, envs.get(1));
      environments.put(Direction.NW, envs.get(1));
    }
    if (envs.size() == 1) {
      environments.put(Direction.NE, envs.get(0));
      environments.put(Direction.E, envs.get(0));
      environments.put(Direction.SE, envs.get(0));
      environments.put(Direction.SW, envs.get(0));
      environments.put(Direction.W, envs.get(0));
      environments.put(Direction.NW, envs.get(0));
    }
    var tile = new HexTile(environments,animals);
    return tile;
    
  }

  /**
   * Creates a list of animals for the game.
   * 
   * @param animalsType the list of animal types
   */
  private void createAnimals(ArrayList<Animals> animalsType) {
    Objects.requireNonNull(animalsType);
    
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 20; j++) { // 20 de chaque animal
        allAnimals.add(animalsType.get(i));
      }
    }
  }
  
  
 
 
  
  
  /**
   * Selects tiles for the game based on the number of players.
   * 
   * @param numberOfPlayers the number of players
   * @throws IllegalArgumentException if the number of players is less than or equal to zero
   */
  public void selectTilesForGame(int numberOfPlayers) {
    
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
   * Initializes the selected tile-animal pairs for the game.
   */
  public void initializePair() {

    if (selectTiles.size() < 4 || allAnimals.size() < 4) {
      throw new IllegalStateException("not enough tiles or animals");
    }
    for (int i = 0; i < 4; i++) {
      HexTile tile = selectTiles.remove(0);
      Animals animal = allAnimals.remove(0);
      selectPair.add(new HexPair(tile, animal));
    }

  }


  
  
  /**
   * Updates a tile-animal pair at the specified index.
   * 
   * @param index the index of the pair to update
   * @throws IllegalArgumentException if the index is less than zero
   */
  public void updatePair(int index) {
    if (index < 0) {
      throw new IllegalArgumentException("index < 0");
    }
    HexTile tile = selectTiles.remove(0);
    Animals animal = allAnimals.remove(0);
    selectPair.set(index, new HexPair(tile, animal));

  }

  

  /**
   *  Discards a given pair and replaces it with a new animal-tile combination.
   * 
   * @param pair the pair to discard
   * @throws IllegalStateException if there are not enough tiles or animals to replace the pair
   */
  public void discardPair(HexPair pair) {
    Objects.requireNonNull(pair, "pair is null");
    
    allAnimals.add(pair.getAnimal());
    if (allAnimals.size() < 1) {
      throw new IllegalStateException("not enough tiles or animals");
    }
    Animals newAnimal = allAnimals.remove(0);

    Collections.shuffle(allAnimals);
    var index = selectPair.indexOf(pair);
    selectPair.set(index, new HexPair(pair.getTile(), newAnimal));

  }
  
  
  
  /**
   * Adds a new animal to the pair at the specified index .
   * 
   * @param indexPair the index of the pair to update
   */
  public void addAnimalForPair(int indexPair) {
    Animals animal = allAnimals.remove(0);
    var tile = selectPair.get(indexPair).getTile();
    selectPair.set(indexPair, new HexPair(tile,animal));
 
  }
  
  
  
  
  /**
   * Adds a new tile to the pair at the specified index .
   * 
   * @param indexPair the index of the pair to update
   */
  public void addTileForPair(int indexPair) {
    var tile  = selectTiles.remove(0);
    var animal = selectPair.get(indexPair).getAnimal();
    selectPair.set(indexPair, new HexPair(tile,animal));
 
  }
  
  
  
  /**
   * Adds a new selected pair to the list.
   * 
   * @param pair the pair to add
   */
  public void addSelectPair(HexPair pair) {
    Objects.requireNonNull(pair);
    selectPair.add(pair);
  }
  
  
  /**
   * Deletes a selected pair at the specified index.
   * 
   * @param indexHexPair the index of the pair to delete
   */
  public void deleteSelectPair(int indexHexPair) {
    selectPair.remove(indexHexPair);
    
  }
  
  /**
   * Checks if all animals in the given list of pairs are the same.
   * 
   * @param pairs the list of pairs
   * @return true if all animals are the same, false otherwise
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   */
  public boolean areAllAnimalsSame(List<HexPair> pairs) {
    Objects.requireNonNull(pairs);
    if (pairs.size() != 4) {
      throw new IllegalArgumentException("Il doit y avoir exactement 4 paires.");
    }

    if (pairs.isEmpty()) {
      return false;
    }
    Animals firstAnimal = pairs.get(0).getAnimal();
    for (HexPair pair : pairs) {
      if (!pair.getAnimal().equals(firstAnimal)) { 
        return false;
      }
    }
    return true; 
  }


  
  /**
   * Checks if three animals in the given list of pairs are the same.
   * 
   * @param pairs the list of pairs
   * @return true if three animals are the same, false otherwise
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   */
  public boolean areThreeAnimalsSame(List<HexPair> pairs) {
    Objects.requireNonNull(pairs);
    if (pairs.size() != 4) {
      throw new IllegalArgumentException("Il doit y avoir exactement 4 paires.");
    }

    Map<Animals, Integer> animalCount = new HashMap<>();
    for (HexPair pair : pairs) {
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
   * Gets the index of the animal that is different from the other three in the list.
   * 
   * @param pairs the list of pairs
   * @return the index of the different animal
   * @throws IllegalArgumentException if the list does not contain exactly 4 pairs
   */
  public int getIndexDifferentFromTheThreeAnimals(List<HexPair> pairs) {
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


  
  /**
   * Adds an animal to the `allAnimals` list and shuffles the list .
   * 
   * @param animal the animal to add to the list of animals.
   * @throws NullPointerException if the provided animal is null.
   */
  public void addAllAnimals(Animals animal) {
    Objects.requireNonNull(animal);
    allAnimals.add(animal);
    Collections.shuffle(allAnimals);
  }

  

  /**
   * Generates a string representation of the current state of the game.
   * 
   * @return a formatted string representing the game's current state.
   */
  @Override
  public String toString() {
    var builder = new StringBuilder();
    builder.append(" --------------------------  ============== CASCADIA ===============  -------------------------\n");
    builder.append("\n\n");
    builder.append("                                    === Cartes de Score ===\n");
    builder.append("-".repeat(100)).append("\n");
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
