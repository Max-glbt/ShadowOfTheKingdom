package com.exemple;


import com.exemple.menu.PauseMenu;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import com.exemple.menu.MainMenu;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;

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
    private Scene sceneMainMenu;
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

        sceneMainMenu = buildMainMenuScene();
        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        stage.setTitle("Shadow of the Kingdom");
        stage.setScene(sceneMainMenu);
        stage.show();
    }

    private Scene buildMainMenuScene() {
        // Image de fond
        ImageView background = new ImageView(new Image("/assets/MenuStart.png"));
        background.setPreserveRatio(false);
        background.setSmooth(true);

        MainMenu menu = new MainMenu(primaryStage);

        // Récupérer les boutons depuis MainMenu
        Button[] buttons = menu.implementButtons(this::switchToGestion);
        Button startButton = buttons[0];
        Button quitButton = buttons[1];

        // Conteneur pour les boutons
        VBox buttonContainer = new VBox(20);
        buttonContainer.setAlignment(javafx.geometry.Pos.CENTER);

        // Ajouter les boutons au conteneur
        buttonContainer.getChildren().addAll(startButton, quitButton);

        // StackPane pour superposer l'image et les boutons
        StackPane root = new StackPane();
        root.getChildren().addAll(background, buttonContainer);

        // Positionner le conteneur de boutons en bas
        StackPane.setAlignment(buttonContainer, javafx.geometry.Pos.BOTTOM_CENTER);
        StackPane.setMargin(buttonContainer, new javafx.geometry.Insets(0, 0, 10, 0));

        // Descendre les boutons
        buttonContainer.setTranslateY(50);

        Scene scene = new Scene(root, 1080, 720);

        // Ajouter le listener clavier
        menu.implementKeyListener(scene, this::switchToGestion);

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());

        return scene;
    }

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(1920);
        background.setFitHeight(1080);

        BorderPane root = new BorderPane();
        root.setCenter(new StackPane(background));
        root.setBottom(new StackPane(toCombatButton));

        // Créer un overlay de pause (invisible au départ)
        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        // Ajouter l'overlay au root
        StackPane mainContainer = new StackPane();
        mainContainer.getChildren().addAll(root, pauseOverlay);

        Scene scene = new Scene(mainContainer, 1920, 1080);

        // TOUCHES CLAVIER pour changer de scène
        scene.setOnKeyPressed(event -> {
            System.out.println("Touche appuyée: " + event.getCode());
            if (event.getCode() == KeyCode.C) {
                System.out.println("Touche C détectée !");
                switchToFight();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                pauseOverlay.setVisible(!pauseOverlay.isVisible());
                if (pauseOverlay.isVisible()) {
                    game.pauseGame();
                } else {
                    game.resumeGame();
                }
            }
        });

        scene.getRoot().setFocusTraversable(true);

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

        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        StackPane mainContainer = new StackPane();
        combatRoot.getChildren().addAll(root, pauseOverlay)

        Scene scene = new Scene(combatRoot, 1920, 1080);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.G) {
                switchToGestion();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                pauseOverlay.setVisible(!pauseOverlay.isVisible());
                if (pauseOverlay.isVisible()) {
                    timeline.pause();
                } else {
                    timeline.play();
                }
            }
        });

        scene.getRoot().setFocusTraversable(true);

        return scene;
    }

    private StackPane createPauseOverlay() {

        //avoir une image dans le background
        //Image image = new Image(getClass().getResource("/assets/MenuPause.png").toExternalForm());
        //menuBackground.setFill(new ImagePattern(image));

        Rectangle darkOverlay = new Rectangle();
        darkOverlay.setFill(Color.rgb(0, 0, 0, 0.5));
        darkOverlay.widthProperty().bind(primaryStage.widthProperty());
        darkOverlay.heightProperty().bind(primaryStage.heightProperty());

        Rectangle menuBackground = new Rectangle(400, 300);
        menuBackground.setArcWidth(20);
        menuBackground.setArcHeight(20);
        menuBackground.setFill(Color.rgb(0, 0, 0, 0.85));
        menuBackground.setStrokeWidth(2);

        StackPane pauseContainer = new StackPane();

        // Initiation des 3 boutons
        PauseMenu pauseMenu = new PauseMenu(primaryStage);
        Button[] buttons = pauseMenu.implementButtons(pauseContainer, this::switchToStartMenu);
        Button resumeButton = buttons[0];
        Button returnHomeMenu = buttons[1];
        Button quitButton = buttons[2];

        VBox buttonContainer = new VBox(20);
        buttonContainer.setAlignment(Pos.CENTER);

        // Ajout des 3 boutons dans un container
        buttonContainer.getChildren().addAll(resumeButton, returnHomeMenu, quitButton);

        StackPane menuStack = new StackPane();
        menuStack.getChildren().addAll(menuBackground, buttonContainer);

        pauseContainer.getChildren().addAll(darkOverlay, menuStack);

        return pauseContainer;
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

    // Méthode pour passer à la scène de combat
    private void switchToFight() {
        initializeCombat();
        primaryStage.setScene(sceneFight);
    }

    private void switchToGestion() {
        primaryStage.setScene(sceneGestion);
    }

    // Méthode pour passer à la scène du menu principal
    private void switchToStartMenu() {
        primaryStage.setScene(sceneMainMenu);
        game.startScene();
        System.out.println("Start Pause Menu scene");
    }

    public static void main(String[] args) {
        launch(args);
    }
}

