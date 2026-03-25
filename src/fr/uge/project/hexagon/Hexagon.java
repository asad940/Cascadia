package fr.uge.project.hexagon;

import java.util.Objects;

import fr.uge.project.cascadia.Animals;

/**
 * Represents a hexagon on the game board. Each hexagon can have a HexTile and
 * optionally an animal.
 */
public class Hexagon {
  private final HexTile hextile;
  private final int q;
  private final int r;
  private Animals animal;

  /**
   * Constructs a hexagon with a given tile and coordinates.
   *
   * @param hextile the tile associated with this hexagon.
   * @param q       the axial coordinate q.
   * @param r       the axial coordinate r.
   */
  public Hexagon(HexTile hextile, int q, int r) {

    this.hextile = hextile;
    this.q = q;
    this.r = r;
    this.animal = null;

  }

  /**
   * Places an animal on this hexagon if the animal is allowed by the HexTile.
   *
   * @param animal the animal to be placed on this hexagon.
   * @return {@code true} if the animal was successfully placed; {@code false}
   *         otherwise.
   */
  public boolean placeAnimal(Animals animal) {
    Objects.requireNonNull(animal);
    if (hextile.getAnimals().contains(animal)) {
      this.animal = animal;
      return true;
    }
    return false;
  }

  /**
   * get the HexTile associated with this hexagon.
   *
   * @return the HexTile of this hexagon.
   */
  public HexTile getHexTile() {
    return hextile;
  }

  /**
   * get the animal currently placed on this hexagon.
   *
   * @return the animal on this hexagon, or {@code null} if no animal is placed.
   */
  public Animals getAnimal() {
    return animal;
  }

  /**
   * get the axial coordinate q of this hexagon.
   *
   * @return the q coordinate.
   */
  public int getQ() {
    return q;
  }

  /**
   * Get the axial coordinate r of this hexagon.
   *
   * @return the r coordinate.
   */
  public int getR() {
    return r;
  }

  /**
   * Verifies if the given HexTile has only one environment type.
   *
   * @param hexTile the HexTile to verify.
   * @return {@code true} if the HexTile contains only one distinct environment
   *         type; {@code false} otherwise.
   * @throws IllegalArgumentException if the provided HexTile is {@code null}.
   */
  public boolean verifyOnlyEnvironment(HexTile hexTile) {
    Objects.requireNonNull(hexTile);
    var environments = hexTile.getEnvironments().values();
    return environments.stream().distinct().count() == 1;
  }

  /**
   * Provides a string representation of the hexagon, including its coordinates,
   * the associated HexTile, and any animal placed on it.
   *
   * @return a string representation of the hexagon.
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Hexagon [q=").append(q).append(", r=").append(r).append("] ");

    if (hextile != null) {
      sb.append("with HexTile: ").append(hextile.toString());
    } else {
      sb.append("with no HexTile assigned");
    }

    if (animal != null) {
      sb.append(" and Animal: ").append(animal.name());
    }

    return sb.toString();
  }

}
