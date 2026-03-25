package fr.uge.project.hexagon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import fr.uge.project.cascadia.Animals;
import fr.uge.project.cascadia.Environment;

/**
 * Represents a hexagonal grid made of hexagons. Each hexagon can contain a
 * HexTile and supports various operations like placing tiles, animals, and
 * extending the grid.
 */
public class HexGrid {
  private ArrayList<ArrayList<Hexagon>> grid;
  private int radius;

  /**
   * Constructs a new HexGrid with a specified radius.
   *
   * @param radius the initial radius of the grid; must be non-negative
   * @throws IllegalArgumentException if the radius is negative
   */
  public HexGrid(int radius) {
    if (radius < 0) {
      throw new IllegalArgumentException("Radius must be non-negative.");
    }
    this.radius = radius;
    this.grid = new ArrayList<>();
    initializeGrid(radius);
  }

  /**
   * Initializes the hexagonal grid with empty Hexagons based on the radius.
   *
   * @param radius the radius to initialize the grid
   */
  private void initializeGrid(int radius) {
    for (int r = -radius; r <= radius; r++) {
      ArrayList<Hexagon> row = new ArrayList<>();
      for (int q = Math.max(-radius, -r - radius); q <= Math.min(radius, -r + radius); q++) {
        row.add(new Hexagon(null, q, r)); // Initialise chaque cellule
      }
      grid.add(row);
    }
  }

  /**
   * Displays the grid structure in the console.
   */
  public void displayGrid() {
    for (int r = 0; r < grid.size(); r++) {
      List<Hexagon> row = grid.get(r);
      System.out.print("Row " + (r + 1) + ": ");
      for (Hexagon hex : row) {
        System.out.print("(" + hex.getQ() + ", " + hex.getR() + ") ");
      }
      System.out.println();
    }
  }

  /**
   * Retrieves the Hexagon at the specified coordinates.
   *
   * @param q the column coordinate
   * @param r the row coordinate
   * @return the Hexagon at the given coordinates, or null if none exists
   */

  public Hexagon getHexagon(int q, int r) {
    int nx = 0;
    for (List<Hexagon> x : grid) {
      int ny = 0;

      for (Hexagon y : x) {

        if ((y.getQ() == q) && (y.getR() == r)) {

          return grid.get(nx).get(ny);

        }
        ny++;
      }
      nx++;
    }
    return null;
  }

  /**
   * Places the first HexTile at the specified coordinates without checking for
   * neighbors.
   *
   * @param q    the column coordinate
   * @param r    the row coordinate
   * @param tile the HexTile to place
   * @throws IllegalArgumentException if the coordinates are invalid or the tile
   *                                  is null
   */
  public void placeFirstTile(int q, int r, HexTile tile) {
    validateCoordinates(q, r);
    Objects.requireNonNull(tile, "Tile cannot be null.");
    int nx = 0;
    for (List<Hexagon> x : grid) {
      int ny = 0;
      for (Hexagon y : x) {
        if ((y.getQ() == q) && (y.getR() == r)) {
          if (y != null && y.getHexTile() == null) {
            grid.get(nx).set(ny, new Hexagon(tile, q, r));
            if (needExtension(q, r)) {
              extendGrid();
            }
          }
        }
        ny++;
      }
      nx++;
    }
  }

  /**
   * Places a HexTile at the specified coordinates with neighbor validation.
   *
   * @param q    the column coordinate
   * @param r    the row coordinate
   * @param tile the HexTile to place
   * @throws IllegalArgumentException if the tile is null, the location is
   *                                  occupied, or no valid neighbors exist
   */
  public void placeTile(int q, int r, HexTile tile) {
    validateCoordinates(q, r);
    Objects.requireNonNull(tile, "Tile cannot be null.");
    int nx = 0;
    for (List<Hexagon> x : grid) {
      int ny = 0;
      for (Hexagon y : x) {
        if ((y.getQ() == q) && (y.getR() == r)) {
          if (y.getHexTile() == null) {
            if (isNeighbor(q, r)) {
              grid.get(nx).set(ny, new Hexagon(tile, q, r));
              if (needExtension(q, r)) {
                extendGrid();
              }
            } else {
              throw new IllegalArgumentException("voisins invalide");
            }
          } else {
            throw new IllegalArgumentException("tuile deja prersent");
          }

        }
        ny++;
      }
      nx++;
    }
  }

