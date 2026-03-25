package fr.uge.project.graphic;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
import java.awt.AlphaComposite;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import com.github.forax.zen.ApplicationContext;

import fr.uge.project.cascadia.Animals;
import fr.uge.project.cascadia.Board;
import fr.uge.project.cascadia.Environment;
import fr.uge.project.cascadia.GameBoardShared;
import fr.uge.project.cascadia.Pair;
import fr.uge.project.cascadia.Player;
import fr.uge.project.cascadia.Tile;
import fr.uge.project.hexagon.Direction;
import fr.uge.project.hexagon.HexGrid;
import fr.uge.project.hexagon.HexTile;
import fr.uge.project.hexagon.Hexagon;
import fr.uge.project.hexagon.SharedGameBoard;
import fr.uge.project.main.Main;

/**
 * A record that takes as parameters a game board (`Board`), a shared game board
 * (`GameBoardShared`), and an integer defining the size of the displayed cells.
 * This record is specifically used in the graphical version of the game. It
 * includes all the display functions for the game using the Zen library,
 * ranging from tiles to the game board, as well as pairs, the turn counter, and
 * the selected scoring card. This record ensures that all necessary error
 * messages are displayed to guide the user, providing an intuitive and
 * user-friendly interface.
 *
 * @param board     The player's personal game board, which contains tiles and
 *                  animals managed by the player.
 * @param gameBoard The shared game board used by both players, which manages
 *                  the common elements, such as shared tiles, animals, and
 *                  scorecards.
 * @param cellSize  The size of each cell in the graphical representation, in
 *                  pixels. This parameter determines the scaling of tiles,
 *                  animals, and other components on the screen.
 */
