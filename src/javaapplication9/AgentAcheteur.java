package javaapplication9;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class AgentAcheteur extends Agent {
    private double budgetMax;
    private double derniereOffre = 0;

    protected void setup() {
        budgetMax = (Double) getArguments()[0];
        System.out.println(getLocalName() + " prêt, budget max = " + budgetMax);

        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                block();
                ACLMessage msg = receive();
                if (msg == null) return;

                if (msg.getPerformative() == ACLMessage.CFP) {
                    double prixDemande = Double.parseDouble(msg.getContent());
                    // Offer slightly above the asking price, capped by budget
                    double offre = prixDemande + 50;
                    if (offre <= budgetMax && offre > derniereOffre) {
                        derniereOffre = offre;
                        ACLMessage prop = new ACLMessage(ACLMessage.PROPOSE);
                        prop.addReceiver(msg.getSender());
                        prop.setContent(String.valueOf(offre));
                        send(prop);
                        System.out.println(getLocalName() + " propose " + offre);
                    } else {
                        ACLMessage ref = new ACLMessage(ACLMessage.REFUSE);
                        ref.addReceiver(msg.getSender());
                        send(ref);
                        System.out.println(getLocalName() + " refuse (budget " + budgetMax + ")");
                    }
                } else if (msg.getPerformative() == ACLMessage.INFORM) {
                    if (msg.getContent().startsWith("GAGNE")) {
                        System.out.println(getLocalName() + " a GAGNÉ l'enchère : " + msg.getContent());
                    } else {
                        System.out.println(getLocalName() + " a PERDU l'enchère.");
                    }
                    doDelete();
                }
            }
        });
    }
}