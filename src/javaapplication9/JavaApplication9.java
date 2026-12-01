package javaapplication9;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;

import javax.swing.JOptionPane;

public class JavaApplication9 {

    public static void main(String[] args) throws Exception {
        // 1) Ask the user which TP to run using a popup
        String choice = JOptionPane.showInputDialog(
                null, 
                "Which TP do you want to run?\nEnter 1, 2, or 3:", 
                "JADE Launcher", 
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == null || choice.trim().isEmpty()) {
            System.out.println("Launch cancelled by user.");
            return;
        }

        String tp = "tp" + choice.trim(); 
        System.out.println("=== Starting " + tp.toUpperCase() + " ===");

        // 2) Boot the JADE platform
        Runtime rt = Runtime.instance();
        Profile p = new ProfileImpl();
        p.setParameter(Profile.GUI, "true"); 
        AgentContainer container = rt.createMainContainer(p);

        // 3) Start the agents of the chosen TP
        switch (tp) {
            case "tp1":
                lancerTP1(container);
                break;
            case "tp2":
                lancerTP2(container);
                break;
            case "tp3":
                lancerTP3(container);
                break;
            default:
                System.out.println("Invalid choice: " + choice + ".");
                rt.shutDown();
        }
    }

    // ------------------------------------------------------------------
    // TP1 : PING / PONG
    // ------------------------------------------------------------------
    private static void lancerTP1(AgentContainer c) throws Exception {
        System.out.println("Démarrage TP1 (PING/PONG)...");
        
        AgentController a1 = c.createNewAgent("agent1", "javaapplication9.Agent1loop", new Object[]{});
        AgentController a2 = c.createNewAgent("agent2", "javaapplication9.Agent2", new Object[]{});
        AgentController a3 = c.createNewAgent("agent3", "javaapplication9.Agent3", new Object[]{});
        
        a1.start();
        a2.start();
        a3.start();
    }

    // ------------------------------------------------------------------
    // TP2 : Seller / Buyer (Product)
    // ------------------------------------------------------------------
    private static void lancerTP2(AgentContainer c) throws Exception {
        System.out.println("Démarrage TP2 (Produit)...");
        
        Produit produit = new Produit("Ordinateur Portable", 120000.0);

        // FIX: Pointing to AgentVendeur1 and AgentAcheteur1
        AgentController acheteur = c.createNewAgent("acheteur", "javaapplication9.AgentAcheteur1", new Object[]{});
        AgentController vendeur = c.createNewAgent("vendeur", "javaapplication9.AgentVendeur1", new Object[]{ produit });
        
        acheteur.start();
        vendeur.start();
    }

    // ------------------------------------------------------------------
    // TP3 : English Auction
    // ------------------------------------------------------------------
    private static void lancerTP3(AgentContainer c) throws Exception {
        System.out.println("Démarrage TP3 (Enchère)...");
        
        // FIX: Pointing to AgentVendeur and AgentAcheteur
        AgentController vendeur = c.createNewAgent(
                "vendeur", "javaapplication9.AgentVendeur", 
                new Object[]{ 500.0, 300.0, 3 });
        vendeur.start();

        AgentController a1 = c.createNewAgent("acheteur1", "javaapplication9.AgentAcheteur", new Object[]{ 400.0 });
        AgentController a2 = c.createNewAgent("acheteur2", "javaapplication9.AgentAcheteur", new Object[]{ 600.0 });
        AgentController a3 = c.createNewAgent("acheteur3", "javaapplication9.AgentAcheteur", new Object[]{ 450.0 });
        
        a1.start();
        a2.start();
        a3.start();
    }
}