  /**
   * Places an animal on a Hexagon at the specified coordinates if the environment
   * matches.
   *
   * @param q      the column coordinate
   * @param r      the row coordinate
   * @param animal the animal to place
   * @throws IllegalArgumentException if no HexTile exists, the habitat doesn't
   *                                  match, or an animal is already placed
   */
  public void placeAnimal(int q, int r, Animals animal) {
    validateCoordinates(q, r);
    Objects.requireNonNull(animal, "Animal cannot be null.");
    for (List<Hexagon> x : grid) {
      for (Hexagon y : x) {
        if ((y.getQ() == q) && (y.getR() == r)) {

          if (y.getHexTile() != null) {

            if (y.getAnimal() == null) {
              List<Animals> lst = y.getHexTile().getAnimals();
              if (lst.contains(animal)) {
                y.placeAnimal(animal);
              } else {
                throw new IllegalArgumentException("L'habitat ne correspond pas à l'animal");
              }
            } else {
              throw new IllegalArgumentException("L'habitat contient déja un animal");
            }
          } else {
            throw new IllegalArgumentException("il n'ya pas de tuile a cette adresse");
          }
        }

      }
    }
  }

  /**
   * Places a specific hexagon at the given (q, r) coordinates in a new HexGrid
   * instance.
   *
   * @param q       the q-coordinate of the hexagon.
   * @param r       the r-coordinate of the hexagon.
   * @param hex     the Hexagon to place.
   * @param newGrid the HexGrid where the hexagon will be placed.
   * @throws NullPointerException if the provided hexagon or newGrid is null.
   */
  public void placeHexagon(int q, int r, Hexagon hex, HexGrid newGrid) {
    validateCoordinates(q, r);
    Objects.requireNonNull(hex, "hex cannot be null.");
    Objects.requireNonNull(newGrid);

    int nx = 0;
    for (List<Hexagon> x : newGrid.grid) {
      int ny = 0;
      for (Hexagon y : x) {
        if ((y.getQ() == q) && (y.getR() == r)) {
          newGrid.grid.get(nx).set(ny, hex);
        }
        ny++;
      }
      nx++;
    }

  }

  /**
   * Validates the provided coordinates based on the grid's radius.
   *
   * @param q the column coordinate
   * @param r the row coordinate
   * @throws IllegalArgumentException if the coordinates are out of bounds
   */
  private void validateCoordinates(int q, int r) {
    if (Math.abs(q) > radius || Math.abs(r) > radius || Math.abs(q + r) > radius) {
      throw new IllegalArgumentException("Coordinates are out of bounds. TEST");
    }
  }

  /**
   * Validates whether the specified coordinates (q, r) are within the current
   * grid extension limits.
   *
   * @param q the q-coordinate of the hexagon.
   * @param r the r-coordinate of the hexagon.
   * @return true if the coordinates are within the extension limits; false
   *         otherwise.
   */
  private boolean validateExtension(int q, int r) {
    if (Math.abs(q) > radius || Math.abs(r) > radius || Math.abs(q + r) > radius) {
      return false;
    }
    return true;
  }

