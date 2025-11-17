package com.exemple.tile.permanent;

import com.exemple.tile.*;
import com.exemple.tile.production.*;
import com.exemple.GameMode.Village;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.paint.ImagePattern;

import java.util.*;

public class Shop extends PermanentTiles {

    private List<Class<? extends ProductiveTile>> TilesDispo;
    private List<ProductiveTile> TilesActuel;
    private HBox boutonsContainer;
    private Village village;
    private Random random;
    private Label goldLabel;

    private static final int WATER_SELL_PRICE = 5;
    private static final int FOOD_SELL_PRICE = 5;
    private static final int WOOD_SELL_PRICE = 10;
    private static final int STONE_SELL_PRICE = 15;

    public Shop() {
        imagePath = "/assets/ShopBackground.png";
        random = new Random();

        TilesDispo = Arrays.asList(
                Forest.class,
                Mine.class,
                TrainingGround.class,
                Well.class,
                WheatField.class
        );

        TilesActuel = randomTiles();
    }

    public void setVillage(Village village) {
        this.village = village;
    }

    public void setGoldLabel(Label goldLabel) {
        this.goldLabel = goldLabel;
    }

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

    public void refreshTiles() {
        TilesActuel = randomTiles();
        afficherTiles();
    }

    public void afficherTiles() {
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

        if (canAfford) {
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
            if (village != null && village.getGold() >= prix) {
                village.setGold(-prix);
                if (goldLabel != null) {
                    goldLabel.setText("Or : " + village.getGold());
                }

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

        System.out.println("Création slider pour : " + nomRessource + " avec " + quantiteDispo + " disponible");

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

        Button venteButton = new Button("$");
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

    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        Rectangle bg = createBackground(imagePath, 700, 450);

        VBox mainContent = new VBox(12);
        mainContent.setAlignment(Pos.CENTER);

        Label label = new Label("Shop - Acheter et Vendre");
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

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
                System.out.println("Shop rafraîchi!");
            } else {
                System.out.println("Pas assez d'or pour rafraîchir le shop");
            }
        });

        VBox venteSection = creerSectionVente();

        Button closeButton = new Button("✕");
        closeButton.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
        );

        StackPane.setAlignment(closeButton, Pos.TOP_RIGHT);
        StackPane.setMargin(closeButton, new javafx.geometry.Insets(10, 10, 0, 0));

        mainContent.getChildren().addAll(label, labelAchat, boutonsContainer, refreshButton, venteSection);


        StackPane container = new StackPane();
        container.getChildren().addAll(bg, mainContent, closeButton);
        container.setLayoutX(widthFinal);
        container.setLayoutY(height);

        closeButton.setOnAction(e -> {
            container.setVisible(false);
            container.setManaged(false);
        });
        return container;
    }
}