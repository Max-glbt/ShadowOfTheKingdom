package com.exemple;

import com.exemple.menu.*;

import com.exemple.GameMode.*;
import com.exemple.GameMode.UiFight.*;
import com.exemple.character.allies.*;
import com.exemple.character.enemies.*;
import com.exemple.character.skills.*;
import com.exemple.character.Skills;
import com.exemple.grid.*;
import com.exemple.tile.Tile;
import com.exemple.tile.PermanentTiles;
import com.exemple.tile.production.*;
import com.exemple.tile.permanent.Shop;
import com.exemple.tile.permanent.Tavern;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.Screen;
import javafx.geometry.Rectangle2D;
import javafx.scene.input.KeyCode;
import javafx.scene.Group;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import com.exemple.tile.production.Forest;

import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.control.ScrollPane;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;

import com.exemple.tile.permanent.Shop;
import com.exemple.GameMode.*;
import com.exemple.tile.permanent.Tavern;
import com.exemple.tile.permanent.CityHall;
import com.exemple.tile.production.TrainingGround;

import com.exemple.GameMode.Village;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class Main extends Application {

    private static final int WIDTH = 1280;
    private static final int HEIGHT = 720;
    private Village village;
    private Grid grid;
    private Game game;
    private Scene sceneGestion;
    private Scene sceneFight;
    private Scene sceneMainMenu;
    private Scene sceneVictory;
    private Scene sceneDefeat;
    private Stage primaryStage;
    private Group combatRoot;
    private fightTime combatLogic;
    private SpritesDisplay spritesDisplay;
    private DisplayCurrentInfoAlly displayInfoAlly;
    private IndicatorTurnUpdate indicatorTurnUpdate;
    private Rectangle turnIndicator;
    private BorderPane gestionRoot;
    private DisplayTurn displayTurn;
    private Shop shopInstance;
    private Tavern tavernInstance;
    private CityHall cityHall;
    private MediaPlayer gestionMusicPlayer;
    private MediaPlayer combatMusicPlayer;
    private TrainingGround trainingGroundInstance;

    private StackPane currentOpenMenu = null;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.game = new Game();
        this.village = new Village(this);
        game.setVillage(village);

        this.shopInstance = new Shop();
        this.shopInstance.setVillage(village);
        this.shopInstance.setMain(this);

        this.tavernInstance = new Tavern();
        this.tavernInstance.setVillage(village);

        this.cityHall = new CityHall(village, null, this);


        sceneMainMenu = buildMainMenuScene();
        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        Tile tavernTile = grid.getCell(0,1).getTile();
        if (tavernTile instanceof Tavern) {
            this.tavernInstance = (Tavern) tavernTile;
            this.tavernInstance.setVillage(village);
        }

        Tile cityHallTile = grid.getCell(0,0).getTile();
        if (cityHallTile instanceof CityHall) {
            this.cityHall = (CityHall) cityHallTile;
        }

        VictoryScene victorySceneBuilder = new VictoryScene(this);
        sceneVictory = victorySceneBuilder.getScene();

        DefeatScene defeatSceneBuilder = new DefeatScene(this);
        sceneDefeat = defeatSceneBuilder.getScene();

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        double windowWidth = Math.min(WIDTH, screenWidth * 0.9);
        double windowHeight = Math.min(HEIGHT, screenHeight * 0.9);

        this.trainingGroundInstance = new TrainingGround();
        this.trainingGroundInstance.setVillage(village);

        stage.setTitle("Shadow of the Kingdom");
        stage.setWidth(WIDTH);
        stage.setHeight(HEIGHT);
        stage.setResizable(false);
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
        buttonContainer.setAlignment(javafx.geometry.Pos.CENTER);

        buttonContainer.getChildren().addAll(startButton, quitButton);

        StackPane root = new StackPane();
        root.getChildren().addAll(background, buttonContainer);

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        menu.implementKeyListener(scene, this::switchToGestion);

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());

        return scene;
    }

    public void closeCurrentMenu() {
        if (currentOpenMenu != null) {
            StackPane mainContainer = (StackPane) sceneGestion.getRoot();
            mainContainer.getChildren().remove(currentOpenMenu);
            currentOpenMenu = null;
            System.out.println("Menu précédent fermé");
        }
    }

    public void afficherMenuTile(Tile tile) {
        closeCurrentMenu();

        StackPane mainContainer = (StackPane) sceneGestion.getRoot();
        StackPane menuOverlay = tile.MenuTile(0, 0);

        currentOpenMenu = menuOverlay;
        mainContainer.getChildren().add(menuOverlay);

        menuOverlay.visibleProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                mainContainer.getChildren().remove(menuOverlay);
                if (currentOpenMenu == menuOverlay) {
                    currentOpenMenu = null;
                }
                startTimers();
            }
        });
    }

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(WIDTH);
        background.setFitHeight(HEIGHT);
        background.setPreserveRatio(false);
        background.setSmooth(true);
        background.setMouseTransparent(true);

        grid = new Grid(4, 4, this);
        GridPane gridPane = grid.setGridPane(village);

        Pane centerPane = new Pane();
        centerPane.getChildren().add(gridPane);

        gestionRoot = new BorderPane();
        gestionRoot.setCenter(gridPane);
        BorderPane.setMargin(gridPane, new Insets(90, 0, 0, 236));

        StackPane inventoryContainer = new StackPane();
        inventoryContainer.getChildren().addAll(village.getInventoryMenu(), village.getInventoryCountLabel());
        gestionRoot.setBottom(inventoryContainer);
        gestionRoot.setTop(village.getRessourceBar());

        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        StackPane mainContainer = new StackPane();
        mainContainer.getChildren().addAll(background, gestionRoot, pauseOverlay);

        Scene scene = new Scene(mainContainer, WIDTH, HEIGHT);

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());

        scene.setOnKeyPressed(event -> {
            System.out.println("Touche appuyée: " + event.getCode());
            if (event.getCode() == KeyCode.T) {
                openTavernMenu();
            } else if (event.getCode() == KeyCode.S) {
                openShopMenu();
            } else if (event.getCode() == KeyCode.H) {
                openHallMenu();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                if (currentOpenMenu != null) {
                    closeCurrentMenu();
                } else {
                    pauseOverlay.setVisible(!pauseOverlay.isVisible());
                    if (pauseOverlay.isVisible()) {
                        game.pauseGame();
                        grid.stopAllProduction();
                        village.pauseWeekTimer();
                        stopTimers();
                    } else {
                        game.resumeGame();
                        grid.startAllProduction();
                        village.startWeek();
                        startTimers();
                    }
                }
            }
        });  // CORRECTION : Ajout de la parenthèse et accolade manquantes

        mainContainer.setFocusTraversable(true);
        scene.setOnMouseClicked(e -> mainContainer.requestFocus());

        return scene;
    }

    private Scene buildCombatScene() {
        combatRoot = new Group();

        ImageView background = new ImageView(new Image("/assets/scene2DFight.png"));
        background.setPreserveRatio(false);
        background.setSmooth(true);
        combatRoot.getChildren().add(background);

        StackPane pauseOverlay = createPauseOverlay();
        pauseOverlay.setVisible(false);

        StackPane mainContainer = new StackPane();
        mainContainer.getChildren().addAll(combatRoot, pauseOverlay);

        Scene scene = new Scene(mainContainer);

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());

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

        PauseMenu pauseMenu = new PauseMenu(primaryStage, grid, village);
        Button[] buttons = pauseMenu.implementButtons(pauseContainer, this::switchToStartMenu);
        Button resumeButton = buttons[0];
        Button returnHomeMenu = buttons[1];
        Button quitButton = buttons[2];

        VBox buttonContainer = new VBox(20);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.getChildren().addAll(resumeButton, returnHomeMenu, quitButton);

        StackPane menuStack = new StackPane();
        menuStack.getChildren().addAll(menuBackground, buttonContainer);

        pauseContainer.getChildren().addAll(darkOverlay, menuStack);
        return pauseContainer;
    }

    private void initializeCombat() {
        combatLogic = new fightTime();
        combatLogic.setMainApp(this);
        combatLogic.clearFight();
        stopGestionMusic();

        String musicFile = "src/main/resources/assets/sound/MusicBattle.mp3";
        Media sound = new Media(new File(musicFile).toURI().toString());
        combatMusicPlayer = new MediaPlayer(sound);
        combatMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        combatMusicPlayer.play();

        System.out.println("=== Initialisation du combat ===");
        System.out.println("Alliés dans l'équipe du village : " + village.getAllies().size());
        for (com.exemple.character.Ally ally : village.getAllies()) {
            System.out.println("  - " + ally.getName() + " (mort: " + ally.isDead() + ")");
        }

        combatLogic.setPLayerTeam(village.getAllies());

        System.out.println("Alliés dans l'équipe de combat : " + combatLogic.getPlayerTeam().size());
        for (com.exemple.character.Ally ally : combatLogic.getPlayerTeam()) {
            System.out.println("  - " + ally.getName());
        }
        System.out.println("=== Fin initialisation ===");

        int Week = village.getWeek();
        combatLogic.getEnnemiesList()
                .addAll(combatLogic.getLevelEnemies(Week));

        DisplayActionTchat actionChat = new DisplayActionTchat(combatRoot);
        combatLogic.setActionChat(actionChat);

        combatLogic.startFight();

        spritesDisplay = new SpritesDisplay(combatLogic, combatRoot);
        displayInfoAlly = new DisplayCurrentInfoAlly(combatRoot, combatLogic);

        spritesDisplay.setDisplayInfoAlly(displayInfoAlly);
        displayInfoAlly.setSpritesDisplay(spritesDisplay);

        DamageDisplay damageDisplay = new DamageDisplay(combatRoot);
        combatLogic.setDamageDisplay(damageDisplay);
        combatLogic.setSpritesDisplay(spritesDisplay);

        spritesDisplay.displaySprites();

        turnIndicator = new Rectangle(160, 10);
        turnIndicator.setFill(Color.RED);
        combatRoot.getChildren().add(turnIndicator);

        indicatorTurnUpdate = new IndicatorTurnUpdate(combatLogic, combatRoot, turnIndicator, displayInfoAlly);
        indicatorTurnUpdate.updateTurnIndicator();

        displayTurn = new DisplayTurn(combatRoot, combatLogic);
    }

    private void startGestionMusic() {
        stopCombatMusic();

        if (gestionMusicPlayer == null) {
            String musicFile = "src/main/resources/assets/sound/528HzSound.mp3";
            Media sound = new Media(new File(musicFile).toURI().toString());
            gestionMusicPlayer = new MediaPlayer(sound);
            gestionMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        }
        gestionMusicPlayer.play();
    }

    private void stopGestionMusic() {
        if (gestionMusicPlayer != null) {
            gestionMusicPlayer.stop();
        }
    }

    private void stopCombatMusic() {
        if (combatMusicPlayer != null) {
            combatMusicPlayer.stop();
        }
    }

    public void switchToVictory() {
        primaryStage.setScene(sceneVictory);
    }

    public void switchToDefeat() {
        primaryStage.setScene(sceneDefeat);
    }

    public void updateCombat() {
        combatLogic.nextTurn();
        spritesDisplay.displaySprites();
        indicatorTurnUpdate.updateTurnIndicator();

        if (displayTurn != null) {
            displayTurn.updateDisplay();
        }

        if (combatLogic.getCombatState() == fightTime.CombatState.ENEMY_TURN) {
            combatLogic.autoPlayEnemyTurn();
        }
    }

    public void openTavernMenu() {
        tavernInstance.setVillage(game.getVillage());
        stopTimers();
        afficherMenuTile(tavernInstance);
    }

    public void openTrainingGroundMenu() {
        trainingGroundInstance.setVillage(game.getVillage());
        afficherMenuTile(trainingGroundInstance);
    }

    public void openTrainingGroundMenu(TrainingGround trainingGround) {
        trainingGround.setVillage(game.getVillage());
        afficherMenuTile(trainingGround);
    }

    public void openHallMenu() {
        tavernInstance.setVillage(game.getVillage());
        stopTimers();
        afficherMenuTile(cityHall);
    }

    public void openTeamManagementMenu() {
        closeCurrentMenu();

        java.util.List<com.exemple.character.Ally> currentTeam = new java.util.ArrayList<>();
        for (com.exemple.character.Ally ally : village.getAllies()) {
            if (!ally.isDead()) {
                currentTeam.add(ally);
            }
        }

        java.util.List<com.exemple.character.Ally> allAvailableAllies = new java.util.ArrayList<>(village.getAvailableAllies());

        TeamManagementMenu teamManagementMenu = new TeamManagementMenu();
        teamManagementMenu.showTeamManagementMenu(primaryStage, currentTeam, allAvailableAllies);

        Platform.runLater(() -> {
            if (gestionRoot != null) {
                StackPane inventoryContainer = new StackPane();
                inventoryContainer.getChildren().addAll(village.getInventoryMenu(), village.getInventoryCountLabel());
                gestionRoot.setBottom(inventoryContainer);
            }
        });
    }

    public void switchToFight() {
        closeCurrentMenu();
        grid.stopAllProduction();
        village.pauseWeekTimer();
        openTeamManagementMenuBeforeFight();
    }

    public void switchToGestion() {
        stopCombatMusic();
        startGestionMusic();
        primaryStage.setScene(sceneGestion);
        game.endCombat();
        startTimers();
    }

    public void switchToStartMenu() {
        primaryStage.setScene(sceneMainMenu);
        game.startScene();
    }

    public Game getGame() {
        return game;
    }

    public void refreshTileMenu() {
        if (gestionRoot != null) {
            StackPane inventoryContainer = new StackPane();
            village.refreshInventoryMenu();
            inventoryContainer.getChildren().addAll(village.getInventoryMenu(), village.getInventoryCountLabel());
            gestionRoot.setBottom(inventoryContainer);
        }
    }

    private void openTeamManagementMenuBeforeFight() {
        java.util.List<com.exemple.character.Ally> currentTeam = new java.util.ArrayList<>();
        for (com.exemple.character.Ally ally : village.getAllies()) {
            if (!ally.isDead()) {
                currentTeam.add(ally);
            }
        }

        java.util.List<com.exemple.character.Ally> allAvailableAllies = new java.util.ArrayList<>(village.getAvailableAllies());

        TeamManagementMenu teamManagementMenu = new TeamManagementMenu();

        Runnable onConfirm = () -> {
            java.util.List<com.exemple.character.Ally> updatedTeam = teamManagementMenu.getCurrentTeam();

            System.out.println("=== Mise à jour de l'équipe du village ===");
            System.out.println("Avant - Taille équipe village : " + village.getAllies().size());

            village.getAllies().clear();

            for (com.exemple.character.Ally ally : updatedTeam) {
                if (!ally.isDead()) {
                    village.getAllies().add(ally);
                    System.out.println("  -> Ajouté au village : " + ally.getName());
                }
            }

            System.out.println("Après - Taille équipe village : " + village.getAllies().size());
            System.out.println("=== Fin mise à jour ===");

            Platform.runLater(this::startCombat);
        };

        teamManagementMenu.showTeamManagementMenu(primaryStage, currentTeam, allAvailableAllies, onConfirm);
    }

    private void startCombat() {
        initializeCombat();
        primaryStage.setScene(sceneFight);
    }


    public void openShopMenu() {
        shopInstance.setVillage(game.getVillage());
        shopInstance.setMain(this);
        if (game.getVillage().getGoldLabel() != null) {
            shopInstance.setGoldLabel(game.getVillage().getGoldLabel());
        }
        stopTimers();
        afficherMenuTile(shopInstance);
    }

    public void stopTimers(){
        grid.stopAllProduction();
        village.pauseWeekTimer();
    }

    public void startTimers(){
        grid.startAllProduction();
        village.startWeek();
    }

    public static void main(String[] args) {
        launch(args);
    }
}