package fr.uge.project.graphic;

/**
 * Represents a point in a two-dimensional coordinate system.
 * Typically used to facilitate the retrieval and usage of mouse clicks.
 * A point can also represent an invalid click with coordinates (-1, -1).
 * 
 * @param x the x-coordinate of the point
 * @param y the y-coordinate of the point
 */
public record Point(int x, int y) {
  
  public Point {
  
  }
}
