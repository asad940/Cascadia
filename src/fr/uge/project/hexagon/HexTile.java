package fr.uge.project.hexagon;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import fr.uge.project.cascadia.Animals;
import fr.uge.project.cascadia.Environment;

/**
 * Represents a hexagonal tile that contains a mapping of directions to environments
 * and a list of animals associated with the tile.
 */
public class HexTile {
  private final Map<Direction,Environment> environments;
  private final List<Animals> animals;

  /**
   * Constructs a new HexTile with specified environments and animals.
   *
   * @param environments a map associating directions to environments
   * @param animals a list of animals associated with the tile
   * @throws NullPointerException if environments or animals are null
   */
  public HexTile(Map<Direction,Environment> environments, List<Animals> animals) {
    this.environments = Objects.requireNonNull(environments, "Environments cannot be null");
    this.animals = Objects.requireNonNull(animals, "Animals cannot be null");
  }

  /**
   * get the environments of the hexagonal tile.
   *
   * @return a map associating directions to environments
   */
  public Map<Direction,Environment> getEnvironments() {
    return environments;
  }

  /**
   * get the animals associated with the hexagonal tile.
   *
   * @return a list of animals of the tile
   */
  public List<Animals> getAnimals() {
    return animals;
  }


  
  /**
   * Returns a string representation of the hexagonal tile.
   *
   * @return a string representation of the tile
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
   sb.append(animals.stream().map(A ->A.toString().substring(0,2)).collect(Collectors.joining(",")));
   return sb.toString();
    
}
  
  

}
