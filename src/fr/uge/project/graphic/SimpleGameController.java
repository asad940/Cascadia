package fr.uge.project.graphic;

import java.awt.Color;
import java.awt.Polygon;
import java.util.List;
import java.util.Objects;

import com.github.forax.zen.ApplicationContext;
import com.github.forax.zen.KeyboardEvent;
import com.github.forax.zen.PointerEvent;

import fr.uge.project.cascadia.Animals;
import fr.uge.project.cascadia.GameBoardShared;
import fr.uge.project.cascadia.Pair;
import fr.uge.project.cascadia.Player;
import fr.uge.project.hexagon.HexPair;
import fr.uge.project.hexagon.SharedGameBoard;

/**
 * Class that takes a `SimpleGameView` view and a `Player` as arguments. This
 * class has the same attributes as the `Player` class but is designed
 * specifically for graphical rendering. It frequently calls several functions
 * from the `Player` class and acts as a bridge between it and `SimpleGameView`.
 * It manages the movement of objects in the graphical interface by handling
 * mouse clicks within the Zen window.
 */
public class SimpleGameController {

  private final SimpleGameView view;
  private final Player player;

  /**
   * Constructs a SimpleGameController instance.
   * 
   * @param view   the view associated with the game
   * @param player the player whose turn is being controlled
   * @throws NullPointerException if view or player is null
   */
  public SimpleGameController(SimpleGameView view, Player player) {
    Objects.requireNonNull(view);
    Objects.requireNonNull(player);
    this.view = view;
    this.player = player;
  }

  /**
   * Gets the player associated with this controller.
   * 
   * @return the current player
   */
  public Player getPlayer() {
    return player;
  }

  /**
   * Gets the view associated with this controller.
   * 
   * @return the current view
   */
  public SimpleGameView getView() {
    return view;
  }

  /**
   * Manages a player's turn in the hexagonal tile game mode. Handles actions such
   * as selecting a pair, verifying nature tokens, placing tiles and animals, and
   * rotating tiles.
   * 
   * @param context    the application context for rendering and event handling
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (must be greater than 0)
   * @throws NullPointerException     if context is null
   * @throws IllegalArgumentException if turnNumber is less than 1
   */

  public void playerTurnHex(ApplicationContext context, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    if (choiceMode < 0) {
      throw new IllegalArgumentException("choiceMode must be more than 0");
    }
    draw(context, turnNumber, choiceMode);
    player.verify4AnimalHexPairs(view.sharedGameBoard());
    verify3AnimalHexPairs(context, view.sharedGameBoard(), turnNumber, choiceMode);
    player.verify4AnimalHexPairs(view.sharedGameBoard());
    draw(context, turnNumber, choiceMode);
    var resultNatureToken = verifyAndChoiceNatureToken(context, turnNumber, choiceMode);
    int indexHexPair;
    if (resultNatureToken) {
      indexHexPair = 4;
    } else {
      indexHexPair = ClickInSelectedHexPair(context, 35);
    }
    draw(context, turnNumber, choiceMode);
    drawHexTileSelected(context, indexHexPair, 35);
    drawHexAnimalSelected(context, indexHexPair, 35);
    ClickInSelectedHexTile(context, 35);
    verifyRotation(context, indexHexPair, turnNumber, choiceMode);
    verifyAndPlaceHexTile(context, indexHexPair, turnNumber, choiceMode);
    verifyClickOnHexAnimal(context, indexHexPair, turnNumber, 35, choiceMode);
    verifyAndPlaceHexAnimal(context, indexHexPair, turnNumber, resultNatureToken, choiceMode);
  }

  /**
   * Manages a player's turn in the rectangular tile game mode. Handles actions
   * such as selecting a pair, verifying moves, and placing tiles and animals.
   * 
   * @param context    the application context for rendering and event handling
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (must be greater than 0)
   * @throws NullPointerException     if context is null
   * @throws IllegalArgumentException if turnNumber is less than 1
   */
  public void playerTurnRect(ApplicationContext context, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    if (choiceMode < 0) {
      throw new IllegalArgumentException("choiceMode must be more than 0");
    }
    draw(context, turnNumber, choiceMode);
    player.verify4AnimalPairs(view.gameBoard());
    verify3AnimalPairs(context, view.gameBoard(), turnNumber, choiceMode);
    player.verify4AnimalPairs(view.gameBoard());
    draw(context, turnNumber, choiceMode);
    // Gestion des clics
    Point point = clickMouse(context);
    int indexTile = indexClickSelectedPair(context, point);
    indexTile = verifyClickIndexSelectedPair(context, indexTile, turnNumber, choiceMode);
    verifyClickOnTile(context, indexTile, turnNumber, choiceMode);
    verifyAndPlaceTile(context, indexTile, turnNumber, choiceMode);
    verifyClickOnAnimal(context, indexTile, turnNumber, choiceMode);
    verifyAndPlaceAnimal(context, indexTile, turnNumber, choiceMode);
  }

  /**
   * Draws the game board, including the player's board, shared game board, and
   * additional details like player name and turn number.
   *
   * @param context    the application context used for rendering
   * @param turnNumber the current turn number (must be greater than 0)
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} is null
   */
  private void draw(ApplicationContext context, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    SimpleGameView.drawNormal(context, view, player.getPlayerName(), turnNumber, choiceMode);
  }

  /**
   * Gets the x and y coordinates for drawing the selected pair on the screen.
   *
   * @param context   the application context for rendering
   * @param indexTile the index of the selected tile
   * @return a {@code Point} containing the x and y coordinates
   * @throws NullPointerException if context is null
   */
  private Point getXAndYForDrawSelectedPair(ApplicationContext context, int indexTile) {
    Objects.requireNonNull(context);

    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    int startX = width - view.cellSize();
    int startY = height - (view.gameBoard().getSelectPair().size() * view.cellSize());
    int yPosition = startY + (indexTile * view.cellSize());
    return new Point(startX, yPosition);
  }

