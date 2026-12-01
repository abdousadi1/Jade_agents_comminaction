package javaapplication9;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

public class AgentVendeur1 extends Agent {
    protected void setup() {
        // Product passed as argument
        Object[] args = getArguments();
        final Produit p = (Produit) args[0];

        addBehaviour(new OneShotBehaviour() {
            public void action() {
                ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
                msg.addReceiver(new AID("acheteur", AID.ISLOCALNAME));
                msg.setContent(p.getDesignation() + ";" + p.getPrix());
                send(msg);
                System.out.println("Vendeur a envoyé : " + p);
            }
        });
    }
}