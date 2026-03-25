package fr.uge.project.hexagon;

import java.util.Objects;

import fr.uge.project.cascadia.Animals;

/**
 * Represents a pair consisting of a tile and an associated animal.
 *
 * @param tile   The tile associated with this pair. Represents an environment type (e.g., River, Forest) on which animals can be placed.
 * @param animal The animal associated with this pair. Represents the type of animal (e.g., Bear, Fish) that is linked to the given tile.
 */
public record HexPair(HexTile tile, Animals animal) {

  /**
   * Constructs a new Pair with the specified tile and animal.
   *
   * @param tile   the tile associated with this pair. Must not be null.
   * @param animal the animal associated with this pair. Must not be null.
   * @throws NullPointerException if the tile or animal is null.
   */
  public HexPair {
    Objects.requireNonNull(tile, "Tile cannot be null");
    Objects.requireNonNull(animal, "Animal cannot be null");
  }

  /**
   * Gets the tile associated with this pair.
   *
   * @return the tile.
   */
  public HexTile getTile() {
    return tile;
  }

  /**
   * Gets the animal associated with this pair.
   *
   * @return the animal.
   */
  public Animals getAnimal() {
    return animal;
  }

  /**
   * Returns a string representation of this pair in the format "Tile ----> Animal".
   *
   * @return a string representation of this pair.
   */
  @Override
  public String toString() {
    var builder = new StringBuilder();
    builder.append(tile).append(" ----> ").append(animal);
    return builder.toString();
  }
}
