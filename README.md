# JADE Agents Communication 🤖💬

This repository contains a Java project developed using the **JADE (Java Agent DEvelopment Framework)**. It explores the fundamentals of Multi-Agent Systems, focusing on inter-agent communication (ACL messages) and different agent behaviors.

## 📌 Project Overview
The project features a single interactive launcher (`JavaApplication9.java`) that uses a popup dialog to let the user choose which simulation to run. 

### The Simulations:
*   **TP1: PING / PONG (Basic Communication)**
    *   Demonstrates basic message sending and receiving between three agents.
    *   Implements both the `block()` method and the loop-based approach for receiving messages.
*   **TP2: Seller / Buyer (Product Transfer)**
    *   A seller agent sends an object (Designation & Price) to a buyer agent.
    *   Demonstrates passing Java objects/arguments between agents via the platform launcher.
*   **TP3: English Auction (Negotiation)**
    *   Simulates a real-time auction with one seller and multiple buyers (`m > 0`).
    *   The seller sets a secret reserve price and a starting price.
    *   Buyers use `CFP` (Call For Proposals) and `PROPOSE` performatives to bid until a winner is determined.

## 🛠️ Technologies Used
*   **Java** (JDK 8 or higher)
*   **JADE Framework** (Java Agent DEvelopment Framework)
*   **NetBeans IDE**

## 🚀 How to Run the Project

### Prerequisites
1. Install Java (JDK).
2. Ensure you have the `jade.jar` file (included in the project's `lib` folder).

### Steps
1. Clone or download this repository.
2. Open the project in NetBeans or your preferred Java IDE.
3. If the `jade.jar` library shows an error, right-click the project -> **Properties** -> **Libraries** -> Remove the broken JAR and re-add the `jade.jar` from the project folder.
4. Run the main class: `javaapplication9.JavaApplication9`.
5. A popup window will appear. Enter **1**, **2**, or **3** to launch the desired TP.

*(Note: If you run TP1, you will need to manually close the JADE RMA GUI window to stop the program before running TP2 or TP3).*

## 📁 Project Structure
*   `JavaApplication9.java` - The main launcher class.
*   `Agent1`, `Agent2`, `Agent3` - TP1 Agents.
*   `AgentVendeur1`, `AgentAcheteur1` - TP2 Agents (Seller/Buyer).
*   `AgentVendeur`, `AgentAcheteur` - TP3 Agents (Auction).
*   `Produit.java` - The product object used in TP2.