public record SimpleGameView(Board board, GameBoardShared gameBoard, int cellSize, HexGrid hexGrid,
    SharedGameBoard sharedGameBoard, Player player) {

  /**
   * Constructs a SimpleGameView instance.
   * 
   * @param board     the player's board
   * @param gameBoard the shared game board
   * @param cellSize  the size of each cell in pixels
   * @throws NullPointerException     if board or gameBoard is null
   * @throws IllegalArgumentException if cellSize is less than or equal to 0
   */
  public SimpleGameView {
    Objects.requireNonNull(board);
    Objects.requireNonNull(gameBoard);
    Objects.requireNonNull(hexGrid);
    Objects.requireNonNull(sharedGameBoard);
    Objects.requireNonNull(player);
    if (cellSize <= 0) {
      throw new IllegalArgumentException("Cell size must be greater than 0");
    }
  }

  /**
   * Displays the game wallpaper as a full background image.
   * 
   * <p>
   * This method attempts to load an image from the relative path
   * "image/affiche3.png" and scales it to fit the entire width and height of the
   * window.
   * 
   * @param graphics the graphics context for rendering
   * @param width    the width of the game area
   * @param height   the height of the game area
   * @throws NullPointerException  if graphics is null
   * @throws IllegalStateException if the image cannot be loaded
   */
  private void wallpaper(Graphics2D graphics, int width, int height) {
    Objects.requireNonNull(graphics);
    String imageName = "wallpaper.png"; // Nom de l'image
    try (InputStream input = getClass().getResourceAsStream("/image/" + imageName)) {
      if (input == null) {
        System.err.println("Erreur : L'image '" + imageName + "' est introuvable dans le dossier 'images/'.");
        System.exit(1);
      }
      BufferedImage image = ImageIO.read(input);
      if (image != null) {
        graphics.drawImage(image, 0, 0, width, height, null);
      } else {
        System.err.println("Erreur : L'image '" + imageName + "' n'a pas pu être lue correctement.");
        System.exit(1);
      }
    } catch (IOException e) {
      System.err.println("Erreur lors de la lecture de l'image '" + imageName + "'.");
      e.printStackTrace();
      System.exit(1);
    }
  }

  /**
   * Displays an introductory background image Quadtree.
   *
   * @param graphics the graphics context for rendering
   * @param width    the width of the screen
   * @param height   the height of the screen
   */
  private void intro(Graphics2D graphics, int width, int height) {
    Objects.requireNonNull(graphics);
    String imageName = "intro2_g_resized.png";
    try (InputStream input = getClass().getResourceAsStream("/image/" + imageName)) {
      if (input == null) {
        System.err.println("Erreur : L'image '" + imageName + "' est introuvable dans le dossier 'images/'.");
        System.exit(1);
      }
      BufferedImage image = ImageIO.read(input);
      if (image != null) {
        graphics.drawImage(image, 0, 0, width, height, null);
      } else {
        System.err.println("Erreur : L'image '" + imageName + "' n'a pas pu être lue correctement.");
        System.exit(1);
      }
    } catch (IOException e) {
      System.err.println("Erreur lors de la lecture de l'image '" + imageName + "'.");
      e.printStackTrace();
      System.exit(1);
    }
  }

  /**
   * Displays an introductory background image.
   *
   * @param graphics the graphics context for rendering
   * @param width    the width of the screen
   * @param height   the height of the screen
   */
  private void intro2(Graphics2D graphics, int width, int height) {
    Objects.requireNonNull(graphics);
    String imageName = "intro2.png";
    try (InputStream input = getClass().getResourceAsStream("/image/" + imageName)) {
      if (input == null) {
        System.err.println("Erreur : L'image '" + imageName + "' est introuvable dans le dossier 'images/'.");
        System.exit(1);
      }
      BufferedImage image = ImageIO.read(input);
      if (image != null) {
        graphics.drawImage(image, 0, 0, width, height, null);
      } else {
        System.err.println("Erreur : L'image '" + imageName + "' n'a pas pu être lue correctement.");
        System.exit(1);
      }
    } catch (IOException e) {
      System.err.println("Erreur lors de la lecture de l'image '" + imageName + "'.");
      e.printStackTrace();
      System.exit(1);
    }

  }

  /**
   * Displays a message prompting the user to press "Space" to continue,
   * overlaying it on a semi-transparent rectangle at the bottom of the screen.
   *
   * @param graphics the graphics context for rendering
   * @param width    the width of the screen
   * @param height   the height of the screen
   */
  private void messageForContinue(Graphics2D graphics, int width, int height) {
    Objects.requireNonNull(graphics);
    int rectHeight = 70;
    graphics.setColor(new Color(0, 0, 0, 180));
    graphics.fillRect(0, height - rectHeight - 10, width, rectHeight);
    graphics.setColor(Color.WHITE);
    drawWithPixelFont(graphics, 40);
    int textX = width / 2 - 300; 
    int textY = height - rectHeight / 2; 
    graphics.drawString("Appuyer sur Espace pour continuer", textX, textY);
  }

  /**
   * Draws a bird image at a specified position on the screen.
   *
   * @param graphics  the graphics context for rendering
   * @param width     the width to scale the image
   * @param height    the height to scale the image
   * @param imageName the name of the image file
   * @param x         the x-coordinate where the image will be drawn
   * @param y         the y-coordinate where the image will be drawn
   */
  private void drawBird(Graphics2D graphics, int width, int height, String imageName, int x, int y) {
    Objects.requireNonNull(graphics);
    try (InputStream input = getClass().getResourceAsStream("/image/" + imageName)) {
      if (input == null) {
        System.err.println("Erreur : L'image '" + imageName + "' est introuvable dans le dossier 'image/'.");
        System.exit(1);
      }
      BufferedImage image = ImageIO.read(input);
      if (image != null) {
        graphics.drawImage(image, x, y, width, height, null);
      } else {
        System.err.println("Erreur : L'image '" + imageName + "' n'a pas pu être lue correctement.");
        System.exit(1);
      }
    } catch (IOException e) {
      System.err.println("Erreur lors de la lecture de l'image '" + imageName + "'.");
      e.printStackTrace();
      System.exit(1);
    }
  }

  /**
   * Plays an introductory sound and waits for the user to press the Space key to
   * stop the sound.
   *
   * @param context the application context for handling user input
   */
  public static void playSound(ApplicationContext context) {
    Objects.requireNonNull(context);
    String soundName = "/sounds/musique1.wav"; 
    Clip audioClip = null;
    try (InputStream input = SimpleGameView.class.getResourceAsStream(soundName)) {
      if (input == null) {
        System.err.println("Erreur : Le son '" + soundName + "' est introuvable.");
        return;
      }
      try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(new BufferedInputStream(input))) {
        AudioFormat format = audioStream.getFormat();
        DataLine.Info info = new DataLine.Info(Clip.class, format);
        audioClip = (Clip) AudioSystem.getLine(info);
        audioClip.open(audioStream);
        audioClip.start();
        System.out.println("Lecture en cours... Appuyez sur Space pour arrêter.");
        SimpleGameController.waitForEnterGraphic(context);
      }
    } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
      System.out.println("Erreur lors de la lecture du fichier audio: " + e.getMessage());
    } finally {
      if (audioClip != null) {
        audioClip.stop();
        audioClip.close();
        System.out.println("Musique arrêtée.");
      }
    }
  }

  /**
   * Plays a background sound in a continuous loop.
   */
  public static void playSoundInLoop() {
    String soundName = "/sounds/musique2.wav";
    Clip[] audioClip = new Clip[1]; // Utilisation d'un tableau pour gérer la variable mutable
    try (InputStream input = Main.class.getResourceAsStream(soundName)) {
      if (input == null) {
        System.err.println("Erreur : Le son '" + soundName + "' est introuvable.");
        return;
      }
      try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(new BufferedInputStream(input))) {
        AudioFormat format = audioStream.getFormat();
        DataLine.Info info = new DataLine.Info(Clip.class, format);
        audioClip[0] = (Clip) AudioSystem.getLine(info);
        audioClip[0].open(audioStream);
        audioClip[0].loop(Clip.LOOP_CONTINUOUSLY);
        System.out.println("Lecture de la musique en arrière-plan...");
        // La musique continuera en boucle jusqu'à l'arrêt explicite de l'application
      }
    } catch (UnsupportedAudioFileException e) {
      System.out.println("Le fichier audio n'est pas pris en charge: " + e.getMessage());
    } catch (LineUnavailableException e) {
      System.out.println("La ligne audio n'est pas disponible: " + e.getMessage());
    } catch (IOException e) {
      System.out.println("Erreur d'entrée/sortie: " + e.getMessage());
    } finally {
      if (audioClip[0] != null) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
          audioClip[0].stop();
          audioClip[0].close();
          System.out.println("Musique en arrière-plan arrêtée.");
        }));
      }
    }
  }

  /**
   * Displays the family scoring card or intermediate scoring card in the
   * top-right corner of the game view.
   * 
   * <p>
   * This method loads the image "image/familiale.png" and positions it in the
   * top-right corner of the screen.
   * 
   * @param graphics the graphics context for rendering
   * @param width    the width of the game area
   * @param height   the height of the game area
   * @param idCard   id represents the identifier for the score card.`1` for
   *                 Family Version and `2` for Intermediate Version.
   * @throws NullPointerException  if graphics is null
   * @throws IllegalStateException if the image cannot be loaded
   */
  private void drawScoreCard(Graphics2D graphics, int width, int height, int idCard) {
    Objects.requireNonNull(graphics);
    String imageName = (idCard == 1) ? "familiale.png" : "intermediaire.png";
    try (InputStream input = SimpleGameView.class.getResourceAsStream("/image/" + imageName)) {
      BufferedImage image = ImageIO.read(input);
      if (image != null) {
        int imageWidth = image.getWidth();
        int x = width - imageWidth; 
        int y = 0; 
        graphics.drawImage(image, x, y, null);
      } else {
        System.err.println("Erreur : L'image n'a pas été lue correctement.");
      }
    } catch (IOException e) {
      System.err.println("Le chemin relatif vers le fichier n'existe pas.");
      e.printStackTrace();
      System.exit(1);
    }
  }

  /**
   * Displays the selected pairs (tile and animal) on the game board.
   * 
   * <p>
   * Each pair is represented graphically with its environment and associated
   * details. This method is used within {@code drawNormal} for rendering the game
   * state.
   * 
   * @param graphics the graphics context for rendering
   * @param width    the width of the game area
   * @param height   the height of the game area
   * @throws NullPointerException if graphics is null
   */
  private void drawSelectedPair(Graphics2D graphics, int width, int height) {
    Objects.requireNonNull(graphics);
    var selectedPair = gameBoard.getSelectPair();
    int startX = width - cellSize;
    int startY = height - (selectedPair.size() * cellSize); // calculate y of the first pair
    for (int i = 0; i < selectedPair.size(); i++) {
      var pair = selectedPair.get(i);
      if (pair != null) {
        int yPosition = startY + (i * cellSize);
        Color tileColor = colorTile((pair.getTile()).getEnvironment());
        graphics.setColor(tileColor);
        graphics.fillRect(startX, yPosition, cellSize, cellSize);
        graphics.setColor(Color.BLACK);
        graphics.drawRect(startX, yPosition, cellSize, cellSize);
        graphics.setColor(Color.BLACK);
        graphics.drawString(pair.getTile().getEnvironment().toString(), startX + 17, yPosition + 20);
        graphics.drawString(pair.getTile().getAnimals().toString(), startX + 20, yPosition + 40);
        drawAnimalSelectedPair(graphics, startX, yPosition, pair.getAnimal());
      }
    }
  }

  /**
   * Draws the animal associated with the selected tile.
   *
   * @param graphics the Graphics2D object used for rendering
   * @param startX   the X-coordinate of the drawing starting position
   * @param startY   the Y-coordinate of the drawing starting position
   * @param animal   the animal to be drawn
   */
  private void drawAnimalSelectedPair(Graphics2D graphics, int startX, int startY, Animals animal) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(animal);
    int circleRadius = 35 / 2 - 3;
    int circleX = startX + 25 - circleRadius;
    int circleY = startY + 65 - circleRadius;
    graphics.setColor(Color.BLACK);
    graphics.drawOval(circleX + 25, circleY - 5, circleRadius * 2, circleRadius * 2);
    Font originalFont = graphics.getFont();
    graphics.setFont(new Font("Arial", Font.BOLD, 15));
    graphics.drawString(animal.toString(), startX + 40, startY + 70);
    graphics.setFont(originalFont);

  }

  /**
   * Draws the selected hex pairs, consisting of a HexTile and an associated
   * animal, on the screen.
   *
   * @param graphics the Graphics2D object used for rendering
   * @param width    the width of the screen
   * @param height   the height of the screen
   * @param size     the size of each hex tile
   */
  private void drawSelectedHexPair(Graphics2D graphics, int width, int height, int size) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(graphics);
    var selectedPair = sharedGameBoard.getSelectPair();
    int startX = width - size;
    int startY = height / 2 - size + cellSize + size; // calculate y of the first pair
    for (int i = 0; i < 4; i++) {
      var pair = selectedPair.get(i);
      var hex = pair.tile();
      var animal = pair.animal();
      drawHexPair(graphics, startX, startY + ((2 * i) * size), size, hex, animal);
    }
  }

  /**
   * Colors each cell of the player's game board according to its environment.
   * 
   * <p>
   * This method is used within {@code drawNormal} to render the player's game
   * board, filling each tile with a color based on its environment and displaying
   * its details.
   * 
   * @param graphics the graphics context for rendering
   * @param rows     the number of rows in the game board
   * @param cols     the number of columns in the game board
   * @throws NullPointerException if graphics is null
   */
  private void colorGrid(Graphics2D graphics, int rows, int cols) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(graphics);
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        Tile tile = board.getGrid().get(row).get(col);
        if (tile != null) {
          Color tileColor = colorTile(tile.getEnvironment());
          graphics.setColor(tileColor);
          graphics.fillRect(col * cellSize, row * cellSize, cellSize, cellSize);
          graphics.setColor(Color.BLACK);
          graphics.drawRect(col * cellSize, row * cellSize, cellSize, cellSize);
          graphics.setColor(Color.BLACK);
          graphics.drawString(tile.getEnvironment().toString(), col * cellSize + 10, row * cellSize + 20);
          graphics.drawString(tile.getAnimals().toString(), col * cellSize + 10, row * cellSize + 40);
        }
      }
    }
  }

  /**
   * Choose the color of the tile
   * 
   * @param env the environment
   * @return tilColor the color of the tile
   */
  private Color colorTile(Environment env) {
    Objects.requireNonNull(env);
    Color tileColor;
    switch (env) {
    case Meadows -> tileColor = new Color(253, 253, 150);
    case Mountain -> tileColor = new Color(211, 211, 211); // Gris clair
    case River -> tileColor = new Color(65, 105, 225); // Bleu roi
    case Swamp -> tileColor = new Color(135, 206, 235); // Bleu ciel
    case Forest -> tileColor = new Color(0, 100, 0); // Vert sapin
    default -> tileColor = Color.LIGHT_GRAY;
    }
    return tileColor;
  }

  /**
   * Draws the game board along with the player's board, the player's name, and
   * the current turn number.
   * 
   * <p>
   * This method renders the graphical representation of the game, including grid
   * lines, tiles, selected pairs, and player information. It utilizes helper
   * methods such as {@code wallpaper}, {@code cardFamily},
   * {@code cardIntermediate}, {@code colorGrid}, {@code drawSelectedPair}, and
   * {@code informationPlayer}. used by "draw" to draw
   * 
   * @param graphics   the graphics context for rendering
   * @param width      the width of the game area
   * @param height     the height of the game area
   * @param name       the player's name
   * @param turnNumber the current turn number
   * @throws NullPointerException     if graphics or name is null
   * @throws IllegalArgumentException if turnNumber is less than 1
   */

  private void drawRectMode(Graphics2D graphics, int width, int height, String name, int turnNumber) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(name);
    if (turnNumber < 1) {
      throw new IllegalArgumentException("turnNumber must be more than 0");
    }
    graphics.setColor(Color.RED);
    graphics.drawRect(0, 0, width, height);
    graphics.setColor(Color.BLACK);
    wallpaper(graphics, width, height);
    drawScoreCard(graphics, width, height, gameBoard.getStartingScoreCard().getFirst().id());
    for (int i = 0; i <= board.getRows(); i++) {
      graphics.drawLine(0, i * cellSize, board.getCols() * cellSize, i * cellSize); 
    }
    for (int j = 0; j <= board.getCols(); j++) {
      graphics.drawLine(j * cellSize, 0, j * cellSize, board.getRows() * cellSize); 
    }
    colorGrid(graphics, board.getRows(), board.getCols());
    drawSelectedPair(graphics, width, height);
    informationPlayer(graphics, name, width, turnNumber, false);
  }

  /**
   * Draws the graphical interface for the Hexagonal Tile Mode.
   *
   * @param graphics   the Graphics2D object used for rendering
   * @param width      the width of the screen
   * @param height     the height of the screen
   * @param name       the name of the current player
   * @param turnNumber the current turn number
   * @throws NullPointerException     if graphics or name is null
   * @throws IllegalArgumentException if turnNumber is less than 1
   */
  private void drawHexagonMode(Graphics2D graphics, int width, int height, String name, int turnNumber) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(name);
    if (turnNumber < 1) {
      throw new IllegalArgumentException("turnNumber must be more than 0");
    }
    graphics.setColor(Color.RED);
    graphics.drawRect(0, 0, width, height);
    graphics.setColor(Color.BLACK);
    wallpaper(graphics, width, height);
    drawScoreCard(graphics, width, height, gameBoard.getStartingScoreCard().getFirst().id());
    drawHexgonExemple(graphics, 25, width, height - height + 300);
    drawGrid(graphics, width, height, hexGrid.getRadius(), 35);
    drawSelectedHexPair(graphics, width, height, 35);
    informationPlayer(graphics, name, width, turnNumber, true);
  }

  /**
   * Draws the hexagonal tile grid for the game.
   *
   * @param graphics the Graphics2D object for rendering
   * @param width    the width of the screen
   * @param height   the height of the screen
   * @param radius   the radius of the hexagonal grid
   * @param size     the size of each hexagon
   * @throws NullPointerException     if graphics is null
   * @throws IllegalArgumentException if radius or size is less than or equal to 0
   */
  private void drawGrid(Graphics2D graphics, int width, int height, int radius, int size) {
    Objects.requireNonNull(graphics, "Graphics2D cannot be null");

    double hexWidth = Math.sqrt(3) * size; 
    double hexHeight = 2 * size; 
    double rowHeight = 0.75 * hexHeight; 
    int centerX = width / 2;
    int centerY = height / 2;
    for (int r = -radius; r <= radius; r++) {
      for (int q = Math.max(-radius, -r - radius); q <= Math.min(radius, -r + radius); q++) {
        double x = centerX + q * hexWidth + (r * hexWidth / 2); 
        double y = centerY + r * rowHeight; 
        var hex = hexGrid.getHexagon(q, r);
        if (hex.getHexTile() == null) {
          drawHexagonEmpty(graphics, (int) x, (int) y, size);
        } else {
          drawHexagon(graphics, (int) x, (int) y, size, hex);
        }
      }
    }
  }

  /**
   * Draws an empty hexagon at the specified center coordinates.
   * 
   * @param graphics the Graphics2D context for rendering
   * @param centerX  the x-coordinate of the center of the hexagon
   * @param centerY  the y-coordinate of the center of the hexagon
   * @param size     the radius (distance from center to vertex) of the hexagon
   * @throws NullPointerException if graphics is null
   */
  private void drawHexagonEmpty(Graphics2D graphics, int centerX, int centerY, int size) {
    Objects.requireNonNull(graphics);
    int[] xPoints = new int[6];
    int[] yPoints = new int[6];

    for (int i = 0; i < 6; i++) {
      double angleDeg = 60 * i - 30;  
      double angleRad = Math.toRadians(angleDeg);
      xPoints[i] = (int) (centerX + size * Math.cos(angleRad));
      yPoints[i] = (int) (centerY + size * Math.sin(angleRad));
    }
    graphics.setColor(Color.BLACK);
    graphics.drawPolygon(xPoints, yPoints, 6);
  }

  /**
   * Draws an example hexagon with a specified color and environment label. This
   * can be used to display which color corresponds to which environment.
   * 
   * @param graphics    the Graphics2D context for rendering
   * @param centerX     the x-coordinate of the center of the hexagon
   * @param centerY     the y-coordinate of the center of the hexagon
   * @param size        the size of hexagon
   * @param color       the color to fill the hexagon
   * @param environment the environment label to display inside the hexagon
   * @throws NullPointerException if graphics, color, or environment is null
   */
  private void hexagonExemple(Graphics2D graphics, int centerX, int centerY, int size, Color color,
      Environment environment) {
    Objects.requireNonNull(environment);
    Objects.requireNonNull(graphics);
    int[] xPoints = new int[6];
    int[] yPoints = new int[6];
    for (int i = 0; i < 6; i++) {
      double angleDeg = 60 * i - 30; 
      double angleRad = Math.toRadians(angleDeg);
      xPoints[i] = (int) (centerX + size * Math.cos(angleRad));
      yPoints[i] = (int) (centerY + size * Math.sin(angleRad));
    }
    graphics.setColor(color);
    graphics.fillPolygon(xPoints, yPoints, 6);
    graphics.setColor(Color.BLACK);
    graphics.drawPolygon(xPoints, yPoints, 6);
    graphics.drawString(environment.toString(), centerX - 20, centerY);
  }

  /**
   * Draws all example hexagons for different environments to represent their
   * colors.
   *
   * @param graphics the Graphics2D context for rendering
   * @param size     the size of hexagon
   * @param width    the total width of the drawing area
   * @param height   the total height of the drawing area
   * @throws NullPointerException if graphics is null
   */
  private void drawHexgonExemple(Graphics2D graphics, int size, int width, int height) {
    hexagonExemple(graphics, width - size, height / 2 - size, size, colorTile(Environment.Meadows),
        Environment.Meadows);
    hexagonExemple(graphics, width - size, height / 2 - size + 2 * size, size, colorTile(Environment.Mountain),
        Environment.Mountain);
    hexagonExemple(graphics, width - size, height / 2 - size + 4 * size, size, colorTile(Environment.River),
        Environment.River);
    hexagonExemple(graphics, width - size, height / 2 - size + 6 * size, size, colorTile(Environment.Swamp),
        Environment.Swamp);
    hexagonExemple(graphics, width - size, height / 2 - size + 8 * size, size, colorTile(Environment.Forest),
        Environment.Forest);

  }

  /**
   * Draws a hexagon with colors for each environment and displays relevant
   * details.
   *
   * @param graphics the Graphics2D context for rendering
   * @param centerX  the x-coordinate of the hexagon's center
   * @param centerY  the y-coordinate of the hexagon's center
   * @param size     the size of the hexagon
   * @param hex      the Hexagon object containing tile and animal data
   * @throws NullPointerException if graphics or hex is null
   */
  public void drawHexagon(Graphics2D graphics, int centerX, int centerY, int size, Hexagon hex) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(hex);
    var environments = hex.getHexTile().getEnvironments();
    int[] xPoints = new int[6];
    int[] yPoints = new int[6];
    // Calculer les sommets de l'hexagone
    for (int i = 0; i < 6; i++) {
      double angleDeg = 60 * i - 30; // Angle pour chaque sommet 
      double angleRad = Math.toRadians(angleDeg);
      xPoints[i] = (int) (centerX + size * Math.cos(angleRad));
      yPoints[i] = (int) (centerY + size * Math.sin(angleRad));
    }
    Map<Environment, Color> environmentColors = Map.of(Environment.Meadows, colorTile(Environment.Meadows),
        Environment.Mountain, colorTile(Environment.Mountain), Environment.River, colorTile(Environment.River),
        Environment.Swamp, colorTile(Environment.Swamp), Environment.Forest, colorTile(Environment.Forest));
    // Colorier chaque face de l'hexagone
    Direction[] directions = Direction.values();
    for (int i = 0; i < 6; i++) {
      Direction direction = directions[i];
      Environment environment = environments.get(direction);
      if (environment != null) {
        Color color = environmentColors.get(environment);
        int[] zoneX = { centerX, xPoints[i], xPoints[(i + 1) % 6] };
        int[] zoneY = { centerY, yPoints[i], yPoints[(i + 1) % 6] };
        graphics.setColor(color);
        graphics.fillPolygon(zoneX, zoneY, 3);
      }
    }
    graphics.setColor(Color.BLACK);
    graphics.drawPolygon(xPoints, yPoints, 6);
    if (hex.getAnimal() == null) {
      var hexTile = hex.getHexTile();
      if (hexTile.getAnimals().size() == 3) {
        graphics.drawString(hexTile.toString(), centerX - 30, centerY + 5);
      } else if (hexTile.getAnimals().size() == 2) {
        graphics.drawString(hexTile.toString(), centerX - 20, centerY + 5);
      } else {
        graphics.drawString(hexTile.toString(), centerX - 9, centerY + 5);
      }
    } else {
      drawHexPairAnimal(graphics, centerX - 25, centerY, size, hex.getAnimal(), true);
    }
  }

  /**
   * Draws a pair consisting of a HexTile and an associated animal at specified
   * coordinates.
   *
   * @param graphics the Graphics2D context for rendering
   * @param centerX  the x-coordinate of the HexTile's center
   * @param centerY  the y-coordinate of the HexTile's center
   * @param size     the size of the HexTile
   * @param hexTile  the HexTile to be drawn
   * @param animal   the animal to be drawn near the HexTile
   */
  private void drawHexPair(Graphics2D graphics, int centerX, int centerY, int size, HexTile hexTile, Animals animal) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(hexTile);
    Objects.requireNonNull(animal);
    drawHexPairTile(graphics, centerX, centerY, size, hexTile);
    drawHexPairAnimal(graphics, centerX - 25, centerY + 20, size, animal, true);
  }

  /**
   * Draws a HexTile along with its associated animal as part of a HexPair.
   *
   * @param graphics the Graphics2D context for rendering
   * @param centerX  the x-coordinate of the hexagon's center
   * @param centerY  the y-coordinate of the hexagon's center
   * @param size     the size of the hexagon
   * @param hexPair  the HexPair containing the HexTile and its associated animal
   * @throws NullPointerException if graphics or hexPair is null
   */
  public void drawHexPairTile(Graphics2D graphics, int centerX, int centerY, int size, HexTile hexTile) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(hexTile);
    var environments = hexTile.getEnvironments();
    int[] xPoints = new int[6];
    int[] yPoints = new int[6];
    for (int i = 0; i < 6; i++) {
      double angleDeg = 60 * i - 30;
      double angleRad = Math.toRadians(angleDeg);
      xPoints[i] = (int) (centerX + size * Math.cos(angleRad));
      yPoints[i] = (int) (centerY + size * Math.sin(angleRad));
    }
    Map<Environment, Color> environmentColors = Map.of(Environment.Meadows, colorTile(Environment.Meadows),
        Environment.Mountain, colorTile(Environment.Mountain), Environment.River, colorTile(Environment.River),
        Environment.Swamp, colorTile(Environment.Swamp), Environment.Forest, colorTile(Environment.Forest));
    Direction[] directions = Direction.values();
    for (int i = 0; i < 6; i++) {
      Direction direction = directions[i];
      Environment environment = environments.get(direction);
      if (environment != null) {
        Color color = environmentColors.get(environment);
        int[] zoneX = { centerX, xPoints[i], xPoints[(i + 1) % 6] };
        int[] zoneY = { centerY, yPoints[i], yPoints[(i + 1) % 6] };
        graphics.setColor(color);
        graphics.fillPolygon(zoneX, zoneY, 3);
      }
    }
    graphics.setColor(Color.BLACK);
    graphics.drawPolygon(xPoints, yPoints, 6);
    if (hexTile.getAnimals().size() == 3) {
      graphics.drawString(hexTile.toString(), centerX - 30, centerY - 5);
    } else if (hexTile.getAnimals().size() == 2) {
      graphics.drawString(hexTile.toString(), centerX - 20, centerY - 5);
    } else {
      graphics.drawString(hexTile.toString(), centerX - 10, centerY - 5);
    }
  }

  /**
   * Draws the animal associated with a HexPair.
   *
   * @param graphics  the Graphics2D context for rendering
   * @param centerX   the x-coordinate of the animal's center or bounding box
   * @param centerY   the y-coordinate of the animal's center or bounding box
   * @param size      the size of hexagon
   * @param animal    the animal to draw
   * @param inHexagon if true, draw the animal inside a circle; otherwise, in a
   *                  rectangle
   * @throws NullPointerException if graphics or animal is null
   */
  public void drawHexPairAnimal(Graphics2D graphics, int centerX, int centerY, int size, Animals animal,
      boolean inHexagon) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(animal);
    Color tileColor;
    switch (animal) {
    case Bear -> {
      tileColor = new Color(101, 67, 33);
    }
    case Fish -> {
      tileColor = new Color(0, 0, 128);
    }
    case Fox -> {
      tileColor = new Color(255, 140, 0);
    }
    case Bird -> {
      tileColor = new Color(144, 238, 144);
    }
    case Deer -> {
      tileColor = new Color(170, 128, 84);
    }
    default -> {
      tileColor = Color.LIGHT_GRAY;
    }
    }
    if (!inHexagon) {
      graphics.setColor(tileColor);
      graphics.fillRect(centerX + 6, centerY - (size / 2), size, size / 2 + 10);
      graphics.setColor(Color.BLACK);
      graphics.drawRect(centerX + 6, centerY - (size / 2), size, size / 2 + 10);

    } else {
      int circleRadius = size / 2 - 3;
      int circleX = centerX - circleRadius;
      int circleY = centerY - circleRadius;
      graphics.setColor(tileColor);
      graphics.drawOval(circleX + 25, circleY - 5, circleRadius * 2, circleRadius * 2);
    }
    Font originalFont = graphics.getFont();
    graphics.setFont(new Font("Arial", Font.BOLD, 15));
    graphics.drawString(animal.toString(), centerX + 15, centerY + 5);
    graphics.setFont(originalFont);
  }

  /**
   * Draws the player's name, current turn number, and nature tokens if the game
   * is in hexagon mode.
   *
   * @param graphics   the Graphics2D context for rendering
   * @param name       the player's name
   * @param width      the width of the screen
   * @param turnNumber the current turn number
   * @param hexMode    true if the game is in hexagon mode, false otherwise
   * @throws NullPointerException     if graphics or name is null
   * @throws IllegalArgumentException if turnNumber is less than 0
   */
  private void informationPlayer(Graphics2D graphics, String name, int width, int turnNumber, boolean hexMode) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(name);
    if (turnNumber < 0) {
      throw new IllegalArgumentException("turnNumber must be more than 0");
    }
    Font originalFont = graphics.getFont();
    drawWithPixelFont(graphics, 15);
    graphics.setColor(Color.LIGHT_GRAY);
    graphics.drawRect(width - (cellSize * 2), 350, cellSize * 2, cellSize);
    graphics.fillRect(width - (cellSize * 2), 350, cellSize * 2, cellSize);
    graphics.setColor(Color.BLACK);
    graphics.drawString("TOUR N°: " + turnNumber, width - (cellSize * 2), 370);
    graphics.drawString("JOUEUR: " + name, width - (cellSize * 2), 390);
    if (hexMode) {
      graphics.drawString("NB DE JETON NATURE:", width - (cellSize * 2 - 2), 410);
    }
    graphics.setFont(originalFont);
    natureToken(graphics, width, player.getlistNatureToken().size());

  }

  // draw Nature Token
  private void natureToken(Graphics2D graphics, int width, int numberOfNatureToken) {
    for (int i = 0; i < numberOfNatureToken; i++) {
      graphics.setColor(Color.GREEN);
      graphics.drawString("1", width - (cellSize * 2) + (i * 20), 425);
    }

  }

  /**
   * Draws the selected pair (tile and animal) on the game board.
   * 
   * @param context the application context for rendering
   * @param x       the x-coordinate for drawing
   * @param y       the y-coordinate for drawing
   * @param pair    the pair to draw
   * @throws NullPointerException if context or pair is null
   */
  public void drawPair(ApplicationContext context, int x, int y, Pair pair) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(pair);

    context.renderFrame(graphics -> {
      drawTileDetails(graphics, pair, x, y);
      drawAnimalDetails(graphics, pair, x, y + cellSize / 2);
    });
  }

  /**
   * Draws only the tile part of a selected pair on the game board.
   * 
   * @param context the application context for rendering
   * @param x       the x-coordinate for drawing
   * @param y       the y-coordinate for drawing
   * @param pair    the pair whose tile is to be drawn
   * @throws NullPointerException if context or pair is null
   */
  public void drawPairTile(ApplicationContext context, int x, int y, Pair pair) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(pair);

    context.renderFrame(graphics -> {
      drawTileDetails(graphics, pair, x, y);
    });
  }

  /**
   * Draws only the animal part of a selected pair on the game board.
   * 
   * @param context the application context for rendering
   * @param x       the x-coordinate for drawing
   * @param y       the y-coordinate for drawing
   * @param pair    the pair whose animal is to be drawn
   * @throws NullPointerException if context or pair is null
   */
  public void drawPairAnimal(ApplicationContext context, int x, int y, Pair pair) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(pair);

    context.renderFrame(graphics -> {
      drawAnimalDetails(graphics, pair, x, y + cellSize / 2);
    });
  }

  /**
   * Draws the tile details of a selected pair on the game board.
   * 
   * <p>
   * This method is used by {@code drawPair} and {@code drawPairTile} to display
   * the tile's environment and associated animals. It fills the background with a
   * specific color based on the environment type.
   * 
   * @param graphics the graphics context for rendering
   * @param pair     the pair containing the tile to draw
   * @param x        the x-coordinate for drawing
   * @param y        the y-coordinate for drawing
   * @throws NullPointerException if graphics or pair is null
   */
  private void drawTileDetails(Graphics2D graphics, Pair pair, int x, int y) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(pair);
    Color tileColor = colorTile((pair.getTile()).getEnvironment());
    graphics.setColor(tileColor);
    graphics.fillRect(x, y, cellSize, cellSize / 2);
    graphics.setColor(Color.BLACK);
    graphics.drawRect(x, y, cellSize, cellSize / 2);
    graphics.drawString(pair.getTile().getEnvironment().toString(), x + 10, y + 20);
    graphics.drawString(pair.getTile().getAnimals().toString(), x + 10, y + 35);
  }

  /**
   * Draws the animal details of a selected pair on the game board.
   * 
   * <p>
   * This method is used by {@code drawPair} and {@code drawPairAnimal} to display
   * the animal associated with the tile. It fills the background with a specific
   * color based on the animal type.
   * 
   * @param graphics the graphics context for rendering
   * @param pair     the pair containing the animal to draw
   * @param x        the x-coordinate for drawing
   * @param y        the y-coordinate for drawing
   * @throws NullPointerException if graphics or pair is null
   */
  private void drawAnimalDetails(Graphics2D graphics, Pair pair, int x, int y) {
    Objects.requireNonNull(graphics);
    Objects.requireNonNull(pair);
    Color tileColor;
    switch (pair.getAnimal()) {
    case Bear -> tileColor = new Color(101, 67, 33);
    case Fish -> tileColor = new Color(0, 0, 128); 
    case Fox -> tileColor = new Color(255, 140, 0); 
    case Bird -> tileColor = new Color(144, 238, 144); 
    case Deer -> tileColor = new Color(170, 128, 84); 
    default -> tileColor = Color.LIGHT_GRAY;
    }
    graphics.setColor(tileColor);
    graphics.fillRect(x, y + 10, cellSize, (cellSize / 2));
    graphics.setColor(Color.BLACK);
    graphics.drawRect(x, y + 10, cellSize, (cellSize / 2));
    drawAnimalSelectedPair(graphics, x - 10, y - 30, pair.getAnimal());
  }

  /**
   * Draws "Yes" and "No" buttons on the screen.
   * 
   * @param context      the application context for rendering
   * @param yesX         the x-coordinate for the "Yes" button
   * @param buttonY      the y-coordinate for both buttons
   * @param buttonWidth  the width of each button
   * @param buttonHeight the height of each button
   * @param noX          the x-coordinate for the "No" button
   * @throws NullPointerException     if context is null
   * @throws IllegalArgumentException if any coordinate or dimension is negative
   */
  public void drawYesNoBoutton(ApplicationContext context, int yesX, int buttonY, int buttonWidth, int buttonHeight,
      int noX) {
    Objects.requireNonNull(context);
    if (yesX < 0 || noX < 0 || buttonY < 0 || buttonWidth < 0 || buttonHeight < 0) {
      throw new IllegalArgumentException("X and Y must be more than 0");
    }
    context.renderFrame(graphics -> {
      drawWithPixelFont(graphics, 18);
      Color vertPastel = new Color(152, 251, 152);
      graphics.setColor(vertPastel);
      graphics.fillRect(yesX, buttonY, buttonWidth, buttonHeight);
      graphics.setColor(Color.BLACK);
      graphics.drawRect(yesX, buttonY, buttonWidth, buttonHeight);
      graphics.drawString("Oui", yesX + 25, buttonY + 25);
      // Draw button "No"
      Color rougePastel = new Color(255, 182, 193);
      graphics.setColor(rougePastel);
      graphics.fillRect(noX, buttonY, buttonWidth, buttonHeight);
      graphics.setColor(Color.BLACK);
      graphics.drawRect(noX, buttonY, buttonWidth, buttonHeight);
      graphics.drawString("Non", noX + 25, buttonY + 25);
    });
  }

  /**
   * Sets the graphics context font to a pixelated style for rendering text. If
   * the pixel font is unavailable, it falls back to a default font.
   *
   * @param g2d      the Graphics2D context for rendering
   * @param fontSize the desired font size
   * @throws NullPointerException if g2d is null
   */
  public void drawWithPixelFont(Graphics2D g2d, float fontSize) {
    Objects.requireNonNull(g2d, "Graphics2D cannot be null");
    try (InputStream fontStream = getClass().getResourceAsStream("/text_style/PixelOperator-Bold.ttf")) {
      if (fontStream == null) {
        g2d.setFont(new Font("Arial", Font.PLAIN, 12)); 
      } else {
        Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(fontSize);
        g2d.setFont(pixelFont);
      }
    } catch (FontFormatException | IOException e) {
      e.printStackTrace();
      g2d.setFont(new Font("Arial", Font.PLAIN, 12)); 
    }
  }

  /**
   * Draws the menu for selecting the game mode with options for "Tile Square" and
   * "Tile Hexagonal."
   *
   * @param graphics the Graphics2D context for rendering
   * @param width    the width of the screen
   * @param height   the height of the screen
   * @throws NullPointerException if graphics is null
   */
  public void drawIntroChoiceMode(Graphics2D graphics, int width, int height) {
    Objects.requireNonNull(graphics);
    graphics.setColor(new Color(0, 0, 0, 180));
    int rectWidth = 400;
    int rectHeight = 200;
    int rectX = (width - rectWidth) / 2;
    int rectY = (height - rectHeight) / 2;
    graphics.fillRect(rectX, rectY, rectWidth, rectHeight);
    drawWithPixelFont(graphics, 20);
    graphics.setColor(Color.WHITE);
    String message = "Quel mode de jeu voulez-vous jouer ?";
    int textX = rectX + 30;
    int textY = rectY + 50;
    graphics.drawString(message, textX, textY);
    drawTileSquareButton(graphics, rectX + 50, rectY + 100);
    drawTileHexagonalButton(graphics, rectX + 50, rectY + 150);
  }

  // draw tile square button
  private static void drawTileSquareButton(Graphics2D graphics, int x, int y) {
    int buttonWidth = 170;
    int buttonHeight = 40;
    graphics.setColor(new Color(100, 149, 237));
    graphics.fillRect(x + 70, y, buttonWidth, buttonHeight);
    graphics.setColor(Color.BLACK);
    graphics.drawRect(x + 70, y, buttonWidth, buttonHeight);
    graphics.setColor(Color.WHITE);
    graphics.drawString("Tuile Carré", x + 90, y + 25);
  }

