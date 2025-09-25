package com.game;

import java.util.ArrayList;

public class PlayGame {

    public static void main(String args[]){
        Game newGame = new Game();
        newGame.startNewGame();

        Player player1 = newGame.getPlayer();
        Player player2 = newGame.getOpponent();

        System.out.println("--- GAME START ---");
        System.out.println(player1.getPlayerName() + "'s Hand:");
        printHand(player1.getHand());

        System.out.println(player2.getPlayerName() + "'s Hand:");
        printHand(player2.getHand());

        System.out.println("\nIt is " + newGame.getCurrentPlayer().getPlayerName() + "'s turn.");
    }

    private static void printHand(Hand hand) {
        ArrayList<MonsterCard> cards = hand.getCardsInHand();
        if (cards.isEmpty()) {
            System.out.println("  Hand is empty.");
            return;
        }
        for (MonsterCard card : cards) {
            System.out.println("  - " + card.getName() + " (ATK/" + card.getAttack() + " DEF/" + card.getDefence() + " LVL/" + card.getLevel() + ")");
        }
    }
}
