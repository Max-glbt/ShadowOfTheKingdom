package com.exemple;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;

import com.exemple.GameMode.fightTime;
import com.exemple.GameMode.UiFight.SpritesDisplay;
import com.exemple.GameMode.UiFight.DisplayCurrentInfoAlly;
import com.exemple.GameMode.UiFight.IndicatorTurnUpdate;
import com.exemple.character.allies.*;
import com.exemple.character.enemies.*;
import com.exemple.character.skills.*;
import com.exemple.character.Skills;

public class Main extends Application {

    private Game game;
    private Scene sceneGestion;
    private Scene sceneFight;
    private Stage primaryStage;
    private Group combatRoot;
    private fightTime combatLogic;

    private SpritesDisplay spritesDisplay;
    private DisplayCurrentInfoAlly displayInfoAlly;
    private IndicatorTurnUpdate indicatorTurnUpdate;
    private Rectangle turnIndicator;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.game = new Game();

        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        stage.setTitle("Shadow of the Kingdom");
        stage.setScene(sceneGestion);
        stage.show();
    }

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(1920);
        background.setFitHeight(1080);

        Button toCombatButton = new Button("Go to Combat (C)");
        toCombatButton.setOnAction(e -> switchToFight());

        BorderPane root = new BorderPane();
        root.setCenter(new StackPane(background));
        root.setBottom(new StackPane(toCombatButton));

        Scene scene = new Scene(root, 1920, 1080);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.C) {
                switchToFight();
            }
        });

        return scene;
    }

    private Scene buildCombatScene() {
        combatRoot = new Group();

        ImageView background = new ImageView(new Image("/assets/scene2DFight.png"));
        background.setFitWidth(1920);
        background.setFitHeight(1080);
        combatRoot.getChildren().add(background);

        Button toGestionButton = new Button("Back to Gestion (ESC)");
        toGestionButton.setLayoutX(10);
        toGestionButton.setLayoutY(10);
        toGestionButton.setOnAction(e -> switchToGestion());
        combatRoot.getChildren().add(toGestionButton);

        Scene scene = new Scene(combatRoot, 1920, 1080);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                switchToGestion();
            }
        });

        return scene;
    }

    private void initializeCombat() {
        combatLogic = new fightTime();
        combatLogic.setMainApp(this);

        combatLogic.getPlayerTeam().add(new Paladin());
        combatLogic.getPlayerTeam().add(new Warrior());
        combatLogic.getPlayerTeam().add(new Healer());
        combatLogic.getPlayerTeam().add(new Mage());

        combatLogic.getEnnemiesList().add(new Ennemie1(30, 15, 5, 30, new Skills[]{new skillAttack(5), new skillFireBall(), new skillHeal()}, 1, new Image("/assets/sprite-heal-fight.png")));
        combatLogic.getEnnemiesList().add(new Ennemie1(30, 15, 5, 30, new Skills[]{new skillAttack(5), new skillFireBall(), new skillHeal()}, 1, new Image("/assets/sprite-heal-fight.png")));
        combatLogic.getEnnemiesList().add(new Ennemie1(30, 15, 5, 30, new Skills[]{new skillAttack(5), new skillFireBall(), new skillHeal()}, 1, new Image("/assets/sprite-heal-fight.png")));
        combatLogic.getEnnemiesList().add(new Ennemie1(30, 15, 5, 30, new Skills[]{new skillAttack(5), new skillFireBall(), new skillHeal()}, 1, new Image("/assets/sprite-heal-fight.png")));

        combatLogic.startFight();

        spritesDisplay = new SpritesDisplay(combatLogic, combatRoot);
        displayInfoAlly = new DisplayCurrentInfoAlly(combatRoot, combatLogic);

        spritesDisplay.displaySprites();

        turnIndicator = new Rectangle(160, 10);
        turnIndicator.setFill(Color.RED);
        combatRoot.getChildren().add(turnIndicator);

        indicatorTurnUpdate = new IndicatorTurnUpdate(combatLogic, combatRoot, turnIndicator, displayInfoAlly);
        indicatorTurnUpdate.updateTurnIndicator();
    }

    public void updateCombat() {
        combatLogic.nextTurn();
        spritesDisplay.displaySprites();
        indicatorTurnUpdate.updateTurnIndicator();

        if (combatLogic.getCombatState() == fightTime.CombatState.ENEMY_TURN) {
            combatLogic.autoPlayEnemyTurn();
        }
    }

    private void switchToFight() {
        initializeCombat();
        primaryStage.setScene(sceneFight);
    }

    private void switchToGestion() {
        primaryStage.setScene(sceneGestion);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
