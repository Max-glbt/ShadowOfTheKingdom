package com.exemple.tile.permanent;
import com.exemple.Main;

import com.exemple.tile.*;
import com.exemple.tile.production.*;
import com.exemple.GameMode.Village;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.paint.ImagePattern;

import java.util.*;

/**
 * Tuile permanente représentant la boutique.
 * Permet d'acheter et vendre des tuiles et des ressources.
 */
public class Shop extends PermanentTiles {

    private List<Class<? extends ProductiveTile>> TilesDispo;
    private List<ProductiveTile> TilesActuel;
    private HBox boutonsContainer;
    private Village village;
    private Random random;
    private Label goldLabel;
    private Main main;

    private int lastRefreshWeek = -1;

    private static final int WATER_SELL_PRICE = 1;
    private static final int FOOD_SELL_PRICE = 2;
    private static final int WOOD_SELL_PRICE = 2;
    private static final int STONE_SELL_PRICE = 5;

    private StackPane overlayVente;
    private Set<Tile> tilesSelectionnees;
    private Set<Button> boutonsSelectionnes;
    private boolean modeVenteActif = false;

    private String backgroundImage;

    /**
     * Constructeur de la boutique.
     */
    public Shop() {
        imagePath = "/assets/tiles/permanentTiles/shop.png";
        backgroundImage = "/assets/ShopBackground.png";
        random = new Random();

        TilesDispo = Arrays.asList(
                Forest.class,
                Mine.class,
                TrainingGround.class,
                Well.class,
                WheatField.class
        );

        TilesActuel = new ArrayList<>();
    }

    public String getBackgroundImage(){
        return backgroundImage;
    }

    /**
     * Définit le village associé.
     * @param village Le village
     */
    public void setVillage(Village village) {
        this.village = village;
    }

    public void setGoldLabel(Label goldLabel) {
        this.goldLabel = goldLabel;
    }

    /**
     * Définit la référence vers Main.
     * @param main L'application principale
     */
    public void setMain(Main main) {
        this.main = main;
    }

    private void verifierEtRafraichirSiNouvelleSemai() {
        if (village == null) return;

        int semaineActuelle = village.getWeek();

        if (lastRefreshWeek == -1 || semaineActuelle > lastRefreshWeek) {
            System.out.println("   Ancienne semaine: " + lastRefreshWeek + " → Nouvelle: " + semaineActuelle);

            TilesActuel = randomTiles();
            lastRefreshWeek = semaineActuelle;

            System.out.println("Shop rafraîchi pour la semaine " + semaineActuelle);
        } else {
            System.out.println("Même semaine (" + semaineActuelle + "), tuiles conservées");
        }
    }

    /**
     * Génère une liste aléatoire de tuiles à vendre.
     * @return La liste de tuiles
     */
    public List<ProductiveTile> randomTiles() {
        List<ProductiveTile> tiles = new ArrayList<>();
        List<Class<? extends ProductiveTile>> copie = new ArrayList<>(TilesDispo);
        Collections.shuffle(copie);

        for (int i = 0; i < Math.min(3, copie.size()); i++) {
            try {
                ProductiveTile tile = copie.get(i).getDeclaredConstructor().newInstance();
                tiles.add(tile);
            } catch (Exception e) {
                System.err.println("Erreur lors de la création de la tuile: " + e.getMessage());
            }
        }
        return tiles;
    }

    /**
     * Rafraîchit les tuiles disponibles dans la boutique.
     */
    public void refreshTiles() {
        TilesActuel = randomTiles();

        if (village != null) {
            lastRefreshWeek = village.getWeek();
        }
        afficherTiles();
    }

    public void afficherTiles() {
        verifierEtRafraichirSiNouvelleSemai();

        if (boutonsContainer == null) {
            boutonsContainer = new HBox(15);
            boutonsContainer.setAlignment(Pos.CENTER);
        }

        boutonsContainer.getChildren().clear();

        for (ProductiveTile tile : TilesActuel) {
            Button button = creerBoutonTile(tile);
            boutonsContainer.getChildren().add(button);
        }
    }

