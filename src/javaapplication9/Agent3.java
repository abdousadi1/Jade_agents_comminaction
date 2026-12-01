/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication9;
import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
/**
 *
 * @author abdou
 */
public class Agent3 extends Agent {
    protected void setup() {
        // Send PINGs to agent1 and agent2
        ACLMessage ping = new ACLMessage(ACLMessage.INFORM);
        ping.addReceiver(new AID("agent1", AID.ISLOCALNAME));
        ping.addReceiver(new AID("agent2", AID.ISLOCALNAME));
        ping.setContent("PING");
        send(ping);

        // Wait for PONG
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                block();
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println(getLocalName() + " received: " + msg.getContent()
                            + " from " + msg.getSender().getLocalName());
                }
            }
        });
    }
}