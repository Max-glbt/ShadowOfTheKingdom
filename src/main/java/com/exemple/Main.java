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
import com.exemple.tile.PermanentTiles;
import com.exemple.tile.production.*;
import com.exemple.tile.production.Forest;

// Import needed for drag and drop
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.control.ScrollPane;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;

// Import gameMode
import com.exemple.tile.permanent.Shop;
import com.exemple.GameMode.*;
import com.exemple.tile.permanent.Tavern;
import com.exemple.GameMode.Village;

public class Main extends Application {
    private static final int WIDTH = 1080;
    private static final int HEIGHT = 720;

    private Grid grid;
    private Game game;
    private Village village;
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
        this.village = new Village(this);
        game.setVillage(village);

        sceneMainMenu = buildMainMenuScene();
        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        stage.setTitle("Shadow of the Kingdom");
        stage.setScene(sceneMainMenu);
        stage.show();
    }

    private Scene buildMainMenuScene() {
        ImageView background = new ImageView(new Image("/assets/MenuStart.png"));
        background.setPreserveRatio(false);
        background.setSmooth(true);

        MainMenu menu = new MainMenu(primaryStage);
        Button[] buttons = menu.implementButtons(this::switchToGestion);
        Button startButton = buttons[0];
        Button quitButton = buttons[1];

        VBox buttonContainer = new VBox(20);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.getChildren().addAll(startButton, quitButton);

        StackPane root = new StackPane();
        root.getChildren().addAll(background, buttonContainer);

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        menu.implementKeyListener(scene, this::switchToGestion);

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());

        return scene;
    }

// Dans votre classe Main.java, REMPLACEZ la méthode afficherMenuTile par ceci :

    public void afficherMenuTile(PermanentTiles tile) {
        // Récupérer le conteneur principal de la scène de gestion
        StackPane mainContainer = (StackPane) sceneGestion.getRoot();

        // Créer le menu overlay
        StackPane menuOverlay = tile.MenuTile(0, 0);

        // Ajouter le menu AU-DESSUS de tout
        mainContainer.getChildren().add(menuOverlay);

        // Le menu se ferme automatiquement via le bouton ✕ dans Tavern.java
        // qui fait : overlay.setVisible(false); overlay.setManaged(false);

        // Optionnel : retirer complètement le menu quand il devient invisible
        menuOverlay.visibleProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                mainContainer.getChildren().remove(menuOverlay);
            }
        });
    }

// ET dans buildGestionScene(), modifiez la partie clavier comme ceci :

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(WIDTH);
        background.setFitHeight(HEIGHT);
        background.setPreserveRatio(false);

        grid = new Grid(4, 4);
        grid.setMainApp(this);
        GridPane gridPane = grid.setGridPane(game.getVillage());

        Pane centerPane = new Pane();
        centerPane.getChildren().addAll(background, gridPane);

        BorderPane root = new BorderPane();
        root.setCenter(centerPane);
        root.setBottom(game.getVillage().getInventoryMenu());

        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        StackPane mainContainer = new StackPane();
        mainContainer.getChildren().addAll(root, pauseOverlay);
        mainContainer.setFocusTraversable(true);
        mainContainer.requestFocus();

        Scene scene = new Scene(mainContainer, WIDTH, HEIGHT);

        // Gestion du clavier
        scene.setOnKeyPressed(event -> {
            System.out.println("Touche appuyée: " + event.getCode());
            if (event.getCode() == KeyCode.C) {
                switchToFight();
            } else if (event.getCode() == KeyCode.H) {
                openTavernMenu();
            } else if (event.getCode() == KeyCode.K) {
                openShopMenu();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                pauseOverlay.setVisible(!pauseOverlay.isVisible());
                if (pauseOverlay.isVisible()) {
                    game.pauseGame();
                } else {
                    game.resumeGame();
                }
            }
        });

        scene.setOnMouseClicked(e -> mainContainer.requestFocus());

        return scene;
    }

    private Scene buildCombatScene() {
        combatRoot = new Group();
        ImageView background = new ImageView(new Image("/assets/scene2DFight.png"));
        background.setFitWidth(WIDTH);
        background.setFitHeight(HEIGHT);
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

        Scene scene = new Scene(mainContainer, WIDTH, HEIGHT);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                pauseOverlay.setVisible(!pauseOverlay.isVisible());
            }
        });

        mainContainer.setFocusTraversable(true);
        mainContainer.requestFocus();

        return scene;
    }

    private StackPane createPauseOverlay() {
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
        PauseMenu pauseMenu = new PauseMenu(primaryStage);
        Button[] buttons = pauseMenu.implementButtons(pauseContainer, this::switchToStartMenu);

        VBox buttonContainer = new VBox(20);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.getChildren().addAll(buttons);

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

        // Ajouter ennemis...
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

    public void openTavernMenu() {
        Tavern tavern = new Tavern();
        tavern.setVillage(game.getVillage());
        afficherMenuTile(tavern);
    }

    private void switchToFight() {
        initializeCombat();
        primaryStage.setScene(sceneFight);
    }

    private void switchToGestion() {
        primaryStage.setScene(sceneGestion);
        game.endCombat();
        grid.startAllProduction();
    }

    public void refreshTileMenu() {
        if (village == null || sceneGestion == null) {
            return;
        }
        ScrollPane tileMenu = village.getInventoryMenu();
        BorderPane root = (BorderPane) sceneGestion.getRoot();
        if (root != null) {
            root.setBottom(tileMenu);
        }
    }

    private void switchToStartMenu() {
        primaryStage.setScene(sceneMainMenu);
        game.startScene();
    }

    public void openShopMenu() {
        Shop shop = new Shop();
        shop.setVillage(game.getVillage());
        if (game.getVillage().getGoldLabel() != null) {
            shop.setGoldLabel(game.getVillage().getGoldLabel());
        }
        afficherMenuTile(shop);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
