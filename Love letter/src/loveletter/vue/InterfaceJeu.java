package loveletter.vue;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;
import loveletter.modele.*;

import java.util.*;

public class InterfaceJeu extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    private GestionnaireUE jeu;
    private VBox root;
    private HBox mainJoueur;
    private TextArea logJeu;
    private Label labelTour;
    private Label labelJoueurActif;
    private Label labelCartesPioche;
    private Button btnPiocher;
    private Etudiant joueurHumain;
    private Stage stagePrincipal;
    
    private Map<Etudiant, String> raisonsElimination = new HashMap<>();

    @Override
    public void start(Stage primaryStage) {
        this.stagePrincipal = primaryStage;
        initialiserJeu();

        StackPane rootWithBackground = new StackPane();
        
        try {
            String imagePath = getClass().getResource("/Images/utbm.png").toExternalForm();
            rootWithBackground.setStyle(
                "-fx-background-image: url('" + imagePath + "');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-background-repeat: no-repeat;"
            );
            System.out.println("✅ Image UTBM chargée avec succès !");
        } catch (Exception e) {
            System.out.println("❌ Erreur chargement image : " + e.getMessage());
            rootWithBackground.setStyle("-fx-background-color: #2c3e50;");
        }

        Pane overlay = new Pane();
        overlay.setStyle("-fx-background-color: rgba(44, 62, 80, 0.80);");

        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: transparent;");

        Label titre = new Label("🎓 Love Letter - Version UTBM");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titre.setStyle("-fx-text-fill: white; -fx-effect: dropshadow(gaussian, black, 10, 0.7, 0, 0);");

        HBox infoPartie = new HBox(30);
        infoPartie.setAlignment(Pos.CENTER);

        labelTour = new Label("Tour: 1");
        labelTour.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, black, 5, 0.5, 0, 0);");

        labelJoueurActif = new Label("Joueur: " + joueurHumain.getPseudo());
        labelJoueurActif.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, black, 5, 0.5, 0, 0);");

        labelCartesPioche = new Label("Pioche: " + jeu.getMancheActuelle().getPioche().getNombreCartes());
        labelCartesPioche.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, black, 5, 0.5, 0, 0);");

        infoPartie.getChildren().addAll(labelTour, labelJoueurActif, labelCartesPioche);

        VBox zoneMain = new VBox(10);
        Label labelMain = new Label("Votre main:");
        labelMain.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, black, 5, 0.5, 0, 0);");

        mainJoueur = new HBox(15);
        mainJoueur.setAlignment(Pos.CENTER);

        zoneMain.getChildren().addAll(labelMain, mainJoueur);

        btnPiocher = new Button("🎴 Piocher une carte");
        btnPiocher.setStyle("-fx-font-size: 16px; -fx-padding: 10 20; -fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnPiocher.setOnAction(e -> piocherCarte());

        logJeu = new TextArea();
        logJeu.setEditable(false);
        logJeu.setPrefRowCount(10);
        logJeu.setStyle("-fx-font-size: 13px; -fx-control-inner-background: rgba(236, 240, 241, 0.95); -fx-border-color: white; -fx-border-width: 2;");
        logJeu.setText("=== Partie démarrée ===\nBienvenue à l'UTBM !\nC'est votre tour!\n");

        HBox boutonsActions = new HBox(10);
        boutonsActions.setAlignment(Pos.CENTER);

        Button btnDefausse = new Button("📋 Voir Défausse");
        btnDefausse.setStyle("-fx-font-size: 14px; -fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnDefausse.setOnAction(e -> afficherDefausse());

        Button btnScores = new Button("🏆 Scores");
        btnScores.setStyle("-fx-font-size: 14px; -fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnScores.setOnAction(e -> afficherScores());

        Button btnRecommencer = new Button("🔄 Recommencer");
        btnRecommencer.setStyle("-fx-font-size: 14px; -fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnRecommencer.setOnAction(e -> recommencerPartie());

        Button btnQuitter = new Button("❌ Quitter");
        btnQuitter.setStyle("-fx-font-size: 14px; -fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnQuitter.setOnAction(e -> quitterPartie());

        boutonsActions.getChildren().addAll(btnDefausse, btnScores, btnRecommencer, btnQuitter);

        root.getChildren().addAll(titre, infoPartie, zoneMain, btnPiocher, logJeu, boutonsActions);

        rootWithBackground.getChildren().addAll(overlay, root);

        Scene scene = new Scene(rootWithBackground, 850, 750);
        primaryStage.setTitle("Love Letter - UTBM Edition");
        primaryStage.setScene(scene);
        primaryStage.show();

        afficherMain();
    }

    private void initialiserJeu() {
        List<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(new Etudiant("Vous"));
        etudiants.add(new Etudiant("Bot1"));
        etudiants.add(new Etudiant("Bot2"));

        joueurHumain = etudiants.get(0);
        jeu = new GestionnaireUE(etudiants, 3);
        jeu.demarrerPartie();
        raisonsElimination.clear();
    }

    private void afficherMain() {
        mainJoueur.getChildren().clear();
        for (ActionAcademique carte : joueurHumain.getMain()) {
            mainJoueur.getChildren().add(creerCarte(carte));
        }
    }

    private VBox creerCarte(ActionAcademique carte) {
        VBox box = new VBox(5);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(15));
        box.setPrefSize(150, 200);
        box.setStyle(
                "-fx-background-color: white; -fx-border-color: #34495e;" +
                "-fx-border-width: 3; -fx-border-radius: 10; -fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 5);"
        );

        Label valeur = new Label(String.valueOf(carte.getValeur()));
        valeur.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        valeur.setStyle("-fx-text-fill: #e74c3c;");

        Label nom = new Label(carte.getNom());
        nom.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        nom.setWrapText(true);
        nom.setTextAlignment(TextAlignment.CENTER);
        nom.setStyle("-fx-text-fill: #2c3e50;");

        Label desc = new Label(carte.getDescription());
        desc.setFont(Font.font("Arial", 11));
        desc.setWrapText(true);
        desc.setTextAlignment(TextAlignment.CENTER);
        desc.setPrefHeight(60);
        desc.setStyle("-fx-text-fill: #7f8c8d;");

        Button btnJouer = new Button("▶ Jouer");
        btnJouer.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnJouer.setOnAction(e -> jouerCarte(carte));

        box.getChildren().addAll(valeur, nom, desc, btnJouer);
        return box;
    }

    private void piocherCarte() {
        if (joueurHumain.getMain().size() >= 2) {
            ajouterLog("❌ Vous avez déjà 2 cartes!");
            return;
        }

        jeu.getMancheActuelle().distribuerCarteTourActuel();
        afficherMain();
        mettreAJourInfos();
        ajouterLog("✅ Carte piochée");
        btnPiocher.setDisable(true);
    }

    private void jouerCarte(ActionAcademique carte) {
        // Trouver les cibles possibles
        List<Etudiant> cibles = new ArrayList<>();
        for (Etudiant e : jeu.getMancheActuelle().getEtudiants()) {
            if (!e.equals(joueurHumain) && !e.isEstElimine()) {
                cibles.add(e);
            }
        }

        // Cartes qui ne nécessitent pas de cible
        if (cibles.isEmpty() || carte.getValeur() == 4 || carte.getValeur() == 7 || carte.getValeur() == 8) {
            String resultat = carte.appliquerEffet(joueurHumain, joueurHumain, jeu.getMancheActuelle());
            
            // Tracker éliminations
            trackerEliminations(carte);
            
            joueurHumain.jouerCarte(carte);
            jeu.getMancheActuelle().ajouterADefausse(carte);
            ajouterLog("🎴 Vous jouez: " + carte.getNom() + " → " + resultat);
            finirTour();
            return;
        }

        // Demander de choisir une cible
        ChoiceDialog<String> dialog = new ChoiceDialog<>(
            cibles.get(0).getPseudo(),
            cibles.stream().map(Etudiant::getPseudo).toArray(String[]::new)
        );
        dialog.setTitle("Choisir une cible");
        dialog.setHeaderText("Vous jouez : " + carte.getNom());
        dialog.setContentText("Choisissez votre cible :");

        Optional<String> result = dialog.showAndWait();
        
        result.ifPresent(cibleNom -> {
            Etudiant cible = cibles.stream()
                .filter(e -> e.getPseudo().equals(cibleNom))
                .findFirst()
                .orElse(null);

            if (cible != null) {
                String resultat = carte.appliquerEffet(joueurHumain, cible, jeu.getMancheActuelle());
                
                // Tracker éliminations
                trackerEliminations(carte);
                
                joueurHumain.jouerCarte(carte);
                jeu.getMancheActuelle().ajouterADefausse(carte);
                ajouterLog("🎴 Vous jouez: " + carte.getNom() + " sur " + cibleNom + " → " + resultat);
                finirTour();
            }
        });
    }

    private void trackerEliminations(ActionAcademique carte) {
        for (Etudiant e : jeu.getMancheActuelle().getEtudiants()) {
            if (e.isEstElimine() && !raisonsElimination.containsKey(e)) {
                raisonsElimination.put(e, "Éliminé par " + carte.getNom() + " (tour " + jeu.getMancheActuelle().getTourActuel() + ")");
            }
        }
    }

    private void finirTour() {
        afficherMain();
        mettreAJourInfos();
        btnPiocher.setDisable(false);

        if (jeu.getMancheActuelle().verifierFinManche()) {
            Etudiant gagnant = jeu.getMancheActuelle().determinerGagnant();
            if (gagnant != null) {
                gagnant.ajouterPoints(1);
                ajouterLog("\n🏆 " + gagnant.getPseudo() + " gagne la manche !");
                
                afficherFinManche(gagnant);
                
                if (jeu.verifierFinPartie()) {
                    afficherFinPartie();
                } else {
                    ajouterLog("\n=== Nouvelle manche ===\n");
                    raisonsElimination.clear();
                    jeu.lancerNouvelleManche();
                    afficherMain();
                    mettreAJourInfos();
                }
            }
        } else {
            jeu.getMancheActuelle().passerAuSuivant();
            toursBots();
        }
    }

    private void toursBots() {
        while (!jeu.getMancheActuelle().getEtudiantActif().equals(joueurHumain) && !jeu.getMancheActuelle().verifierFinManche()) {
            
            Etudiant bot = jeu.getMancheActuelle().getEtudiantActif();
            
            // Bot pioche
            jeu.getMancheActuelle().distribuerCarteTourActuel();
            
            // Bot joue sa première carte
            if (!bot.getMain().isEmpty()) {
                ActionAcademique carte = bot.getMain().get(0);
                
                // Trouver une cible pour le bot
                List<Etudiant> ciblesPossibles = new ArrayList<>();
                for (Etudiant e : jeu.getMancheActuelle().getEtudiants()) {
                    if (!e.equals(bot) && !e.isEstElimine()) {
                        ciblesPossibles.add(e);
                    }
                }
                
                Etudiant cible = ciblesPossibles.isEmpty() ? bot : ciblesPossibles.get(0);
                
                String resultat = carte.appliquerEffet(bot, cible, jeu.getMancheActuelle());
                
                // Tracker éliminations par bot
                for (Etudiant e : jeu.getMancheActuelle().getEtudiants()) {
                    if (e.isEstElimine() && !raisonsElimination.containsKey(e)) {
                        raisonsElimination.put(e, "Éliminé par " + bot.getPseudo() + " avec " + carte.getNom() + " (tour " + jeu.getMancheActuelle().getTourActuel() + ")");
                    }
                }
                
                bot.jouerCarte(carte);
                jeu.getMancheActuelle().ajouterADefausse(carte);
                ajouterLog("🤖 " + bot.getPseudo() + " joue " + carte.getNom());
            }
            
            jeu.getMancheActuelle().passerAuSuivant();
        }
        
        mettreAJourInfos();
    }

    private void afficherFinManche(Etudiant gagnant) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("🏆 MANCHE ").append(jeu.getManchesJouees()).append(" - RÉSULTATS\n\n");
        
        sb.append("═══════════════════════════\n");
        sb.append("✨ Gagnant : ").append(gagnant.getPseudo()).append(" ✨\n");
        sb.append("═══════════════════════════\n\n");
        
        sb.append("📋 Raison de victoire :\n");
        
        int survivants = 0;
        for (Etudiant e : jeu.getMancheActuelle().getEtudiants()) {
            if (!e.isEstElimine()) survivants++;
        }
        
        if (survivants == 1) {
            sb.append("Dernier survivant !\n\n");
        } else {
            ActionAcademique carteGagnante = gagnant.getMain().isEmpty() ? null : gagnant.getMain().get(0);
            if (carteGagnante != null) {
                sb.append("Carte la plus forte : ").append(carteGagnante.getNom()).append(" (").append(carteGagnante.getValeur()).append(")\n\n");
            }
        }
        
        sb.append("───────────────────────────\n");
        sb.append(" État des joueurs :\n");
        sb.append("───────────────────────────\n\n");
        
        for (Etudiant e : jeu.getMancheActuelle().getEtudiants()) {
            sb.append("• ").append(e.getPseudo()).append(" : ");
            
            if (e.isEstElimine()) {
                sb.append("❌ ÉLIMINÉ\n");
                if (raisonsElimination.containsKey(e)) {
                    sb.append("  └─ ").append(raisonsElimination.get(e)).append("\n");
                }
            } else {
                sb.append("✅ EN VIE");
                if (!e.getMain().isEmpty()) {
                    ActionAcademique carte = e.getMain().get(0);
                    sb.append(" - Carte : ").append(carte.getNom()).append(" (").append(carte.getValeur()).append(")");
                }
                sb.append("\n");
            }
        }
        
        sb.append("\n═══════════════════════════\n");
        sb.append("+1 point pour ").append(gagnant.getPseudo()).append(" !\n");
        sb.append("═══════════════════════════");
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin de manche");
        alert.setHeaderText(" Résultats de la manche " + jeu.getManchesJouees());
        alert.setContentText(sb.toString());
        alert.getDialogPane().setPrefWidth(500);
        alert.showAndWait();
    }

    private void afficherFinPartie() {
        Etudiant grandGagnant = jeu.getGagnant();
        
        StringBuilder sb = new StringBuilder();
        sb.append(" PARTIE TERMINÉE ! \n\n");
        sb.append("═══════════════════════════\n");
        sb.append(" GRAND GAGNANT : ").append(grandGagnant.getPseudo()).append(" 👑\n");
        sb.append("═══════════════════════════\n\n");
        
        sb.append(" CLASSEMENT :\n");
        sb.append("───────────────────────────\n\n");
        
        List<Etudiant> classement = new ArrayList<>(jeu.getEtudiants());
        classement.sort((e1, e2) -> Integer.compare(e2.getScore(), e1.getScore()));
        
        int position = 1;
        for (Etudiant e : classement) {
            String medaille = "";
            if (position == 1) medaille = "🥇";
            else if (position == 2) medaille = "🥈";
            else if (position == 3) medaille = "🥉";
            else medaille = "  ";
            
            sb.append(medaille).append(" ").append(position).append(". ").append(e.getPseudo()).append(" : ").append(e.getScore()).append(" point").append(e.getScore() > 1 ? "s" : "").append("\n");
            
            position++;
        }
        
        sb.append("\n═══════════════════════════");
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin de partie");
        alert.setHeaderText("🏆 Félicitations !");
        alert.setContentText(sb.toString());
        alert.getDialogPane().setPrefWidth(450);
        
        ButtonType btnLettre = new ButtonType(" Écrire une lettre", ButtonBar.ButtonData.OK_DONE);
        ButtonType btnFermer = new ButtonType("Fermer", ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(btnLettre, btnFermer);
        
        Optional<ButtonType> result = alert.showAndWait();
        
        if (result.isPresent() && result.get() == btnLettre) {
            ecrireLettrePrincesse(grandGagnant);
        }
    }

    private void ecrireLettrePrincesse(Etudiant gagnant) {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle(" Lettre au responsable de l'UE");
        dialog.setHeaderText("🏆 Félicitations " + gagnant.getPseudo() + " !\n\nVous avez gagné .\nÉcrivez votre lettre au responsable de l'UE :");
        
        TextArea textArea = new TextArea();
        textArea.setPromptText("Chère responsable de l'UE AP4B...");
        textArea.setPrefRowCount(8);
        textArea.setPrefColumnCount(40);
        textArea.setWrapText(true);
        textArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 13px;");
        
        VBox content = new VBox(10);
        content.getChildren().add(textArea);
        content.setPadding(new Insets(20));
        
        dialog.getDialogPane().setContent(content);
        
        ButtonType btnEnvoyer = new ButtonType(" Envoyer la lettre", ButtonBar.ButtonData.OK_DONE);
        ButtonType btnAnnuler = new ButtonType("Annuler", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(btnEnvoyer, btnAnnuler);
        
        dialog.setResultConverter(button -> {
            if (button == btnEnvoyer) {
                return textArea.getText();
            }
            return null;
        });
        
        Optional<String> result = dialog.showAndWait();
        
        if (result.isPresent() && !result.get().trim().isEmpty()) {
            afficherLettrePrincesse(gagnant, result.get());
        }
    }

    private void afficherLettrePrincesse(Etudiant gagnant, String lettre) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("╔═══════════════════════════════════╗\n");
        sb.append("║   LETTRE AU RESPONSABLE DE L'UE      ║\n");
        sb.append("╚═══════════════════════════════════╝\n\n");
        
        sb.append("De : ").append(gagnant.getPseudo()).append("\n");
        sb.append("À : Responsable de l'UE AP4B\n");
        sb.append("Score final : ").append(gagnant.getScore()).append(" points\n\n");
        
        sb.append("───────────────────────────────────\n\n");
        
        sb.append(lettre);
        
        sb.append("\n\n───────────────────────────────────\n");
        sb.append("\n Fin ! \n");
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(" Lettre envoyée !");
        alert.setHeaderText("📜 Le responsable a reçu votre lettre !");
        alert.setContentText(sb.toString());
        alert.getDialogPane().setPrefWidth(500);
        alert.getDialogPane().setPrefHeight(400);
        
        alert.showAndWait();
        
        ajouterLog("\n Lettre envoyée au responsable !\n");
    }

    private void recommencerPartie() {
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Recommencer");
        confirmation.setHeaderText("Voulez-vous recommencer une nouvelle partie ?");
        confirmation.setContentText("Les scores actuels seront perdus.");

        Optional<ButtonType> resultat = confirmation.showAndWait();
        
        if (resultat.isPresent() && resultat.get() == ButtonType.OK) {
            initialiserJeu();
            
            logJeu.clear();
            logJeu.setText("=== Nouvelle partie démarrée ===\nBienvenue à l'UTBM !\nC'est votre tour!\n");
            
            afficherMain();
            mettreAJourInfos();
            btnPiocher.setDisable(false);
            
            labelTour.setText("Tour: 1");
            labelJoueurActif.setText("Joueur: " + joueurHumain.getPseudo());
            
            ajouterLog("🔄 Partie recommencée !");
        }
    }

    private void quitterPartie() {
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Quitter");
        confirmation.setHeaderText("Voulez-vous vraiment quitter ?");
        
        String scoresActuels = jeu.afficherClassement();
        confirmation.setContentText("La partie en cours sera perdue.\n\n" + scoresActuels);

        Optional<ButtonType> resultat = confirmation.showAndWait();
        
        if (resultat.isPresent() && resultat.get() == ButtonType.OK) {
            ajouterLog("👋 Au revoir et à bientôt à l'UTBM !");
            Platform.exit();
            System.exit(0);
        }
    }

    private void mettreAJourInfos() {
        labelCartesPioche.setText("Pioche: " + jeu.getMancheActuelle().getPioche().getNombreCartes());
        labelTour.setText("Tour: " + jeu.getMancheActuelle().getTourActuel());
        labelJoueurActif.setText("Joueur: " + jeu.getMancheActuelle().getEtudiantActif().getPseudo());
    }

    private void ajouterLog(String txt) {
        logJeu.appendText(txt + "\n");
    }

    private void afficherDefausse() {
        StringBuilder sb = new StringBuilder("📋 === DÉFAUSSE ===\n\n");
        List<ActionAcademique> defausse = jeu.getMancheActuelle().getDefausse();
        
        if (defausse.isEmpty()) {
            sb.append("(Aucune carte jouée pour le moment)\n");
        } else {
            for (ActionAcademique carte : defausse) {
                sb.append("• ").append(carte.toString()).append("\n");
            }
        }
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Défausse");
        alert.setHeaderText("Cartes déjà jouées cette manche");
        alert.setContentText(sb.toString());
        alert.showAndWait();
    }

    private void afficherScores() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Scores");
        alert.setHeaderText("Classement actuel de la partie");
        alert.setContentText(jeu.afficherClassement());
        alert.showAndWait();
    }
}