package fr.uge.project.cascadia;

import java.util.Objects;

/**
 * Represents a score card in the Cascadia game.
 *
 * @param name The name of the score card (e.g., "Family Version", "Intermediate Version").
 *             Describes the type or mode of the game that the scorecard represents.
 * @param id   The identifier for the scorecard. Use `1` for Family Version and `2` for Intermediate Version.
 *             Helps to distinguish between different versions of the scorecard.
 */
public record ScoreCard(String name, int id) {
  
  /**
   * Constructs a new scorecard with a name and identifier.
   * 
   * @param name the name of the scorecard (e.g., "Family Version", "Intermediate Version")
   * @param id the identifier for the scorecard (1 for Family, 2 for Intermediate)
   * @throws NullPointerException if the name is null
   * @throws IllegalArgumentException if the id is less than 0
   */
  public ScoreCard {
    Objects.requireNonNull(name, "name is null");
    if (id < 0) {
      throw new IllegalArgumentException("id < 0");
    }
  }
  
  // Generates the "Family Version" scorecard.
  private String familyVersion() {
    var builder = new StringBuilder();
    builder.append("Carte de Score : ").append(name).append("\n");
    builder.append("-".repeat(67)).append("|").append("\n");
    builder.append("Marquez des points pour chaque groupe d’animaux de la même espèce, |\n")
        .append("en fonction de sa taille. La forme du groupe n’importe pas.        |\n");
    builder.append("-".repeat(67)).append("|").append("\n");
    builder.append("|Taille du groupe |      Points    |\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 1               |      = 2 points|\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 2               |      = 5 points|\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 3+              |      = 9 points|\n");
    builder.append("|----------------------------------|\n");
    return builder.toString();
  }
  
  //Generates the "Intermediate Version" scorecard.
  private String intermediateVersion() {
    var builder = new StringBuilder();
    builder.append("Carte de Score : ").append(name).append("\n");
    builder.append("-".repeat(67)).append("\n");
    builder.append("Marquez des points pour chaque groupe d’animaux de la même espèce,\n")
        .append("en fonction de sa taille. La forme du groupe n’importe pas.\n");
    builder.append("-".repeat(67)).append("\n");
    builder.append("|Taille du groupe |      Points    |\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 1               |      = 0 points|\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 2               |      = 5 points|\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 3               |      = 8 points|\n");
    builder.append("|----------------------------------|\n");
    builder.append("| 4+              |     = 12 points|\n");
    builder.append("|----------------------------------|\n");
    return builder.toString();
  }

  /**
   * Returns the formatted string representation of the scorecard.
   * If the identifier (`id`) corresponds to a specific version, it generates the scoring rules.
   * Otherwise, it returns a message indicating that the scorecard does not exist.
   * 
   * @return the string representation of the scorecard
   */
  @Override
  public String toString() {
    if (id == 1) {
      return familyVersion();
    }
    if (id == 2) {
      return intermediateVersion();
    }
    return "Cette carte n'existe pas : [" + name + " : " + id + "]";
  }
}
