import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class Agent1 extends Agent {
    protected void setup() {
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                block(); // wait until a message arrives
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println(getLocalName() + " received: " + msg.getContent()
                            + " from " + msg.getSender().getLocalName());

                    if (msg.getContent().equals("PING")) {
                        // reply PONG to Agent3
                        ACLMessage reply = new ACLMessage(ACLMessage.INFORM);
                        reply.addReceiver(new AID("agent3", AID.ISLOCALNAME));
                        reply.setContent("PONG");
                        send(reply);
                    }
                }
            }
        });
    }
}