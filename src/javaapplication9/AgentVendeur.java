package javaapplication9;


import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import java.util.*;

public class AgentVendeur extends Agent {
    private double prixReserve;   // secret
    private double prixCourant;   // current asking price
    private int round = 0;
    private int maxRounds = 5;
    private List<String> acheteurs = new ArrayList<>();
    private AID meilleurOffrant = null;
    private double meilleureOffre = 0;

    protected void setup() {
        Object[] args = getArguments();
        prixReserve = (Double) args[0];   // e.g. 500
        prixCourant = (Double) args[1];   // e.g. 300
        int m = (Integer) args[2];        // number of buyers

        for (int i = 1; i <= m; i++) {
            acheteurs.add("acheteur" + i);
        }

        System.out.println(getLocalName() + " met en vente, prix de départ = " + prixCourant
                + " (réserve secrète = " + prixReserve + ")");

        // Start round 1
        lancerRound();

        // Listen for proposals
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                block();
                ACLMessage msg = receive();
                if (msg == null) return;

                if (msg.getPerformative() == ACLMessage.PROPOSE) {
                    double offre = Double.parseDouble(msg.getContent());
                    System.out.println(getLocalName() + " reçoit offre " + offre
                            + " de " + msg.getSender().getLocalName());
                    if (offre > meilleureOffre) {
                        meilleureOffre = offre;
                        meilleurOffrant = msg.getSender();
                    }
                } else if (msg.getPerformative() == ACLMessage.REFUSE) {
                    System.out.println(getLocalName() + " : " + msg.getSender().getLocalName()
                            + " ne propose plus.");
                }
            }
        });

        // A WakerBehaviour to close each round
        addBehaviour(new jade.core.behaviours.WakerBehaviour(this, 2000) {
            protected void onWake() {
                cloturerRound();
            }
        });
    }

    private void lancerRound() {
        round++;
        System.out.println("--- Round " + round + " : prix courant = " + prixCourant);
        ACLMessage cfp = new ACLMessage(ACLMessage.CFP);
        for (String a : acheteurs) cfp.addReceiver(new AID(a, AID.ISLOCALNAME));
        cfp.setContent(String.valueOf(prixCourant));
        send(cfp);
        meilleureOffre = 0;
        meilleurOffrant = null;
    }

    private void cloturerRound() {
        if (meilleurOffrant != null && meilleureOffre > prixCourant) {
            prixCourant = meilleureOffre;
            System.out.println("Round " + round + " : meilleure offre = " + meilleureOffre
                    + " par " + meilleurOffrant.getLocalName());
        } else {
            System.out.println("Round " + round + " : aucune nouvelle offre.");
        }

        if (round >= maxRounds || meilleurOffrant == null) {
            terminerEnchere();
        } else {
            lancerRound();
            // schedule next round close
            addBehaviour(new jade.core.behaviours.WakerBehaviour(this, 2000) {
                protected void onWake() { cloturerRound(); }
            });
        }
    }

    private void terminerEnchere() {
        ACLMessage result = new ACLMessage(ACLMessage.INFORM);
        if (meilleurOffrant != null && prixCourant >= prixReserve) {
            System.out.println("Objet VENDU à " + meilleurOffrant.getLocalName()
                    + " pour " + prixCourant);
            result.addReceiver(meilleurOffrant);
            result.setContent("GAGNE;" + prixCourant);
        } else {
            System.out.println("Objet NON VENDU (réserve non atteinte ou aucune offre).");
            for (String a : acheteurs) result.addReceiver(new AID(a, AID.ISLOCALNAME));
            result.setContent("PERDU");
        }
        send(result);
    }
}