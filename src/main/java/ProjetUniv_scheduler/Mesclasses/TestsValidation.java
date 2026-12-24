package ProjetUniv_scheduler.Mesclasses;

import javax.swing.JButton;
import javax.swing.JTextField;
import javax.xml.parsers.DocumentBuilderFactory;
import java.awt.Color;
import java.io.File;

/**
 * Tests automatisés hors-ligne (sans dépendance MySQL active).
 */
public class TestsValidation {

    public static void main(String[] args) throws Exception {
        verifierXml("src/main/resources/hibernate.cfg.xml");
        verifierXml("resources/hibernate.cfg.xml");
        verifierHelpersUI();
        verifierEntites();
        System.out.println("TESTS_JAVA_OK");
    }

    private static void verifierXml(String path) throws Exception {
        File f = new File(path);
        if (!f.exists()) throw new AssertionError("Fichier introuvable : " + path);
        DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(f);
    }

    private static void verifierHelpersUI() {
        JButton btn = MainFrame.createStyledButton("Test", MainFrame.ACCENT, Color.WHITE);
        JTextField tf = MainFrame.createStyledField("Placeholder");
        if (!"Test".equals(btn.getText())) throw new AssertionError("Bouton invalide");
        if (!"Placeholder".equals(tf.getToolTipText())) throw new AssertionError("Champ invalide");
        if (MainFrame.BG_DEEP == null || MainFrame.SUCCESS == null || MainFrame.WARNING == null) {
            throw new AssertionError("Constantes couleurs manquantes");
        }
    }

    private static void verifierEntites() {
        Administrateur admin = new Administrateur("admin", "admin123", "A1");
        admin.setNom("Admin");
        admin.setPrenom("Test");
        admin.setEmail("admin@univ.sn");
        if (!"admin".equals(admin.getIdentifiantConnexion())) throw new AssertionError("Identifiant invalide");
        if (!"admin123".equals(admin.getMotDePasse())) throw new AssertionError("Mot de passe invalide");
    }
}
