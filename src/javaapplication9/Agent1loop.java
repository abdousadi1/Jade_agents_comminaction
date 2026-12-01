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
public class Agent1loop extends Agent {
    protected void setup() {
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                while (true) {
                    ACLMessage msg = receive();
                    if (msg != null) {
                        System.out.println(getLocalName() + " received: " + msg.getContent()
                                + " from " + msg.getSender().getLocalName());
                        if (msg.getContent().equals("PING")) {
                            ACLMessage reply = new ACLMessage(ACLMessage.INFORM);
                            reply.addReceiver(new AID("agent3", AID.ISLOCALNAME));
                            reply.setContent("PONG");
                            send(reply);
                        }
                    } else {
                        // no message: exit loop, let behaviour yield
                        break;
                    }
                }
                // optional: sleep to avoid 100% CPU
                // try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });
    }
}
