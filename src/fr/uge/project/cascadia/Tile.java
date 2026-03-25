package fr.uge.project.cascadia;

import java.util.List;
import java.util.Objects;

/**
 * Represents a tile in the game. Each tile has an environment and a list of associated animals.
 */
public class Tile {
  private final Environment environment; 
  private final List<Animals> animals; 

  /**
   * Constructs a new Tile with the specified environment and list of animals.
   *
   * @param environment the environment type of the tile (e.g., FOREST, RIVER).
   *                    Must not be null.
   * @param animals     the list of animals associated with the tile. Must not be null.
   * @throws NullPointerException if the environment or animals is null.
   */
  public Tile(Environment environment, List<Animals> animals) {
    this.environment = Objects.requireNonNull(environment, "Environment cannot be null");
    this.animals = Objects.requireNonNull(animals, "Animals cannot be null");
  }

  /**
   * Gets the environment type of this tile.
   *
   * @return the environment type as an enum.
   */
  public Environment getEnvironment() {
    return environment;
  }

  /**
   * Gets the list of animals associated with this tile.
   *
   * @return a List of animal enums.
   */
  public List<Animals> getAnimals() {
    return animals;
  }

  /**
   * Returns a string representation of the tile. 
   * The format is "Env:An,An" where "Env" is the first two characters of the environment,
   * and "An" are the first two characters of each animal's name.
   *
   * @return a string representation of the tile.
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(environment.name().substring(0, 2)).append(":");
    for (int i = 0; i < animals.size(); i++) {
      sb.append(animals.get(i).name().substring(0, 2));
      if (i < animals.size() - 1) {
        sb.append(",");
      }
    }
    return sb.toString();
  }
}