    private Button creerBoutonTile(ProductiveTile tile) {
        VBox buttonContent = new VBox(3);
        buttonContent.setAlignment(Pos.CENTER);

        ImageView imageView = new ImageView();
        if (tile.getImagePath() != null) {
            try {
                imageView.setImage(new Image(getClass().getResourceAsStream(tile.getImagePath())));
            } catch (Exception e) {
                System.err.println("Erreur de chargement de l'image: " + e.getMessage());
            }
        }
        imageView.setFitWidth(50);
        imageView.setFitHeight(50);
        imageView.setPreserveRatio(true);

        Label nom = new Label(tile.getName());
        nom.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 10px;");

        int prix = tile.getPrice();
        Label priceLabel = new Label(prix + " gold");
        priceLabel.setStyle("-fx-text-fill: yellow; -fx-font-size: 10px; -fx-font-weight: bold;");

        buttonContent.getChildren().addAll(imageView, nom, priceLabel);

        Button button = new Button();
        button.setGraphic(buttonContent);

        boolean canAfford = village != null && village.getGold() >= prix;
        boolean inventoryFull = village != null && village.getInventory().size() >= 12;
        boolean canBuy = canAfford && !inventoryFull;

        if (inventoryFull) {
            button.setStyle(
                    "-fx-background-color: rgba(100,100,100,0.3);" +
                            "-fx-background-radius: 10;" +
                            "-fx-padding: 8;" +
                            "-fx-border-color: #FF0000;" +
                            "-fx-border-width: 3;" +
                            "-fx-border-radius: 10;" +
                            "-fx-opacity: 0.6;" +
                            "-fx-cursor: not-allowed;"
            );

            Label warningLabel = new Label("Inventaire plein!");
            warningLabel.setStyle("-fx-text-fill: red; -fx-font-size: 8px; -fx-font-weight: bold;");
            buttonContent.getChildren().add(warningLabel);

            button.setDisable(true);
        } else if (canAfford) {
            button.setStyle(
                    "-fx-background-color: rgba(255,255,255,0.3);" +
                            "-fx-background-radius: 10;" +
                            "-fx-padding: 8;" +
                            "-fx-border-color: white;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-border-radius: 10;" +
                            "-fx-cursor: hand;"
            );
        } else {
            button.setStyle(
                    "-fx-background-color: rgba(100,100,100,0.3);" +
                            "-fx-background-radius: 10;" +
                            "-fx-padding: 8;" +
                            "-fx-border-color: #555555;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-border-radius: 10;" +
                            "-fx-opacity: 0.6;"
            );
        }

        button.setOnAction(e -> {
            if (village == null) {
                System.out.println("Village non défini");
                return;
            }

            if (village.getInventory().size() >= 12) {
                System.out.println("Inventaire plein ! Impossible d'acheter " + tile.getName());
                return;
            }

            if (village.getGold() >= prix) {
                village.setGold(-prix);
                if (goldLabel != null) {
                    goldLabel.setText("Or : " + village.getGold());
                }

                village.addInventory(tile);
                TilesActuel.remove(tile);
                afficherTiles();

                System.out.println(tile.getName() + " acheté pour " + prix + " gold!");
            } else {
                System.out.println("Pas assez d'or pour acheter " + tile.getName());
            }
        });

        return button;
    }

    private VBox creerSectionVente() {
        VBox venteSection = new VBox(10);
        venteSection.setAlignment(Pos.CENTER);

        Label titreVente = new Label("Vendre des ressources");
        titreVente.setStyle("-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold;");

        HBox ressourcesLigne = new HBox(15);
        ressourcesLigne.setAlignment(Pos.CENTER);
        ressourcesLigne.getChildren().addAll(
                creerSliderRessource("Eau", WATER_SELL_PRICE, "water"),
                creerSliderRessource("Nourr.", FOOD_SELL_PRICE, "food"),
                creerSliderRessource("Bois", WOOD_SELL_PRICE, "wood"),
                creerSliderRessource("Pierre", STONE_SELL_PRICE, "stone")
        );

        venteSection.getChildren().addAll(titreVente, ressourcesLigne);

        return venteSection;
    }