  /**
   * Draws the tile of the selected pair on the screen.
   *
   * @param context   the application context for rendering
   * @param indexTile the index of the selected tile
   * @throws NullPointerException if context is null
   */
  private void drawTileSelected(ApplicationContext context, int indexTile) {
    Objects.requireNonNull(context);

    var point = getXAndYForDrawSelectedPair(context, indexTile);
    var pair = view.gameBoard().getSelectPair().get(indexTile);
    view.drawPair(context, point.x() - 2 * view.cellSize(), point.y(), pair);
  }

  /**
   * Draws the HexTile of the selected pair on the screen. This method retrieves
   * the HexTile associated with the selected index from the shared game board and
   * renders it on the screen.
   *
   * @param context   the application context for rendering
   * @param indexTile the index of the selected tile within the shared game
   *                  board's selected pairs
   * @param size      the size of the HexTile to be drawn
   * @throws NullPointerException      if {@code context} is null
   * @throws IndexOutOfBoundsException if {@code indexTile} is not a valid index
   *                                   in the selected pairs list
   */
  private void drawHexTileSelected(ApplicationContext context, int indexTile, int size) {
    Objects.requireNonNull(context);
    var pair = view.sharedGameBoard().getSelectPair().get(indexTile);
    var hexTile = pair.getTile();
    context.renderFrame(graphics -> view.drawHexPairTile(graphics, context.getScreenInfo().width() - 3 * size,
        context.getScreenInfo().height() / 2 - size + view.cellSize() + size + 2 * size, size, hexTile));

  }

  /**
   * Draws the animal of the selected HexTile pair on the screen.
   * 
   * @param context   the application context for rendering
   * @param indexTile the index of the selected tile within the shared game
   *                  board's selected pairs
   * @param size      the size of the HexTile
   * @throws NullPointerException      if {@code context} is null
   * @throws IndexOutOfBoundsException if {@code indexTile} is not a valid index
   *                                   in the selected pairs list
   */
  private void drawHexAnimalSelected(ApplicationContext context, int indexTile, int size) {
    Objects.requireNonNull(context);
    var pair = view.sharedGameBoard().getSelectPair().get(indexTile);
    var animal = pair.getAnimal();
    context.renderFrame(graphics -> view.drawHexPairAnimal(graphics, context.getScreenInfo().width() - 4 * size + 15,
        context.getScreenInfo().height() / 2 - size + view.cellSize() + size + 4 * size, size, animal, false));

  }

  /**
   * Draws only the animal of the selected pair on the screen.
   *
   * @param context   the application context for rendering
   * @param indexTile the index of the selected tile
   * @throws NullPointerException if context is null
   */
  private void drawTileAnimalSelected(ApplicationContext context, int indexTile) {
    Objects.requireNonNull(context);

    var point = getXAndYForDrawSelectedPair(context, indexTile);
    var pair = view.gameBoard().getSelectPair().get(indexTile);
    view.drawPairAnimal(context, point.x() - 2 * view.cellSize(), point.y(), pair);
  }

  /**
   * Displays a centered message on the screen.
   *
   * @param context the application context for rendering
   * @param message the message to display
   * @throws NullPointerException if context or message is null
   */
  private void writeMessage(ApplicationContext context, String message) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(message);
    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();

