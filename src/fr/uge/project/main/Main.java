package fr.uge.project.main;

import java.awt.Color;

import com.github.forax.zen.Application;

import fr.uge.project.cascadia.GameBoardShared;
import fr.uge.project.graphic.SimpleGameController;
import fr.uge.project.graphic.SimpleGameView;
import fr.uge.project.hexagon.SharedGameBoard;

/**
 * The main class that starts the game.
 */
public class Main {

  /**
   * The main function of the game.
   *
   * @param args The command line arguments.
   */

  public static void main(String[] args) {
    var event = new EventManage();
    event.welcomeMessage();
    GameBoardShared gameBoard = new GameBoardShared();
    var numberOfPlayer = event.initNumberOfPlayer();
    SharedGameBoard sharedGameBoard = new SharedGameBoard(numberOfPlayer);

    int choiceVariantGame = event.initGmaboardShared(gameBoard, numberOfPlayer);
    int choiceModeGame = event.choiceModeGame();
    var listPlayer = event.initlistPlayer(numberOfPlayer);
    event.initPlayerGameBoard(gameBoard, listPlayer, sharedGameBoard);
    event.whoStart(listPlayer);

    var listController = event.initListController(listPlayer, gameBoard, sharedGameBoard);

    if (choiceModeGame == 2) { // Mode graphique
      Application.run(Color.WHITE, context -> {
        SimpleGameView.drawIntroMessage(context, listController.getFirst().getView());
        SimpleGameView.playSound(context);
        SimpleGameView.drawIntroChoiceMode(context, listController.getFirst().getView());
        var choiceMode = SimpleGameController.verifyAndClickModeGame(context);
        SimpleGameView.drawBirdAnimation(context, listController.getFirst().getView());

        // Démarrage de la musique en arrière-plan
        Thread musicThread = new Thread(() -> SimpleGameView.playSoundInLoop());
        musicThread.setDaemon(true); // Pour arrêter automatiquement le thread si le programme principal se termine
        musicThread.start();

        event.gameLoopGraphic(listController, context, choiceMode);
        event.calculResult(choiceVariantGame, event.getListPlayerToController(listController), choiceMode);
        event.displayResultgraphic(context, event.getListPlayerToController(listController));
      });
    } else { // Mode terminal
      event.gameLoopNormal(listPlayer, gameBoard);
      event.calculResult(choiceVariantGame, listPlayer, 1);
      event.displayResultNormal(listPlayer);
    }
  }

}
