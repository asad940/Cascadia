package fr.uge.project.cascadia;

/**
 * Represents a Nature Token in the game.
 * Each Nature Token is visually represented by a tree emoji 🌲.
 */

public record NatureToken() {
  
  @Override
  public String toString() {
    return "🌲";
  }

}