    int messageWidth = message.length() * 8 + 10;
    int messageHeight = view.cellSize() / 2;
    int startX = (width - messageWidth) / 2;
    int startY = (height - height + messageHeight);
    context.renderFrame(graphics -> {
      view.drawWithPixelFont(graphics, 18);
      graphics.setColor(new Color(0, 0, 0, 180));
      graphics.fillRect(startX, startY, messageWidth, messageHeight);
      graphics.drawRect(startX, startY, messageWidth, messageHeight);
      graphics.setColor(Color.WHITE);
      graphics.drawString(message, startX + 1, startY + messageHeight / 2 + 5);

    });
  }

  /**
   * Verifies if the user's click is within the bounds of the selected pairs. If
   * not, repeatedly asks the user to click again until valid.
   *
   * @param context    the application context for rendering
   * @param indexTile  the index of the tile initially clicked
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @return the validated index of the selected pair
   * @throws NullPointerException if context is null
   */
  private int verifyClickIndexSelectedPair(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    var verifyclickPair = indexTile;
    while (verifyclickPair == -1) {
      writeMessage(context, "VUILLEZ CLIQUER SUR UNE DES 4 PAIRES");

      Point anotherPoint = clickMouse(context);
      verifyclickPair = indexClickSelectedPair(context, anotherPoint);
    }
    draw(context, turnNumber, choiceMode);
    drawTileSelected(context, verifyclickPair);
    return verifyclickPair;
  }

  /**
   * Verifies if the click is on the Tile portion of the selected pair. Prompts
   * the user repeatedly until a valid click is made. used by playerTurnRect
   *
   * @param context    the application context for rendering
   * @param indexTile  the index of the selected tile
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if context is null
   */
  private void verifyClickOnTile(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);

    var pointForSelectedTile = getXAndYForDrawSelectedPair(context, indexTile);
    int clickX;
    int clickY;

    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR LA TUILE SELECTIONEE POUR LA PLACER");
      Point point = clickMouse(context);
      clickX = point.x();
      clickY = point.y();

    } while ((isClickInTile(clickX, clickY, pointForSelectedTile.x() - 2 * view.cellSize(), pointForSelectedTile.y(),
        view.cellSize(), view.cellSize() / 2)) == false);
    draw(context, turnNumber, choiceMode);
    drawTileSelected(context, indexTile);
  }

  /**
   * Verifies if the click is on the Animal portion of the selected pair. Prompts
   * the user repeatedly until a valid click is made. used by playerTurnRect
   *
   * @param context    the application context for rendering
   * @param indexTile  the index of the selected tile
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if context is null
   */
  private void verifyClickOnAnimal(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);

    var pointForSelectedTile = getXAndYForDrawSelectedPair(context, indexTile);
    int clickX;
    int clickY;
    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR LA ANIMAL SELECTIONEE POUR LA PLACER");
      Point point = clickMouse(context);
      clickX = point.x();
      clickY = point.y();

    } while ((isClickInTile(clickX, clickY, pointForSelectedTile.x() - 2 * view.cellSize(),
        (pointForSelectedTile.y() + view.cellSize() / 2) + 10, view.cellSize(), view.cellSize() / 2)) == false);
    draw(context, turnNumber, choiceMode);
    drawTileAnimalSelected(context, indexTile);
  }

  /**
   * Verifies if the click is on the Animal portion of the selected pair. Prompts
   * the user repeatedly until a valid click is made. used by playerTurnHex
   *
   * @param context    the application context for rendering
   * @param indexTile  the index of the selected tile
   * @param turnNumber the current turn number
   * @param size       the size of HexTile
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if context is null
   */
  private void verifyClickOnHexAnimal(ApplicationContext context, int indexTile, int turnNumber, int size,
      int choiceMode) {
    Objects.requireNonNull(context);
    int clickX;
    int clickY;
    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR LA ANIMAL SELECTIONEE POUR LA PLACER");
      Point point = clickMouse(context);
      clickX = point.x();
      clickY = point.y();

    } while ((isClickInTile(clickX, clickY, context.getScreenInfo().width() - 4 * size + 15 + 6,
        context.getScreenInfo().height() / 2 - size + view.cellSize() + size + 4 * size - (size / 2), size,
        size / 2 + 10)) == false);
    draw(context, turnNumber, choiceMode);
    drawHexAnimalSelected(context, indexTile, size);
  }

  /**
   * Checks if the given click coordinates are within the bounds of a rectangular
   * area.
   *
   * @param clickX     the x-coordinate of the click
   * @param clickY     the y-coordinate of the click
   * @param rectX      the x-coordinate of the top-left corner of the rectangle
   * @param rectY      the y-coordinate of the top-left corner of the rectangle
   * @param rectWidth  the width of the rectangle
   * @param rectHeight the height of the rectangle
   * @return {@code true} if the click is within the bounds of the rectangle,
   *         {@code false} otherwise
   * @throws IllegalArgumentException if any argument is less than 0
   */
  private boolean isClickInTile(int clickX, int clickY, int rectX, int rectY, int rectWidth, int rectHeight) {
    if (clickX < 0 || clickY < 0 || rectX < 0 || rectY < 0 || rectWidth < 0 || rectHeight < 0) {
      throw new IllegalArgumentException("arguments must be more than 0");
    }
    return clickX >= rectX && clickX <= rectX + rectWidth && clickY >= rectY && clickY <= rectY + rectHeight;
  }

  /**
   * Verifies if the coordinates of the user's click are within the grid. Prompts
   * until a valid grid cell is clicked.
   *
   * @param context the application context for rendering
   * @return a {@code Point} representing the validated grid cell
   * @throws NullPointerException if context is null
   */
  private Point verifyClickinGrid(ApplicationContext context) {
    Objects.requireNonNull(context);

    int clickX;
    int clickY;
    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR L'UNE DES CASE DE LA GRILLE ");
      Point point = clickMouse(context);
      clickX = point.x();
      clickY = point.y();
    } while ((isClickInGrid(clickX, clickY, player.getPlayerBoard().getRows(), player.getPlayerBoard().getCols(),
        view.cellSize())) == false);
    int indexRow = clickY / view.cellSize();
    int indexCol = clickX / view.cellSize();
    return new Point(indexRow, indexCol);

  }

  /**
   * Checks if the click coordinates are within the bounds of the game grid.
   * 
   * @param clickX   the x-coordinate of the click
   * @param clickY   the y-coordinate of the click
   * @param gridRows the number of rows in the grid
   * @param gridCols the number of columns in the grid
   * @param cellSize the size of each cell in the grid
   * @return {@code true} if the click is within the grid bounds, {@code false}
   *         otherwise
   * @throws IllegalArgumentException if any of the arguments are less than 0
   */
  private boolean isClickInGrid(int clickX, int clickY, int gridRows, int gridCols, int cellSize) {
    if (clickX < 0 || clickY < 0 || gridRows < 0 || gridCols < 0 || cellSize < 0) {
      throw new IllegalArgumentException("arguments must be more than 0");
    }
    int gridWidth = gridCols * cellSize; 
    int gridHeight = gridRows * cellSize; 
    return clickX >= 0 && clickX < gridWidth && clickY >= 0 && clickY < gridHeight;
  }

  /**
   * Verifies if the tile can be placed at the chosen grid position and places it.
   * Prompts the user to select a valid position if the placement fails. used by
   * playerTurnRect
   * 
   * @param context    the application context for rendering and input handling
   * @param indexTile  the index of the tile in the selected pair
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} is null
   */
  private void verifyAndPlaceTile(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    var pair = view.gameBoard().getSelectPair().get(indexTile);
    var tile = pair.getTile();
    boolean validPlacement = false;
    while (!validPlacement) {
      Point point = verifyClickinGrid(context);
      draw(context, turnNumber, choiceMode);
      drawTileSelected(context, indexTile);
      drawTileAnimalSelected(context, indexTile);
      try {
        player.placeTile(point.x(), point.y(), tile);
        validPlacement = true;
      } catch (IllegalArgumentException e) {
        writeMessage(context, "Placement invalide : " + e.getMessage());
        try {
          Thread.sleep(2000);
        } catch (InterruptedException ex) {
          Thread.currentThread().interrupt();
          System.err.println("Le délai a été interrompu.");
        }
        draw(context, turnNumber, choiceMode);
        drawTileSelected(context, indexTile);
        drawTileAnimalSelected(context, indexTile);
      }
    }
    draw(context, turnNumber, choiceMode);
    drawTileAnimalSelected(context, indexTile);
  }

  /**
   * Verifies if the HexTile can be placed at the chosen grid position and places
   * it. Prompts the user to select a valid position if the placement fails. used
   * by playerTurnHex
   * 
   * @param context    the application context for rendering and input handling
   * @param indexTile  the index of the tile in the selected pair
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} is null
   */
  private void verifyAndPlaceHexTile(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    var pair = view.sharedGameBoard().getSelectPair().get(indexTile);
    var tile = pair.getTile();
    boolean validPlacement = false;
    while (!validPlacement) {
      Point point = ClickInHexGrid(context, view.hexGrid().getRadius(), 35);
      draw(context, turnNumber, choiceMode);
      drawHexAnimalSelected(context, indexTile, 35);
      drawHexTileSelected(context, indexTile, 35);
      try {
        view.hexGrid().placeTile(point.x(), point.y(), tile);
        validPlacement = true;
      } catch (IllegalArgumentException e) {
        writeMessage(context, "Placement invalide : " + e.getMessage());
        try {
          Thread.sleep(2000);
        } catch (InterruptedException ex) {
          Thread.currentThread().interrupt();
          System.err.println("Le délai a été interrompu.");
        }
      }
    }
    draw(context, turnNumber, choiceMode);
    drawHexAnimalSelected(context, indexTile, 35);
  }

  /**
   * Verifies if the selected animal can be placed on the player's board. Prompts
   * the user for confirmation and attempts to place the animal if allowed. used
   * by playerTurnRect
   * 
   * @param context    the application context for rendering and input handling
   * @param indexTile  the index of the selected tile-animal pair
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} is null
   */
  private void verifyAndPlaceAnimal(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    var pair = view.gameBoard().getSelectPair().get(indexTile);
    var animal = pair.animal();
    if (player.verifyPlaceAnimal(animal)) {
      writeMessage(context, "Si vous souhaitez garder l'animal, appuyez sur le bouton OUI, sinon appuyez n'importe où");
      Point choicePoint = drawYesNoOptions(context);
      boolean decision = choicePoint != null && isYesClicked(choicePoint, context);

      if (decision) {
        draw(context, turnNumber, choiceMode);
        drawTileAnimalSelected(context, indexTile);
        PlaceAnimal(context, animal, indexTile, turnNumber, choiceMode);
      } else {
        view.gameBoard().addAllAnimals(animal);
      }
    } else {
      writeMessage(context,
          "il n'a aucune place disponible dans le plateau pour cet animal donc il est automatiquemnt remis dans le sac");
      view.gameBoard().addAllAnimals(animal);
    }
    view.gameBoard().updatePair(indexTile);
    draw(context, turnNumber, choiceMode);
  }

  /**
   * Verifies if the selected animal can be placed on the player's HexGrid.
   * Prompts the user for confirmation and attempts to place the animal if
   * allowed. used by playerTurnHex
   * 
   * @param context           the application context for rendering and input
   *                          handling
   * @param indexTile         the index of the selected tile-animal pair
   * @param turnNumber        the current turn number
   * @param resultNatureToken if player chose to use NatureToken the new pair are
   *                          delete
   * @param choiceMode        the chosen game mode (e.g., rectangular or hexagonal
   *                          tiles)
   * @throws NullPointerException if {@code context} is null
   */
  private void verifyAndPlaceHexAnimal(ApplicationContext context, int indexTile, int turnNumber,
      boolean resultNatureToken, int choiceMode) {
    Objects.requireNonNull(context);
    var pair = view.sharedGameBoard().getSelectPair().get(indexTile);
    var animal = pair.animal();
    if (player.verifyPlaceHexAnimal(animal)) {
      writeMessage(context, "Si vous souhaitez garder l'animal, appuyez sur le bouton OUI, sinon appuyez n'importe où");
      Point choicePoint = drawYesNoOptions(context); 
      boolean decision = choicePoint != null && isYesClicked(choicePoint, context); 
      if (decision) {
        draw(context, turnNumber, choiceMode);
        drawHexAnimalSelected(context, indexTile, 35);
        ;
        PlaceHexAnimal(context, animal, indexTile, turnNumber, choiceMode);
      } else {
        view.sharedGameBoard().addAllAnimals(animal);
      }
    } else {
      writeMessage(context,
          "il n'a aucune place disponible dans le plateau pour cet animal donc il est automatiquemnt remis dans le sac");
      view.sharedGameBoard().addAllAnimals(animal);
    }
    if (resultNatureToken) {
      view.sharedGameBoard().deleteSelectPair(indexTile);
    } else {
      view.sharedGameBoard().updatePair(indexTile);
    }
    draw(context, turnNumber, choiceMode);
    try {
      Thread.sleep(1000);
    } catch (InterruptedException ex) {
      Thread.currentThread().interrupt();
      System.err.println("Le délai a été interrompu.");
    }
  }

  /**
   * Attempts to place the animal at the selected grid position on the player's
   * board. Continues prompting the user until a valid placement is made. used by
   * verifyAndPlaceAnimal
   * 
   * @param context    the application context for rendering and input handling
   * @param animal     the animal to be placed
   * @param indexTile  the index of the selected tile-animal pair
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} or {@code animal} is null
   */
  private void PlaceAnimal(ApplicationContext context, Animals animal, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(animal);

    boolean validPlacement = false;
    while (!validPlacement) {
      Point point = verifyClickinGrid(context);
      draw(context, turnNumber, choiceMode);
      drawTileAnimalSelected(context, indexTile);
      try {
        player.placeAnimal(point.x(), point.y(), animal);
        validPlacement = true;
      } catch (IllegalArgumentException e) {
        writeMessage(context, "Placement invalide : " + e.getMessage());
        try {
          Thread.sleep(2000);
        } catch (InterruptedException ex) {
          Thread.currentThread().interrupt();
          System.err.println("Le délai a été interrompu.");
        }
        draw(context, turnNumber, choiceMode);
        drawTileAnimalSelected(context, indexTile);
      }
    }
  }

  /**
   * Attempts to place the animal at the selected HexGrid position on the player's
   * board. Continues prompting the user until a valid placement is made. used by
   * verifyAndPlaceHexAnimal
   * 
   * @param context    the application context for rendering and input handling
   * @param animal     the animal to be placed
   * @param indexTile  the index of the selected tile-animal pair
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} or {@code animal} is null
   */
  private void PlaceHexAnimal(ApplicationContext context, Animals animal, int indexTile, int turnNumber,
      int choiceMode) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(animal);
    Point validePoint = null;
    boolean validPlacement = false;
    while (!validPlacement) {
      var point = ClickInHexGrid(context, view.hexGrid().getRadius(), 35);
      draw(context, turnNumber, choiceMode);
      drawHexAnimalSelected(context, indexTile, 35);
      try {
        view.hexGrid().placeAnimal(point.x(), point.y(), animal);
        validPlacement = true;
        validePoint = new Point(point.x(), point.y());
      } catch (IllegalArgumentException e) {
        writeMessage(context, "Placement invalide : " + e.getMessage());
        try {
          Thread.sleep(2000);
        } catch (InterruptedException ex) {
          Thread.currentThread().interrupt();
          System.err.println("Le délai a été interrompu.");
        }
        draw(context, turnNumber, choiceMode);
        drawHexAnimalSelected(context, indexTile, 35);
      }
    }
    verifyAddNatureToken(validePoint);
  }

  /**
   * Verifies the conditions for awarding a nature token and adds one to the
   * player if valid.
   *
   * This method checks if the specified hexagon has an animal and if the
   * associated HexTile consists of only one type of environment. If both
   * conditions are met, a nature token is added to the player's inventory.
   *
   * @param point the grid coordinates (q, r) of the hexagon to verify
   * @throws NullPointerException if {@code point} is null
   */
  public void verifyAddNatureToken(Point point) {
    var hex = view.hexGrid().getHexagon(point.x(), point.y());
    if (hex.getAnimal() != null && hex.verifyOnlyEnvironment(hex.getHexTile())) {
      player.addNatureToken();
    }
  }

  /**
   * Waits for the user to click anywhere on the screen and returns the click
   * coordinates. Exits if the user presses the 'Q' key.
   * 
   * @param context the application context for handling events
   * @return a {@code Point} object representing the click coordinates, or (-1,
   *         -1) if 'Q' is pressed
   * @throws NullPointerException if {@code context} is null
   */
  private static Point clickMouse(ApplicationContext context) {
    Objects.requireNonNull(context);

    Point point = null;
    while (true) {
      var event = context.pollOrWaitEvent(10000); 
      if (event == null) {
        continue;
      }
      if (touchQ(event)) {
        return point; 
      }
      Point detectedPoint = touchClick(event);
      if (detectedPoint != null) {
        return detectedPoint; 
      }
    }
  }

  /**
   * Checks if the given event corresponds to a 'Q' key press. used by clickMouse
   * 
   * @param event the event to check
   * @return {@code true} if the event is a 'Q' key press, {@code false} otherwise
   * @throws NullPointerException if {@code event} is null
   */
  private static boolean touchQ(Object event) {
    Objects.requireNonNull(event);

    if (event instanceof KeyboardEvent ke) {
      if (ke.key() == KeyboardEvent.Key.Q) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if the given event corresponds to a pointer (mouse) click. used by
   * clickMouse
   * 
   * @param event the event to check
   * @return a {@code Point} object representing the click location, or
   *         {@code null} if no click is detected
   * @throws NullPointerException if {@code event} is null
   */
  private static Point touchClick(Object event) {
    Objects.requireNonNull(event);
    if (event instanceof PointerEvent pe && pe.action() == PointerEvent.Action.POINTER_DOWN) {
      var location = pe.location();
      return new Point(location.x(), location.y());
    }
    return null;
  }

  /**
   * Waits for the user to press the Space key in the graphical context.
   *
   * This method continuously polls for events and waits for a keyboard event
   * where the Space key is pressed. Once detected, it exits the loop.
   *
   * @param context the application context to poll events from
   * @throws NullPointerException if {@code context} is null
   */
  public static void waitForEnterGraphic(ApplicationContext context) {
    Objects.requireNonNull(context);
    while (true) {
      var event = context.pollOrWaitEvent(10000);
      if (event == null) {
        continue;
      }
      if (event instanceof KeyboardEvent ke) {
        if (ke.key() == KeyboardEvent.Key.SPACE) {
          break;
        }
      }
    }
  }
  

  /**
   * Determines which of the 4 tile-animal pairs on the board was clicked. used by
   * verifyClickIndexSelectedPair
   * 
   * @param context the application context for rendering and input handling
   * @param point   the click coordinates
   * @return the index of the clicked pair (0-3), or -1 if no pair was clicked
   * @throws NullPointerException if {@code context} or {@code point} is null
   */
  private int indexClickSelectedPair(ApplicationContext context, Point point) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(point);

    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    int startX = width - view.cellSize();
    int startY = height - (view.gameBoard().getSelectPair().size() * view.cellSize());

    for (int i = 0; i < view.gameBoard().getSelectPair().size(); i++) {
      int yPosition = startY + (i * view.cellSize());
      if (isClickWithinBounds(point.x(), point.y(), startX, yPosition, view.cellSize())) {
        var pair = view.gameBoard().getSelectPair().get(i);
        view.drawPair(context, startX - 2 * view.cellSize(), yPosition, pair);
        return i;
      }
    }
    return -1;
  }

  /**
   * Verifies if the click coordinates are within a rectangular area. used by
   * indexClickSelectedPair
   * 
   * @param x         the x-coordinate of the click
   * @param y         the y-coordinate of the click
   * @param startX    the x-coordinate of the top-left corner of the rectangle
   * @param yPosition the y-coordinate of the top-left corner of the rectangle
   * @param cellSize  the size of the rectangle
   * @return {@code true} if the click is within the rectangle, {@code false}
   *         otherwise
   * @throws IllegalArgumentException if any argument is less than 0
   */
  private boolean isClickWithinBounds(int x, int y, int startX, int yPosition, int cellSize) {
    if (x < 0 || y < 0 || startX < 0 || yPosition < 0 || cellSize < 0) {
      throw new IllegalArgumentException("arguments must be more than 0");
    }
    return x >= startX && x <= startX + cellSize && y >= yPosition && y <= yPosition + cellSize;
  }

  /**
   * Checks if three of the selected pairs have the same animal and prompts the
   * user to decide whether to replace them. used by playerTurnRect
   * 
   * @param context    the application context for rendering and input handling
   * @param gameBoard  the shared game board containing the pairs
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} or {@code gameBoard} is null
   */
  private void verify3AnimalPairs(ApplicationContext context, GameBoardShared gameBoard, int turnNumber,
      int choiceMode) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(gameBoard);
    List<Pair> pairs = gameBoard.getSelectPair();
    player.validatePairCount(pairs);
    if (gameBoard.areThreeAnimalsSame(pairs)) {
      writeMessage(context, "Trois animaux identiques trouvés. Voulez-vous les remettre dans le sac ?");
      Point choicePoint = drawYesNoOptions(context); 
      boolean decision = choicePoint != null && isYesClicked(choicePoint, context); 
                                                                                    
      if (decision) { 
        int differentAnimalIndex = gameBoard.getIndexDifferentFromTheThreeAnimals(pairs);
        for (int i = 0; i < pairs.size(); i++) {
          if (i != differentAnimalIndex) {
            gameBoard.discardPair(pairs.get(i));
          }
        }
        draw(context, turnNumber, choiceMode);
      }
    }
  }

  /**
   * Checks if three of the selected HexPair have the same animal and prompts the
   * user to decide whether to replace them. used by playerTurnHex
   * 
   * @param context    the application context for rendering and input handling
   * @param gameBoard  the shared game board containing the pairs
   * @param turnNumber the current turn number
   * @param choiceMode the chosen game mode (e.g., rectangular or hexagonal tiles)
   * @throws NullPointerException if {@code context} or {@code gameBoard} is null
   */
  private void verify3AnimalHexPairs(ApplicationContext context, SharedGameBoard sharedGameBoard, int turnNumber,
      int choiceMode) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(sharedGameBoard);
    var pairs = sharedGameBoard.getSelectPair();
    player.validateHexPairCount(pairs);
    if (sharedGameBoard.areThreeAnimalsSame(pairs)) {
      writeMessage(context, "Trois animaux identiques trouvés. Voulez-vous les remettre dans le sac ?");
      Point choicePoint = drawYesNoOptions(context); 
      boolean decision = choicePoint != null && isYesClicked(choicePoint, context); 
                                                                                    
      if (decision) { 
        int differentAnimalIndex = sharedGameBoard.getIndexDifferentFromTheThreeAnimals(pairs);
        for (int i = 0; i < pairs.size(); i++) {
          if (i != differentAnimalIndex) {
            sharedGameBoard.discardPair(pairs.get(i)); 
          }
        }
        draw(context, turnNumber, choiceMode); 
      }
    }
  }

  /**
   * Draws 'Yes' and 'No' buttons on the screen and waits for the user to click
   * one.
   * 
   * @param context the application context for rendering and input handling
   * @return the coordinates of the click, or {@code null} if no valid click was
   *         made
   * @throws NullPointerException if {@code context} is null
   */
  private Point drawYesNoOptions(ApplicationContext context) {
    Objects.requireNonNull(context);
    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    int buttonWidth = view.cellSize();
    int buttonHeight = view.cellSize() / 2;

    int yesX = width / 2 - 125;
    int noX = width / 2; 
    int buttonY = height - height + 100;
    view.drawYesNoBoutton(context, yesX, buttonY, buttonWidth, buttonHeight, noX);
    return clickMouse(context);
  }

  /**
   * Determines if the 'Yes' button was clicked.
   * 
   * @param point   the coordinates of the user's click
   * @param context the application context for rendering and input handling
   * @return {@code true} if the 'Yes' button was clicked, {@code false} otherwise
   * @throws NullPointerException if {@code point} or {@code context} is null
   */
  private boolean isYesClicked(Point point, ApplicationContext context) {
    Objects.requireNonNull(context);
    Objects.requireNonNull(point);

    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    int buttonWidth = view.cellSize();
    int buttonHeight = view.cellSize() / 2;

    int yesX = width / 2 - 125;
    int buttonY = height - height + 100;

    return point.x() >= yesX && point.x() <= yesX + buttonWidth && point.y() >= buttonY
        && point.y() <= buttonY + buttonHeight;
  }

  /**
   * Waits for a valid click inside the hexagonal grid and returns the
   * corresponding hexagon's coordinates.
   *
   * @param context the application context for capturing mouse events
   * @param radius  the radius of the hexagonal grid
   * @param sizeHex the size of each hexagon
   * @return a Point representing the hexagon's grid coordinates (q, r)
   * @throws NullPointerException if context is null
   */
  public Point ClickInHexGrid(ApplicationContext context, int radius, int sizeHex) {
    Objects.requireNonNull(context, "Le contexte ne peut pas être nul.");

    Point isInGrid = null;
    Point point = null;

    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR L'UNE DES CASES DE LA GRILLE.");

      point = clickMouse(context);
      isInGrid = isClickInHexGrid(context, point.x(), point.y(), sizeHex, radius);
    } while (isInGrid == null);
    return isInGrid;
  }

  /**
   * Verifies if the click is within one of the 4 hexagonal pairs present on the
   * game board. If the click is valid, returns the index of the selected hex
   * pair.
   *
   * @param context the application context for rendering and interaction
   * @param sizeHex the size of each hexagon
   * @return the index of the selected hex pair (0 to 3)
   * @throws NullPointerException if context is null
   */
  public int ClickInSelectedHexPair(ApplicationContext context, int sizeHex) {
    Objects.requireNonNull(context, "Le contexte ne peut pas être nul.");
    boolean isInSeletedPair = false;
    Point point = null;
    int startX = (context.getScreenInfo().width()) - sizeHex;
    int startY = (context.getScreenInfo().height()) / 2 - sizeHex + view.cellSize() + sizeHex;
    int indexHexPair = -1;

    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR L'UNE DES CASES VALIDE POUR SELECTIONNER UNE TUILE.");
      point = clickMouse(context);
      for (int i = 0; i < 4; i++) {
        if (isPointInHexagon(point.x(), point.y(), startX, startY + ((2 * i) * sizeHex), sizeHex)) {
          isInSeletedPair = true;
          indexHexPair = i;
          break;
        }
      }
    } while (!isInSeletedPair);
    return indexHexPair;

  }

  /**
   * Verifies if the click is on the animal of one of the selected hexagonal
   * pairs. If valid, returns the index of the selected hex pair.
   *
   * @param context the application context for rendering and interaction
   * @param sizeHex the size of each hexagon
   * @return the index of the selected hex pair (0 to 3)
   * @throws NullPointerException if context is null
   */
  public int ClickInSelectedHexPairAnimal(ApplicationContext context, int sizeHex) {
    Objects.requireNonNull(context, "Le contexte ne peut pas être nul.");
    boolean isInSeletedPair = false;
    Point point = null;
    int startX = (context.getScreenInfo().width()) - sizeHex;
    int startY = (context.getScreenInfo().height()) / 2 - sizeHex + view.cellSize() + sizeHex;
    int indexHexPair = -1;

    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR L'UNE DES CASES VALIDE POUR SELECTIONNER UN ANIMAL.");
      point = clickMouse(context);
      for (int i = 0; i < 4; i++) {
        if (isPointInHexagon(point.x(), point.y(), startX, startY + ((2 * i) * sizeHex), sizeHex)) {
          isInSeletedPair = true;
          indexHexPair = i;
          break;
        }
      }
    } while (!isInSeletedPair);
    return indexHexPair;
  }

  /**
   * Verifies if the click is on the HexTile of the selected pair. Prompts the
   * user until a valid click is detected within the selected tile.
   *
   * @param context the application context for rendering and interaction
   * @param sizeHex the size of the hexagon
   * @throws NullPointerException if context is null
   */
  public void ClickInSelectedHexTile(ApplicationContext context, int sizeHex) {
    Objects.requireNonNull(context, "Le contexte ne peut pas être nul.");
    boolean isInSeletedTile = false;
    Point point = null;
    int startX = context.getScreenInfo().width() - 3 * sizeHex;
    int startY = context.getScreenInfo().height() / 2 - sizeHex + view.cellSize() + sizeHex + 2 * sizeHex;
    do {
      writeMessage(context, "VEUILLEZ CLIQUER SUR LA TUILE SELECTIONNER.");
      point = clickMouse(context);

      if (isPointInHexagon(point.x(), point.y(), startX, startY, sizeHex)) {
        isInSeletedTile = true;
      }
    } while (!isInSeletedTile);
  }

  /**
   * Prompts the user to decide whether to rotate the selected HexTile and handles
   * the rotation. The function continuously asks the user until they decide not
   * to rotate.
   *
   * @param context    the application context for rendering and event handling
   * @param indexTile  the index of the selected tile in the shared game board
   * @param turnNumber the current turn number
   * @param choiceMode the game mode (1 for rectangular mode, 2 for hexagonal
   *                   mode)
   * @throws NullPointerException if context is null
   */
  private void verifyRotation(ApplicationContext context, int indexTile, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context, "Le contexte ne peut pas être nul.");

    var pair = view.sharedGameBoard().getSelectPair().get(indexTile);
    var hexTile = pair.getTile();
    draw(context, turnNumber, choiceMode);
    drawHexTileSelected(context, indexTile, 35);
    drawHexAnimalSelected(context, indexTile, 35);
    while (true) {
      writeMessage(context, "Si vous souhaitez tourner la tuile, appuyez sur le bouton OUI. Sinon, cliquez ailleurs.");
      Point choicePoint = drawYesNoOptions(context);
      boolean decision = choicePoint != null && isYesClicked(choicePoint, context);
      if (decision) {
        view.hexGrid().rotation(hexTile);
        draw(context, turnNumber, choiceMode);
        drawHexTileSelected(context, indexTile, 35);
        drawHexAnimalSelected(context, indexTile, 35);
      } else {
        draw(context, turnNumber, choiceMode);
        drawHexTileSelected(context, indexTile, 35);
        drawHexAnimalSelected(context, indexTile, 35);
        break;
      }
    }
  }

  /**
   * Checks if the given click coordinates are within the hexagonal grid. Returns
   * the coordinates of the hexagon (q, r) if the click is valid.
   *
   * @param context the application context containing screen information
   * @param clickX  the x-coordinate of the user's click
   * @param clickY  the y-coordinate of the user's click
   * @param sizeHex the size of a single hexagon
   * @param radius  the radius of the hexagonal grid
   * @return a Point representing the hexagon's coordinates (q, r) if the click is
   *         inside the grid, null otherwise
   * @throws IllegalArgumentException if any of the parameters are invalid
   */
  public Point isClickInHexGrid(ApplicationContext context, int clickX, int clickY, int sizeHex, int radius) {
    if (clickX < 0 || clickY < 0 || sizeHex <= 0 || radius <= 0) {
      throw new IllegalArgumentException("Les arguments doivent être valides (positifs).");
    }
    var screenInfo = context.getScreenInfo();
    int width = screenInfo.width();
    int height = screenInfo.height();
    double hexWidth = Math.sqrt(3) * sizeHex;
    double hexHeight = 2 * sizeHex;
    double rowHeight = 0.75 * hexHeight;
    int centerX = width / 2;
    int centerY = height / 2;

    // Parcourir tous les hexagones dans la grille selon le rayon
    for (int r = -radius; r <= radius; r++) {
      for (int q = Math.max(-radius, -r - radius); q <= Math.min(radius, -r + radius); q++) {
        // Calcul des positions des centres des hexagones
        double hexCenterX = centerX + q * hexWidth + (r * hexWidth / 2);
        double hexCenterY = centerY + r * rowHeight;
        if (isPointInHexagon(clickX, clickY, hexCenterX, hexCenterY, sizeHex)) {
          return new Point(q, r);
        }
      }
    }
    return null;
  }

  /**
   * Determines whether a given point (clickX, clickY) is inside a hexagon.
   *
   * @param clickX     the x-coordinate of the click
   * @param clickY     the y-coordinate of the click
   * @param hexCenterX the x-coordinate of the hexagon's center
   * @param hexCenterY the y-coordinate of the hexagon's center
   * @param sizeHex    the size (radius) of the hexagon
   * @return true if the point is inside the hexagon, false otherwise
   */
  private boolean isPointInHexagon(int clickX, int clickY, double hexCenterX, double hexCenterY, int sizeHex) {
    int[] xPoints = new int[6];
    int[] yPoints = new int[6];

    for (int i = 0; i < 6; i++) {
      double angleDeg = 60 * i - 30;
      double angleRad = Math.toRadians(angleDeg);
      xPoints[i] = (int) (hexCenterX + sizeHex * Math.cos(angleRad));
      yPoints[i] = (int) (hexCenterY + sizeHex * Math.sin(angleRad));
    }
    Polygon hexagon = new Polygon(xPoints, yPoints, 6);
    return hexagon.contains(clickX, clickY);
  }

  /**
   * Asks the player if they want to use a nature token and handles the associated
   * logic.
   * 
   * @param context    the application context for rendering and event handling
   * @param turnNumber the current turn number
   * @param choiceMode the game mode
   * @return true if the nature token was used to create a new pair, false
   *         otherwise
   * @throws NullPointerException if the context or player is null
   */
  public boolean verifyAndChoiceNatureToken(ApplicationContext context, int turnNumber, int choiceMode) {
    Objects.requireNonNull(context);
    if (player.getlistNatureToken().size() > 0) {
      writeMessage(context,
          "Si vous souhaitez utliser un Jeton nature, appuyez sur le bouton OUI, sinon appuyez n'importe où");
      Point choicePoint = drawYesNoOptions(context);
      boolean decision = choicePoint != null && isYesClicked(choicePoint, context);
      if (decision) {
        player.getlistNatureToken().removeFirst();
        draw(context, turnNumber, choiceMode);
        writeMessage(context,
            "Si vous souhaitez utliser votre Jeton nature pour remettre dans le sac tout les animaux, appuyez sur le bouton OUI, sinon appuyez n'importe où");
        Point choicePoint2 = drawYesNoOptions(context); 
        boolean decision2 = choicePoint2 != null && isYesClicked(choicePoint2, context);
        if (decision2) {
          discarde4HexPair();
          draw(context, turnNumber, choiceMode);
          return false;

        }
        draw(context, turnNumber, choiceMode);
        int indexTile = ClickInSelectedHexPair(context, 35);
        int indexAnimal = ClickInSelectedHexPairAnimal(context, 35);

        var listHexPair = view.sharedGameBoard().getSelectPair();
        var newHexPair = new HexPair(listHexPair.get(indexTile).getTile(), listHexPair.get(indexAnimal).getAnimal());
        view.sharedGameBoard().addSelectPair(newHexPair);
        view.sharedGameBoard().addAnimalForPair(indexAnimal);
        view.sharedGameBoard().addTileForPair(indexTile);
        draw(context, turnNumber, choiceMode);
        return true;
      }
    }
    draw(context, turnNumber, choiceMode);
    return false;
  }

  /**
   * Discards all currently selected animal-tile combinations (HexPairs) from the
   * shared game board. Ensures that the shared game board is updated properly
   * after removing the pairs.
   */
  private void discarde4HexPair() {
    var pairs = view.sharedGameBoard().getSelectPair();
    for (var pair : pairs) {
      view.sharedGameBoard().discardPair(pair);
    }
  }

  /**
   * Verifies and processes a player's click to select one of the two game modes.
   * Returns 1 if the "Tuile Carré" button is clicked, 2 if the "Tuile Hexagonale"
   * button is clicked.
   *
   * @param context the application context for handling events and rendering
   * @return 1 for "Tuile Carré" mode, 2 for "Tuile Hexagonale" mode
   * @throws NullPointerException if the context is null
   */
  public static int verifyAndClickModeGame(ApplicationContext context) {
    Objects.requireNonNull(context);
    var screenInfo = context.getScreenInfo();
    var width = screenInfo.width();
    var height = screenInfo.height();
    int rectWidth = 400;
    int rectHeight = 200;
    int rectX = (width - rectWidth) / 2;
    int rectY = (height - rectHeight) / 2;
    int buttonWidth = 170;
    int buttonHeight = 40;

    int squareButtonX = rectX + 50 + 70;
    int squareButtonY = rectY + 100;

    int hexButtonX = rectX + 50 + 70;
    int hexButtonY = rectY + 150;

    while (true) {
      Point point = clickMouse(context);
      int clickX = point.x();
      int clickY = point.y();
      if (clickX >= squareButtonX && clickX <= squareButtonX + buttonWidth && clickY >= squareButtonY
          && clickY <= squareButtonY + buttonHeight) {
        return 1;
      }
      if (clickX >= hexButtonX && clickX <= hexButtonX + buttonWidth && clickY >= hexButtonY
          && clickY <= hexButtonY + buttonHeight) {
        return 2;
      }
    }
  }

}