// draw tile hexagonal button
  private static void drawTileHexagonalButton(Graphics2D graphics, int x, int y) {
    int buttonWidth = 170;
    int buttonHeight = 40;
    graphics.setColor(new Color(50, 205, 50)); 
    graphics.fillRect(x + 70, y, buttonWidth, buttonHeight);
    graphics.setColor(Color.BLACK);
    graphics.drawRect(x + 70, y, buttonWidth, buttonHeight);
    graphics.setColor(Color.WHITE);
    graphics.drawString("Tuile Hexagonale", x + 80, y + 25); 
  }

  /**
   * Draws the game board, including the player's board, shared game board, and
   * additional details like player name and turn number. Used by draw in
   * SimpleGameController.
   * 
   * @param context    the application context for rendering
   * @param view       the game view to render
   * @param name       the player's name
   * @param turnNumber the current turn number
   * @param choiceMode the selected game mode (1 for rectangular tiles, 2 for
   *                   hexagonal tiles)
   * @throws NullPointerException     if context, view, or name is null
   * @throws IllegalArgumentException if turnNumber is negative
   */
  public static void drawNormal(ApplicationContext context, SimpleGameView view, String name, int turnNumber,
      int choiceMode) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(view);
    Objects.requireNonNull(name);
    if (turnNumber < 0) {
      throw new IllegalArgumentException("turnNumber must be more than 0");
    }
    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    if (choiceMode == 1) {
      context.renderFrame(graphics -> view.drawRectMode(graphics, width, height, name, turnNumber));
    } else {
      context.renderFrame(graphics -> view.drawHexagonMode(graphics, width, height, name, turnNumber));
    }

  }

  /**
   * Draws the introduction screen with an image and a message prompting the user
   * to continue.
   *
   * @param context the application context for rendering
   * @param view    the game view containing methods to draw the introduction
   *                image and message
   * @throws NullPointerException if context or view is null
   */
  public static void drawIntroMessage(ApplicationContext context, SimpleGameView view) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(view);

    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();

    for (float alpha = 0; alpha <= 1; alpha += 0.05) {
      final float currentAlpha = alpha;
      context.renderFrame(graphics -> {
        graphics.clearRect(0, 0, width, height);
        graphics.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1 - currentAlpha));
        view.intro(graphics, width, height);
        view.messageForContinue(graphics, width, height);

        graphics.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, currentAlpha));
        view.intro2(graphics, width, height);
        view.messageForContinue(graphics, width, height);
      });
      try {
        Thread.sleep(50);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new RuntimeException("Thread was interrupted", e);
      }
    }
    context.renderFrame(graphics -> {
      graphics.clearRect(0, 0, width, height);
      view.intro2(graphics, width, height);
      view.messageForContinue(graphics, width, height);
    });
  }

  /**
   * Draws the introduction screen with the game choice menu.
   *
   * @param context the application context for rendering
   * @param view    the game view containing methods to draw the introduction
   *                image and game choice menu
   * @throws NullPointerException if context or view is null
   */
  public static void drawIntroChoiceMode(ApplicationContext context, SimpleGameView view) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(view);

    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    context.renderFrame(graphics -> {
      view.intro2(graphics, width, height);
      view.drawIntroChoiceMode(graphics, width, height);
    });
  }

  /**
   * Renders a single frame of the bird animation, drawing the bird at its current
   * position and updating its position and frame for the next iteration.
   *
   * @param context      the application context for rendering
   * @param view         the game view used to draw additional elements like the
   *                     intro screen
   * @param screenWidth  the width of the screen
   * @param screenHeight the height of the screen
   * @param frames       an array of image file names representing the bird
   *                     animation frames
   * @param birdX        an array containing the current X-coordinate of the bird
   * @param birdY        the current Y-coordinate of the bird
   * @param currentFrame an array containing the index of the current animation
   *                     frame
   * @param birdWidth    the width of the bird image
   * @param birdHeight   the height of the bird image
   * @throws NullPointerException if context, view, or frames are null
   */
  private static void renderBirdFrame(ApplicationContext context, SimpleGameView view, int screenWidth,
      int screenHeight, String[] frames, int[] birdX, int birdY, int[] currentFrame, int birdWidth, int birdHeight) {
    context.renderFrame(graphics -> {
      graphics.clearRect(0, 0, screenWidth, screenHeight);
      view.intro2(graphics, screenWidth, screenHeight);
      view.drawBird((Graphics2D) graphics, birdWidth, birdHeight, frames[currentFrame[0]], birdX[0], birdY);
      birdX[0] += 5;
      if (birdX[0] > screenWidth) {
        birdX[0] = -birdWidth;
      }
      currentFrame[0] = (currentFrame[0] + 1) % frames.length;
    });
  }

  /**
   * Animates a bird flying across the screen, looping through a series of frames
   * to simulate movement. The animation runs for a fixed number of iterations.
   *
   * @param context the application context for rendering
   * @param view    the game view used to draw the intro screen and the bird
   * @throws NullPointerException if context or view is null
   */
  public static void drawBirdAnimation(ApplicationContext context, SimpleGameView view) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(view);
    var screenInfo = context.getScreenInfo();
    var screenWidth = screenInfo.width();
    var screenHeight = screenInfo.height();
    int birdWidth = 150;
    int birdHeight = 150;
    int birdXStart = (screenWidth / 2) - birdWidth;
    int birdY = (screenHeight / 2) - (birdHeight / 2) - 300;
    final int[] birdX = { birdXStart };
    String[] frames = new String[17];
    for (int i = 0; i < 17; i++) {
      frames[i] = "flipped_frame_" + i + ".png";
    }
    int[] currentFrame = { 0 };
    int maxIterations = 60;
    for (int iteration = 0; iteration < maxIterations; iteration++) {
      renderBirdFrame(context, view, screenWidth, screenHeight, frames, birdX, birdY, currentFrame, birdWidth,
          birdHeight);
      try {
        Thread.sleep(0);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
  }

}
