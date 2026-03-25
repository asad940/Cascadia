package fr.uge.project.cascadia;

/**
 * Enum representing animals in the game.
 * Each animal is associated with a corresponding emoji for visualization.
 */

public enum Animals {
  Bear, Bird, Fox, Deer,Fish;
  @Override
  public String toString() {
      return switch (this) {
          case Bear -> "BE";  
          case Bird -> "BI";  
          case Fox -> "FO";   
          case Deer -> "DE";  
          case Fish -> "FI";  
      };
  }

}
