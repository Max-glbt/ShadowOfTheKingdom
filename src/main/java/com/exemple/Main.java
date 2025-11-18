package com.exemple;

import com.exemple.menu.PauseMenu;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.geometry.Rectangle2D;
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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import com.exemple.menu.MainMenu;
import javafx.scene.paint.ImagePattern;

import com.exemple.GameMode.fightTime;
import com.exemple.GameMode.UiFight.SpritesDisplay;
import com.exemple.GameMode.UiFight.DisplayCurrentInfoAlly;
import com.exemple.GameMode.UiFight.IndicatorTurnUpdate;
import com.exemple.character.allies.*;
import com.exemple.character.enemies.*;
import com.exemple.character.skills.*;
import com.exemple.character.Skills;

// Import grid and tiles
import com.exemple.grid.*;
import com.exemple.tile.Tile;
import com.exemple.tile.production.*;
import com.exemple.tile.production.Forest;
import java.util.ArrayList;
import java.util.Arrays;

// Import needed for drag and drop
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.control.ScrollPane;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;

//Import gameMode
import com.exemple.GameMode.*;

public class Main extends Application {
    // Constantes pour les dimensions de la fenêtre
    private static final int WIDTH = 1920;
    private static final int HEIGHT = 1080;

    private Village village;

    private Grid grid;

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
    private BorderPane gestionRoot;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.game = new Game();
        this.village = new Village(this);

        sceneMainMenu = buildMainMenuScene();
        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        // Détecter la taille de l'écran
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();
        
        // Utiliser 90% de la taille de l'écran
        double windowWidth = Math.min(WIDTH, screenWidth * 0.9);
        double windowHeight = Math.min(HEIGHT, screenHeight * 0.9);

        stage.setTitle("Shadow of the Kingdom");
        stage.setWidth(windowWidth);
        stage.setHeight(windowHeight);
        stage.setResizable(true);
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

        // Create scene before using it
        Scene scene = new Scene(root);

        menu.implementKeyListener(scene, this::switchToGestion);

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());


        return scene;
    }

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setPreserveRatio(false);
        background.setSmooth(true);
        background.setMouseTransparent(true);

        // Mise en place de la gride au démarrage
        grid = new Grid(4, 4);
        GridPane gridPane = grid.setGridPane(village);

        // Créer un Pane pour la grid au centre
        Pane centerPane = new Pane();
        centerPane.getChildren().add(gridPane);

        gestionRoot = new BorderPane();
        gestionRoot.setCenter(centerPane);
        gestionRoot.setBottom(village.getInventoryMenu());
        gestionRoot.setTop(village.getRessourceBar());

        // Créer un overlay de pause (invisible au départ)
        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        // Mettre le background derrière tout
        StackPane mainContainer = new StackPane();
        mainContainer.getChildren().addAll(background, gestionRoot, pauseOverlay);

        Scene scene = new Scene(mainContainer);

        // Binding dynamique pour le background
        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());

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
                    grid.stopAllProduction();
                    village.pauseWeekTimer();
                } else {
                    game.resumeGame();
                    grid.startAllProduction();
                    village.startWeek();
                }
            }
        });

        scene.getRoot().setFocusTraversable(true);

        return scene;
    }

    private Scene buildCombatScene() {
        combatRoot = new Group();

        ImageView background = new ImageView(new Image("/assets/scene2DFight.png"));
        background.setPreserveRatio(false);
        background.setSmooth(true);
        combatRoot.getChildren().add(background);

        Button toGestionButton = new Button("Back to Gestion (ESC)");
        toGestionButton.setLayoutX(10);
        toGestionButton.setLayoutY(10);
        toGestionButton.setOnAction(e -> switchToGestion());
        combatRoot.getChildren().add(toGestionButton);

        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        StackPane mainContainer = new StackPane();
        mainContainer.getChildren().addAll(combatRoot, pauseOverlay);

        Scene scene = new Scene(mainContainer);
        
        // Binding dynamique pour le background
        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());
        
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                pauseOverlay.setVisible(!pauseOverlay.isVisible());
                System.out.println("pauseOverlay.isVisible() = " + pauseOverlay.isVisible());
            }
        });

        scene.getRoot().setFocusTraversable(true);

        return scene;
    }

    private StackPane createPauseOverlay() {

        // avoir une image dans le background
        // Image image = new
        // Image(getClass().getResource("/assets/MenuPause.png").toExternalForm());
        // menuBackground.setFill(new ImagePattern(image));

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
        PauseMenu pauseMenu = new PauseMenu(primaryStage, grid, village);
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

        combatLogic.getEnnemiesList()
                .add(new Ennemie1(30, 15, 5, 30,
                        new Skills[] { new skillAttack(5), new skillFireBall(), new skillHeal() }, 1,
                        new Image("/assets/sprite-heal-fight.png")));
        combatLogic.getEnnemiesList()
                .add(new Ennemie1(30, 15, 5, 30,
                        new Skills[] { new skillAttack(5), new skillFireBall(), new skillHeal() }, 1,
                        new Image("/assets/sprite-heal-fight.png")));
        combatLogic.getEnnemiesList()
                .add(new Ennemie1(30, 15, 5, 30,
                        new Skills[] { new skillAttack(5), new skillFireBall(), new skillHeal() }, 1,
                        new Image("/assets/sprite-heal-fight.png")));
        combatLogic.getEnnemiesList()
                .add(new Ennemie1(30, 15, 5, 30,
                        new Skills[] { new skillAttack(5), new skillFireBall(), new skillHeal() }, 1,
                        new Image("/assets/sprite-heal-fight.png")));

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
    public void switchToFight() {
        initializeCombat();
        grid.stopAllProduction();
        primaryStage.setScene(sceneFight);
    }

    private void switchToGestion() {
        primaryStage.setScene(sceneGestion);
        game.endCombat();
        System.out.println("Switched to Gestion scene");
        village.addInventory(new Well());
        grid.startAllProduction();
        village.startWeek();
    }

    // Méthode pour passer à la scène du menu principal
    private void switchToStartMenu() {
        primaryStage.setScene(sceneMainMenu);
        game.startScene();
        System.out.println("Start Pause Menu scene");

    }

    private String toRgbString(Color color) {
        return String.format("#%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255));
    }

    public void refreshTileMenu() {
        if (gestionRoot != null) {
            gestionRoot.setBottom(village.getInventoryMenu());
        }
    }



    public static void main(String[] args) {
        launch(args);
    }

}
