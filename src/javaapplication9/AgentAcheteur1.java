package javaapplication9;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class AgentAcheteur1 extends Agent {
    protected void setup() {
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                block();
                ACLMessage msg = receive();
                if (msg != null) {
                    String[] parts = msg.getContent().split(";");
                    System.out.println("Acheteur a reçu le produit :");
                    System.out.println("  Désignation = " + parts[0]);
                    System.out.println("  Prix = " + parts[1] + " DA");
                }
            }
        });
    }
}