  /**
   * Checks if a given location needs a grid extension.
   *
   * @param q the column coordinate
   * @param r the row coordinate
   * @return true if the location is at the boundary; false otherwise
   */
  public boolean needExtension(int q, int r) {
    int[][] directions = { { 0, -1 }, { 1, -1 }, { 1, 0 }, { 0, 1 }, { -1, 1 }, { -1, 0 } };

    for (int[] dir : directions) {
      int neighborQ = q + dir[0];
      int neighborR = r + dir[1];

      if (!validateExtension(neighborQ, neighborR)) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if the specified coordinates have at least one neighbor with a
   * HexTile.
   *
   * @param q the column coordinate
   * @param r the row coordinate
   * @return true if a neighbor exists with a HexTile; false otherwise
   */
  public boolean isNeighbor(int q, int r) {

    int[][] directions = { { 0, -1 }, { 1, -1 }, { 1, 0 }, { 0, 1 }, { -1, 1 }, { -1, 0 } };

    for (int[] dir : directions) {
      int neighborQ = q + dir[0];
      int neighborR = r + dir[1];

      if (validateExtension(neighborQ, neighborR)) {
        Hexagon neighbor = getHexagon(neighborQ, neighborR);
        if (neighbor != null && neighbor.getHexTile() != null) {
          return true; // Un voisin avec une HexTile non nulle a été trouvé
        }
      }
    }
    return false;
  }

  /**
   * Extends the grid radius by one and transfers existing Hexagons to the new
   * grid.
   */
  public void extendGrid() {

    HexGrid newGrid = new HexGrid(this.getRadius() + 1);

    for (ArrayList<Hexagon> var1 : newGrid.getGrid()) {
      for (Hexagon var2 : var1) {
        int q = var2.getQ();
        int r = var2.getR();
        var tmp = this.getHexagon(q, r);
        if (tmp != null) {
          placeHexagon(q, r, this.getHexagon(q, r), newGrid);
        }
      }
    }
    this.grid = newGrid.getGrid();
    this.radius = newGrid.getRadius();
  }

  /**
   * Finds all groups of contiguous hexagons containing a specific animal.
   *
   * @param animal the animal to search for
   * @return a list of the sizes of contiguous groups of hexagons containing the
   *         specified animal
   * @throws NullPointerException if the animal is null
   */
  public List<Integer> animalHexGroups(Animals animal) {
    Objects.requireNonNull(animal, "L'animal ne peut pas être null.");
    List<Integer> listAnimalGroups = new ArrayList<>();

    // Initialize the visited array to match the grid dimensions
    boolean[][] visited = new boolean[grid.size()][];
    for (int i = 0; i < grid.size(); i++) {
      visited[i] = new boolean[grid.get(i).size()];
    }

    for (int x = 0; x < grid.size(); x++) {
      for (int y = 0; y < grid.get(x).size(); y++) {
        Hexagon hex = grid.get(x).get(y);
        if (hex != null && !visited[x][y] && hex.getAnimal() != null && hex.getAnimal().equals(animal)) {
          int groupSize = exploreAnimals(hex.getQ(), hex.getR(), animal, visited);
          listAnimalGroups.add(groupSize);
        }
      }
    }
    return listAnimalGroups;
  }

  /**
   * Explores the grid to find contiguous hexagons containing the specified
   * animal, starting from a given hexagon.
   *
   * @param q       the q-coordinate of the starting hexagon
   * @param r       the r-coordinate of the starting hexagon
   * @param animal  the animal to search for
   * @param visited a matrix to track visited hexagons
   * @return the size of the connected group of hexagons containing the specified
   *         animal
   */
  private int exploreAnimals(int q, int r, Animals animal, boolean[][] visited) {
    if (Math.abs(q) > radius || Math.abs(r) > radius || Math.abs(q + r) > radius) {
      return 0;
    }

    int x = -1, y = -1;
    for (int nx = 0; nx < grid.size(); nx++) {
      for (int ny = 0; ny < grid.get(nx).size(); ny++) {
        Hexagon hex = grid.get(nx).get(ny);
        if (hex != null && hex.getQ() == q && hex.getR() == r) {
          x = nx;
          y = ny;
          break;
        }
      }
    }

    if (x == -1 || y == -1 || x >= visited.length || y >= visited[x].length) {
      return 0;
    }
    if (visited[x][y]) {
      return 0;
    }

    Hexagon hex = getHexagon(q, r);
    if (hex == null || hex.getAnimal() == null || !hex.getAnimal().equals(animal)) {
      return 0;
    }

    visited[x][y] = true;
    int size = 1;

    size += exploreAnimals(q, r - 1, animal, visited); 
    size += exploreAnimals(q + 1, r - 1, animal, visited); 
    size += exploreAnimals(q + 1, r, animal, visited); 
    size += exploreAnimals(q, r + 1, animal, visited); 
    size += exploreAnimals(q - 1, r + 1, animal, visited); 
    size += exploreAnimals(q - 1, r, animal, visited); 

    return size;
  }

  /**
   * Get the opposite direction for a given direction.
   *
   * @param dir the direction for which to find the opposite.
   * @return the opposite direction.
   * @throws IllegalArgumentException if the direction is invalid.
   */
  private static Direction getOppositeDirection(Direction dir) {
    switch (dir) {
    case Direction.NE:
      return Direction.SW;
    case Direction.E:
      return Direction.W;
    case Direction.SE:
      return Direction.NW;
    case Direction.SW:
      return Direction.NE;
    case Direction.W:
      return Direction.E;
    case Direction.NW:
      return Direction.SE;
    default:
      throw new IllegalArgumentException("Invalid direction: " + dir);
    }
  }

  /**
   * Calculates the longest chain of contiguous hexagons containing a specific
   * environment.
   *
   * @param environment the environment to search for
   * @return the length of the longest chain of hexagons
   * @throws NullPointerException if the environment is null
   */
  public int mostLongerHexEnvironment(Environment environment) {
    Objects.requireNonNull(environment, "L'environnement ne peut pas être null.");
    int maxChainLength = 0;
    boolean[][] visited = new boolean[grid.size()][];
    for (int i = 0; i < grid.size(); i++) {
      visited[i] = new boolean[grid.get(i).size()];
    }

    for (int x = 0; x < grid.size(); x++) {
      for (int y = 0; y < grid.get(x).size(); y++) {
        Hexagon hex = grid.get(x).get(y);
        if (hex != null && !visited[x][y] && hex.getHexTile() != null) {
          var environments = hex.getHexTile().getEnvironments();
          
          if (environments.values().contains(environment)) {
            int chainLength = exploreEnvironment(hex.getQ(), hex.getR(), environment, visited);
            maxChainLength = Math.max(maxChainLength, chainLength);
          }
        }
      }
    }

    return maxChainLength;
  }

  private static final Direction[] DIRECTIONS = { Direction.NE, Direction.E, Direction.SE, Direction.SW, Direction.W,
      Direction.NW };

  /**
   * Explores the grid to find contiguous hexagons with the specified environment
   * type, starting from a given hexagon.
   *
   * @param q           the q-coordinate of the starting hexagon.
   * @param r           the r-coordinate of the starting hexagon.
   * @param environment the environment to explore for.
   * @param visited     a 2D boolean array to track visited hexagons.
   * @return the size of the connected group of hexagons containing the specified
   *         environment.
   */
  public int exploreEnvironment(int q, int r, Environment environment, boolean[][] visited) {
    if (Math.abs(q) > radius || Math.abs(r) > radius || Math.abs(q + r) > radius) {
      return 0;
    }
    int x = -1;
    int y = -1;

    int nx = 0;
    for (List<Hexagon> tmp : grid) {
      int ny = 0;
      for (Hexagon tmp2 : tmp) {
        if ((tmp2.getQ() == q) && (tmp2.getR() == r)) {
          x = nx;
          y = ny;
        }
        ny++;
      }
      nx++;
    }

    if (x == -1 || y == -1) {
      return 0;
    }

    if (visited[x][y]) {
      return 0;
    }

    Hexagon hex = getHexagon(q, r);
    var environments2 = hex.getHexTile().getEnvironments();
    if (hex == null || hex.getHexTile() == null || !environments2.values().contains(environment)) {
      return 0;
    }
    visited[x][y] = true;

    var environments = hex.getHexTile().getEnvironments();
    int size = 1;
    for (Direction elem : DIRECTIONS) {
      if (environments.get(elem) == environment) {
        switch (elem) {
        case Direction.NE:
          if (getHexagon(q + 1, r - 1).getHexTile() != null) {
            if (getHexagon(q + 1, r - 1).getHexTile().getEnvironments().get(getOppositeDirection(elem))
                .equals(environment)) {
              size += exploreEnvironment(q + 1, r - 1, environment, visited);
            }
          }

        case Direction.E:
          if (getHexagon(q + 1, r).getHexTile() != null) {
            if (getHexagon(q + 1, r).getHexTile().getEnvironments().get(getOppositeDirection(elem))
                .equals(environment)) {
              size += exploreEnvironment(q + 1, r, environment, visited);
            }
          }

        case Direction.SE:
          if (getHexagon(q, r + 1).getHexTile() != null) {
            if (getHexagon(q, r + 1).getHexTile().getEnvironments().get(getOppositeDirection(elem))
                .equals(environment)) {
              size += exploreEnvironment(q, r + 1, environment, visited);
            }
          }

        case Direction.SW:
          if (getHexagon(q - 1, r + 1).getHexTile() != null) {
            if (getHexagon(q - 1, r + 1).getHexTile().getEnvironments().get(getOppositeDirection(elem))
                .equals(environment)) {
              size += exploreEnvironment(q - 1, r + 1, environment, visited);
            }
          }

        case Direction.W:
          if (getHexagon(q - 1, r).getHexTile() != null) {
            if (getHexagon(q - 1, r).getHexTile().getEnvironments().get(getOppositeDirection(elem))
                .equals(environment)) {
              size += exploreEnvironment(q - 1, r, environment, visited);
            }
          }

        case Direction.NW:
          if (getHexagon(q, r - 1).getHexTile() != null) {
            if (getHexagon(q, r - 1).getHexTile().getEnvironments().get(getOppositeDirection(elem))
                .equals(environment)) {
              size += exploreEnvironment(q, r - 1, environment, visited);
            }
          }
        }
      }

    }

    return size;
  }

  /**
   * Retrieves the entire grid of hexagons in the current HexGrid.
   *
   * @return a 2D ArrayList of Hexagon objects representing the grid.
   */
  public ArrayList<ArrayList<Hexagon>> getGrid() {
    return grid;
  }

  /**
   * Retrieves the current radius of the HexGrid.
   *
   * @return the radius of the grid.
   */
  public int getRadius() {
    return radius;
  }

  /**
   * Rotates the environments of the provided HexTile by shifting their directions
   * clockwise.
   *
   * @param hextile the HexTile whose environments will be rotated.
   * @throws IllegalArgumentException if the provided HexTile is null.
   */
  public void rotation(HexTile hextile) {
    Objects.requireNonNull(hextile);
    Map<Direction, Environment> environments = hextile.getEnvironments();
    Map<Direction, Environment> rotatedEnvironments = new HashMap<>();
    rotatedEnvironments.put(Direction.NE, environments.get(Direction.NW));
    rotatedEnvironments.put(Direction.E, environments.get(Direction.NE));
    rotatedEnvironments.put(Direction.SE, environments.get(Direction.E));
    rotatedEnvironments.put(Direction.SW, environments.get(Direction.SE));
    rotatedEnvironments.put(Direction.W, environments.get(Direction.SW));
    rotatedEnvironments.put(Direction.NW, environments.get(Direction.W));
    environments.clear();
    environments.putAll(rotatedEnvironments);
  }

  /**
   * Converts the current HexGrid into a string representation for debugging or
   * display purposes.
   *
   * @return a string describing the HexGrid, including the radius and hexagon
   *         details.
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("HexGrid (radius=").append(radius).append("):\n");

    for (int r = -radius; r <= radius; r++) {
      for (int q = Math.max(-radius, -r - radius); q <= Math.min(radius, -r + radius); q++) {
        Hexagon hexagon = getHexagon(q, r); 
        sb.append("Hexagon at [q=").append(q).append(", r=").append(r).append("]: ");
        if (hexagon.getHexTile() != null) {
          sb.append(hexagon.getHexTile().toString());
        } else {
          sb.append("Empty");
        }
        sb.append("\n");
      }
    }

    return sb.toString();
  }

}