    private VBox creerSliderRessource(String nomRessource, int prixUnitaire, String typeRessource) {
        VBox container = new VBox(2);
        container.setAlignment(Pos.CENTER);
        container.setStyle(
                "-fx-background-color: rgba(255,255,255,0.1);" +
                        "-fx-background-radius: 5;" +
                        "-fx-padding: 4;"
        );
        container.setPrefWidth(70);

        int quantiteDispo = obtenirQuantiteRessource(typeRessource);

        Label nom = new Label(nomRessource);
        nom.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 8px;");

        Label dispo = new Label(quantiteDispo + "");
        dispo.setStyle("-fx-text-fill: lightgray; -fx-font-size: 7px;");

        Slider slider = new Slider(0, Math.max(quantiteDispo, 1), 0);
        slider.setOrientation(javafx.geometry.Orientation.VERTICAL);
        slider.setBlockIncrement(5);
        slider.setMajorTickUnit(quantiteDispo > 0 ? quantiteDispo / 4.0 : 1);
        slider.setMinorTickCount(0);
        slider.setShowTickLabels(false);
        slider.setShowTickMarks(true);
        slider.setPrefHeight(35);
        slider.setStyle(
                "-fx-control-inner-background: rgba(255,255,255,0.2);"
        );

        Label valeurLabel = new Label("0");
        valeurLabel.setStyle("-fx-text-fill: white; -fx-font-size: 8px; -fx-font-weight: bold;");

        Label gainLabel = new Label("+0g");
        gainLabel.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 7px; -fx-font-weight: bold;");

        slider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int quantite = newVal.intValue();
            int gainTotal = quantite * prixUnitaire;
            valeurLabel.setText(String.valueOf(quantite));
            gainLabel.setText("+" + gainTotal + "g");
        });

        Button venteButton = new Button("Vendre");
        venteButton.setStyle(
                "-fx-background-color: rgba(76,175,80,0.6);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 3;" +
                        "-fx-padding: 2 4;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-size: 7px;"
        );

        venteButton.setOnAction(e -> {
            int quantiteAVendre = (int) slider.getValue();
            if (quantiteAVendre > 0) {
                vendreRessource(typeRessource, prixUnitaire, quantiteAVendre);

                slider.setValue(0);
                int nouvelleQuantite = obtenirQuantiteRessource(typeRessource);
                slider.setMax(Math.max(nouvelleQuantite, 1));
                slider.setMajorTickUnit(nouvelleQuantite > 0 ? nouvelleQuantite / 4.0 : 1);
                dispo.setText(nouvelleQuantite + "");
            }
        });

        container.getChildren().addAll(nom, dispo, slider, valeurLabel, gainLabel, venteButton);

        return container;
    }

    private int obtenirQuantiteRessource(String typeRessource) {
        if (village == null) return 0;

        switch(typeRessource) {
            case "water": return village.getWater();
            case "food": return village.getFood();
            case "wood": return village.getWood();
            case "stone": return village.getStone();
            default: return 0;
        }
    }

    private void vendreRessource(String typeRessource, int prixUnitaire, int quantite) {
        if (village == null || quantite <= 0) return;

        int quantiteDispo = obtenirQuantiteRessource(typeRessource);

        if (quantiteDispo >= quantite) {
            switch(typeRessource) {
                case "water":
                    village.setWater(-quantite);
                    break;
                case "food":
                    village.setFood(-quantite);
                    break;
                case "wood":
                    village.setWood(-quantite);
                    break;
                case "stone":
                    village.setStone(-quantite);
                    break;
            }

            int gainTotal = prixUnitaire * quantite;
            village.setGold(gainTotal);

            if (goldLabel != null) {
                goldLabel.setText("Or : " + village.getGold());
            }

            System.out.println(quantite + " " + typeRessource + " vendu(s) pour " + gainTotal + " gold!");
        }
    }

    /**
     * Active le mode vente de tuiles.
     * @param mainContainer Le conteneur principal
     */
    public void activerModeVente(StackPane mainContainer) {
        if (village == null) {
            System.out.println("Village non défini");
            return;
        }

        modeVenteActif = true;
        tilesSelectionnees = new HashSet<>();
        boutonsSelectionnes = new HashSet<>();

        overlayVente = creerOverlayVente();
        mainContainer.getChildren().add(overlayVente);
    }

    private StackPane creerOverlayVente() {
        StackPane overlay = new StackPane();

        Rectangle fondOpaque = new Rectangle(1920, 1080);
        fondOpaque.setStyle("-fx-fill: rgba(0, 0, 0, 0.8);");

        VBox conteneurPrincipal = new VBox(20);
        conteneurPrincipal.setAlignment(Pos.CENTER);
        conteneurPrincipal.setStyle(
                "-fx-background-color: rgba(40, 40, 40, 0.95);" +
                        "-fx-background-radius: 15;" +
                        "-fx-padding: 30;" +
                        "-fx-border-color: #ffd700;" +
                        "-fx-border-width: 3;" +
                        "-fx-border-radius: 15;"
        );
        conteneurPrincipal.setMaxWidth(900);
        conteneurPrincipal.setMaxHeight(600);

        Label titre = new Label("Mode Vente - Cliquez sur les tuiles à vendre");
        titre.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );

        Label infoSelection = new Label("Tuiles sélectionnées : 0 | Valeur totale : 0 gold");
        infoSelection.setStyle(
                "-fx-text-fill: #ffd700;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        Label instruction = new Label("Les tuiles se vendent à 50% de leur prix d'achat");
        instruction.setStyle(
                "-fx-text-fill: lightgray;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-style: italic;"
        );

        ScrollPane scrollInventaire = creerInventaireSelectionnable(infoSelection);

        HBox boutons = new HBox(20);
        boutons.setAlignment(Pos.CENTER);

        Button btnVendre = new Button("Vendre les tuiles");
        btnVendre.setStyle(
                "-fx-background-color: #98920e;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-padding: 12 25;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        btnVendre.setOnAction(e -> vendreSelection());

        Button btnAnnuler = new Button("Annuler");
        btnAnnuler.setStyle(
                "-fx-background-color: #7c0000;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 16px;" +
                        "-fx-padding: 12 25;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );
        btnAnnuler.setOnAction(e -> fermerModeVente());

        boutons.getChildren().addAll(btnVendre, btnAnnuler);

        conteneurPrincipal.getChildren().addAll(
                titre,
                instruction,
                infoSelection,
                scrollInventaire,
                boutons
        );

        overlay.getChildren().addAll(fondOpaque, conteneurPrincipal);

        return overlay;
    }

    private ScrollPane creerInventaireSelectionnable(Label infoSelection) {
        FlowPane inventaireFlow = new FlowPane(15, 15);
        inventaireFlow.setAlignment(Pos.CENTER);
        inventaireFlow.setPadding(new Insets(20));
        inventaireFlow.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-background-radius: 10;"
        );

        ArrayList<Tile> tilesInventaire = village.getInventory();

        if (tilesInventaire.isEmpty()) {
            Label aucuneTuile = new Label("Aucune tuile disponible à vendre");
            aucuneTuile.setStyle(
                    "-fx-text-fill: white;" +
                            "-fx-font-size: 16px;" +
                            "-fx-font-style: italic;"
            );
            inventaireFlow.getChildren().add(aucuneTuile);
        } else {
            for (Tile tile : tilesInventaire) {
                if (tile instanceof ProductiveTile) {
                    Button tileButton = creerBoutonTileSelectionnable((ProductiveTile) tile, infoSelection);
                    inventaireFlow.getChildren().add(tileButton);
                }
            }
        }

        ScrollPane scrollPane = new ScrollPane(inventaireFlow);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(350);
        scrollPane.setStyle(
                "-fx-background: transparent;" +
                        "-fx-background-color: transparent;"
        );
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        return scrollPane;
    }

    private Button creerBoutonTileSelectionnable(ProductiveTile tile, Label infoSelection) {
        VBox tileContent = new VBox(5);
        tileContent.setAlignment(Pos.CENTER);

        ImageView imageView = new ImageView();
        if (tile.getImagePath() != null) {
            try {
                imageView.setImage(new Image(getClass().getResourceAsStream(tile.getImagePath())));
            } catch (Exception e) {
                System.err.println("Erreur chargement image: " + e.getMessage());
            }
        }
        imageView.setFitWidth(60);
        imageView.setFitHeight(60);
        imageView.setPreserveRatio(true);

        Label nom = new Label(tile.getName());
        nom.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 11px;");

        int prixVente = tile.getPrice() / 2;
        Label prix = new Label("💰 " + prixVente + "g");
        prix.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 11px; -fx-font-weight: bold;");

        tileContent.getChildren().addAll(imageView, nom, prix);

        Button button = new Button();
        button.setGraphic(tileContent);
        button.setMinSize(100, 120);
        button.setMaxSize(100, 120);

        String styleNonSelectionne =
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-cursor: hand;";

        String styleSelectionne =
                "-fx-background-color: rgba(76, 175, 80, 0.5);" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10;" +
                        "-fx-border-color: #4CAF50;" +
                        "-fx-border-width: 4;" +
                        "-fx-border-radius: 10;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, #4CAF50, 10, 0.7, 0, 0);";

        button.setStyle(styleNonSelectionne);

        button.setOnMouseEntered(e -> {
            if (!boutonsSelectionnes.contains(button)) {
                button.setStyle(
                        "-fx-background-color: rgba(255, 255, 255, 0.25);" +
                                "-fx-background-radius: 10;" +
                                "-fx-padding: 10;" +
                                "-fx-border-color: rgba(255, 255, 255, 0.15);" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 10;" +
                                "-fx-cursor: hand;"
                );
            }
        });

        button.setOnMouseExited(e -> {
            if (!boutonsSelectionnes.contains(button)) {
                button.setStyle(styleNonSelectionne);
            }
        });

        button.setOnAction(e -> {
            if (tilesSelectionnees.contains(tile)) {
                tilesSelectionnees.remove(tile);
                boutonsSelectionnes.remove(button);
                button.setStyle(styleNonSelectionne);
            } else {
                tilesSelectionnees.add(tile);
                boutonsSelectionnes.add(button);
                button.setStyle(styleSelectionne);
            }

            mettreAJourInfoSelection(infoSelection);
        });

        return button;
    }

    private void mettreAJourInfoSelection(Label infoSelection) {
        int nombreTuiles = tilesSelectionnees.size();
        int valeurTotale = 0;

        for (Tile tile : tilesSelectionnees) {
            if (tile instanceof ProductiveTile) {
                valeurTotale += ((ProductiveTile) tile).getPrice() / 2;
            }
        }

        infoSelection.setText(
                "Tuiles sélectionnées : " + nombreTuiles +
                        " | Valeur totale : " + valeurTotale + " gold"
        );
    }

    private void vendreSelection() {
        if (tilesSelectionnees.isEmpty()) {
            System.out.println("Aucune tuile sélectionnée");
            return;
        }

        int gainTotal = 0;
        ArrayList<Tile> tilesARetirer = new ArrayList<>(tilesSelectionnees);

        for (Tile tile : tilesARetirer) {
            if (tile instanceof ProductiveTile) {
                int prixVente = ((ProductiveTile) tile).getPrice() / 2;
                gainTotal += prixVente;

                village.removeInventory(tile);

                if (main != null) {
                    main.refreshTileMenu();
                }

                System.out.println(tile.getName() + " vendu pour " + prixVente + " gold");
            }
        }

        village.setGold(gainTotal);
        if (goldLabel != null) {
            goldLabel.setText("Or : " + village.getGold());
        }

        System.out.println("=================================");
        System.out.println("Vente réussie !");
        System.out.println("Tuiles vendues : " + tilesARetirer.size());
        System.out.println("Gain total : " + gainTotal + " gold");
        System.out.println("Nouvel or : " + village.getGold());
        System.out.println("=================================");

        fermerModeVente();
    }

    private void fermerModeVente() {
        modeVenteActif = false;
        tilesSelectionnees.clear();
        boutonsSelectionnes.clear();

        if (overlayVente != null) {
            overlayVente.setVisible(false);
            overlayVente.setManaged(false);

            if (overlayVente.getParent() instanceof javafx.scene.layout.Pane) {
                ((javafx.scene.layout.Pane) overlayVente.getParent()).getChildren().remove(overlayVente);
            }
        }
    }

    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        Rectangle bg;
        try {
            bg = createBackground(backgroundImage, 700, 450);
        } catch (Exception e) {
            bg = new Rectangle(700, 450);
            bg.setArcWidth(20);
            bg.setArcHeight(20);
            bg.setFill(javafx.scene.paint.Color.rgb(40, 40, 60, 0.95));
            bg.setStroke(javafx.scene.paint.Color.GOLD);
            bg.setStrokeWidth(3);
        }

        VBox mainContent = new VBox(12);
        mainContent.setAlignment(Pos.CENTER);

        HBox headerBox = new HBox(450);
        headerBox.setAlignment(Pos.CENTER);

        Label label = new Label("Shop - Acheter et Vendre");
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        Button closeButton = new Button("✕");
        closeButton.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #FF0000;" +
                        "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;" +
                        "-fx-padding: 0;"
        );

        headerBox.getChildren().addAll(label, closeButton);

        Label labelAchat = new Label("Acheter des tuiles");
        labelAchat.setStyle("-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold;");

        afficherTiles();

        Button refreshButton = new Button("Rafraîchir (50 gold)");
        refreshButton.setStyle(
                "-fx-background-color: rgba(255,215,0,0.3);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 6 12;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-size: 11px;"
        );
        refreshButton.setOnAction(e -> {
            if (village != null && village.getGold() >= 50) {
                village.setGold(-50);
                if (goldLabel != null) {
                    goldLabel.setText("Or : " + village.getGold());
                }
                refreshTiles();
            }
        });

        Label tileVente = new Label("Vendre des tuiles");
        tileVente.setStyle("-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold;");

        Button vendreTilesButton = new Button("Vendre des tuiles de l'inventaire");
        vendreTilesButton.setStyle(
                "-fx-background-color: rgba(255,215,0,0.3);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 8 15;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-size: 12px;"
        );

        final StackPane[] containerRef = new StackPane[1];

        vendreTilesButton.setOnAction(e -> {
            if (containerRef[0] != null && containerRef[0].getParent() instanceof StackPane) {
                StackPane mainContainer = (StackPane) containerRef[0].getParent();
                containerRef[0].setVisible(false);
                containerRef[0].setManaged(false);
                activerModeVente(mainContainer);
            }
        });

        VBox venteSection = creerSectionVente();

        mainContent.getChildren().addAll(
                headerBox,
                labelAchat,
                boutonsContainer,
                refreshButton,
                venteSection,
                tileVente,
                vendreTilesButton
        );

        StackPane container = new StackPane();
        container.getChildren().addAll(bg, mainContent);
        container.setLayoutX(widthFinal);
        container.setLayoutY(height);

        containerRef[0] = container;

        closeButton.setOnAction(e -> {
            container.setVisible(false);
            container.setManaged(false);
        });

        return container;
    }
}