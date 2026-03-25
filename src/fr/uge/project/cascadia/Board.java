package fr.uge.project.cascadia;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a game board for each player, containing methods for managing tiles
 * and calculating scores based on the player's board configuration.
 */
public class Board {
  private final ArrayList<ArrayList<Tile>> grid; // Game board represented as a grid
  private int rows;
  private int cols;

  /**
   * Constructs a new Board with the specified number of rows and columns.
   *
   * @param rows the number of rows in the board, must be non-negative
   * @param cols the number of columns in the board, must be non-negative
   * @throws IllegalArgumentException if rows or columns are negative
   */
  public Board(int rows, int cols) {
    if (rows < 0 || cols < 0) {
      throw new IllegalArgumentException("rows < 0 ou cols < 0");
    }

    this.rows = rows;
    this.cols = cols;
    grid = new ArrayList<>();

    for (int i = 0; i < rows; i++) {
      ArrayList<Tile> row = new ArrayList<>();
      for (int j = 0; j < cols; j++) {
        row.add(null);
      }
      grid.add(row);
    }
  }

  /**
   * Gets the grid representing the board.
   *
   * @return the grid of tiles
   */
  public ArrayList<ArrayList<Tile>> getGrid() {
    return grid;
  }

  /**
   * Gets the number of rows in the board.
   *
   * @return the number of rows
   */
  public int getRows() {
    return rows;
  }

  /**
   * Sets the number of rows in the board.
   *
   * @param rows the new number of rows
   */
  public void setRows(int rows) {
    this.rows = rows;
  }

  /**
   * Gets the number of columns in the board.
   *
   * @return the number of columns
   */
  public int getCols() {
    return cols;
  }

  /**
   * Sets the number of columns in the board.
   *
   * @param cols the new number of columns
   */
  public void setCols(int cols) {
    this.cols = cols;
  }

  /**
   * Calculates the longest contiguous chain of a specified environment type on the board.
   *
   * @param environment the environment type to search for
   * @return the length of the longest chain
   * @throws IllegalArgumentException if the environment is null or empty
   */
  public int mostLongerEnvironment(Environment environment) {
    Objects.requireNonNull(environment);
    int maxChainLength = 0;
    boolean[][] visited = new boolean[rows][cols];

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < cols; j++) {
        if (!visited[i][j] && grid.get(i).get(j) != null) {
          if (grid.get(i).get(j).getEnvironment().equals(environment)) {
            int chainLength = exploreChain(i, j, environment, visited);
            maxChainLength = Math.max(maxChainLength, chainLength);
          }
        }
      }
    }
    return maxChainLength;
  }

  /**
   * Finds groups of contiguous tiles containing a specific animal.
   *
   * @param animal the animal to search for
   * @return a list of the sizes of contiguous groups of tiles containing the specified animal
   * @throws IllegalArgumentException if the animal is null or empty
   */
  public List<Integer> animalGroups(Animals animal) {
    Objects.requireNonNull(animal);
    List<Integer> listAnimalGroups = new ArrayList<>();
    boolean[][] visited = new boolean[rows][cols];

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < cols; j++) {
        if (!visited[i][j] && grid.get(i).get(j) != null) {
          if (grid.get(i).get(j).getAnimals().size() == 1 && grid.get(i).get(j).getAnimals().get(0).equals(animal)) {
            int chainLength = exploreAnimalChain(i, j, animal, visited);
            listAnimalGroups.add(chainLength);
          }
        }
      }
    }
    return listAnimalGroups;
  }

  /**
   * Explores a contiguous chain of tiles with the specified environment type starting
   * from a given tile.
   *
   * @param row       the starting row index
   * @param col       the starting column index
   * @param environment the environment type to search for
   * @param visited   a matrix indicating which tiles have already been visited
   * @return the length of the chain
   */
  private int exploreChain(int row, int col, Environment environment, boolean[][] visited) {
    Objects.requireNonNull(environment);
    if (row < 0 || col < 0 || row >= rows || col >= cols)
      return 0;
    Tile tile = grid.get(row).get(col);
    if (visited[row][col] || tile == null || !tile.getEnvironment().equals(environment))
      return 0;

    visited[row][col] = true;
    int length = 1;
    length += exploreChain(row - 1, col, environment, visited);
    length += exploreChain(row + 1, col, environment, visited);
    length += exploreChain(row, col - 1, environment, visited);
    length += exploreChain(row, col + 1, environment, visited);

    return length;
  }

  /**
   * Explores a contiguous chain of tiles containing a specific animal starting
   * from a given tile.
   *
   * @param row       the starting row index
   * @param col       the starting column index
   * @param animal    the animal to search for
   * @param visited   a matrix indicating which tiles have already been visited
   * @return the length of the chain
   */
  private int exploreAnimalChain(int row, int col, Animals animal, boolean[][] visited) {
    if (row < 0 || col < 0 || row >= rows || col >= cols) {
      return 0;
    }
    Tile tile = grid.get(row).get(col);
    if (visited[row][col] || tile == null || tile.getAnimals().size() != 1
        || !tile.getAnimals().get(0).equals(animal)) {
      return 0;
    }

    visited[row][col] = true;
    int length = 1;
    length += exploreAnimalChain(row - 1, col, animal, visited);
    length += exploreAnimalChain(row + 1, col, animal, visited);
    length += exploreAnimalChain(row, col - 1, animal, visited);
    length += exploreAnimalChain(row, col + 1, animal, visited);

    return length;
  }

  /**
   * Converts the board into a string representation. *
   * <p>
   * Example output for a 2x2 board:
   * </p>
   * 
   * <pre>
   * +----------+----------+
   * |    Fo:De |          |
   * |          |          |
   * +----------+----------+
   * |          |          |
   * |          |          |
   * +----------+----------+
   * </pre>
   * 
   * 
   * @return the string representation of the board
   */
  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < rows; i++) {
      builder.append("+----------".repeat(cols)).append("+\n");
      builder.append("|");
      for (int j = 0; j < cols; j++) {
        Tile tile = grid.get(i).get(j);
        if (tile != null) {
          if (tile.getAnimals().size() == 1) {
            builder.append("    ").append(tile).append(" |");
          } else {
            builder.append(" ").append(tile).append(" |");
          }
        } else {
          builder.append("          |");
        }
      }
      builder.append("\n");
      builder.append("|");
      for (int j = 0; j < cols; j++) {
        builder.append("          |");
      }
      builder.append("\n");
    }
    builder.append("+----------".repeat(cols)).append("+\n");
    return builder.toString();
  }

}
